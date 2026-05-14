package org.example.mls.licence;

import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ActiveLicence
{
    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    private final LicenceReader.LicenceEntry entry;

    private boolean occupied;
    private Instant expiry;
    private ScheduledFuture<?> expiryTask;

    public ActiveLicence(LicenceReader.LicenceEntry entry)
    {
        this.entry = entry;
    }

    public synchronized boolean tryOccupy()
    {
        if (occupied)
        {
            return false;
        }

        occupied = true;

        if (entry.validationTime() > 0)
        {
            expiry = Instant.now().plusSeconds(entry.validationTime());

            expiryTask = scheduler.schedule(
                    this::release,
                    entry.validationTime(),
                    TimeUnit.SECONDS
            );
        }

        return true;
    }

    public synchronized void release()
    {
        occupied = false;
        expiry = null;

        if (expiryTask != null)
        {
            expiryTask.cancel(false);
            expiryTask = null;
        }
    }

    public boolean isExpired()
    {
        if(entry.validationTime() == 0) return false;

        Instant e = expiry;
        return e != null && Instant.now().isAfter(e);
    }

    public synchronized boolean isOccupied()
    {
        return occupied;
    }

    public synchronized Instant getExpiry()
    {
        return expiry;
    }

    public LicenceReader.LicenceEntry getEntry()
    {
        return entry;
    }

    public static void shutdownScheduler()
    {
        scheduler.shutdown();
    }
}