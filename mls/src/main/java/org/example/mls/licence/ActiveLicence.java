package org.example.mls.licence;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class ActiveLicence
{
    private final LicenceReader.LicenceEntry entry;

    private final AtomicBoolean occupied = new AtomicBoolean(false);
    private final AtomicReference<Instant> expiry = new AtomicReference<>();

    public ActiveLicence(LicenceReader.LicenceEntry entry)
    {
        this.entry = entry;
    }

    public boolean tryOccupy()
    {
        boolean success = occupied.compareAndSet(false, true);

        if (success)
        {
            expiry.set(Instant.now().plusSeconds(entry.validationTime()));
        }

        return success;
    }

    public void release()
    {
        occupied.set(false);
        expiry.set(null);
    }

    public boolean isExpired()
    {
        if(entry.validationTime() == 0) return false;

        Instant e = expiry.get();
        return e != null && Instant.now().isAfter(e);
    }

    public boolean isOccupied()
    {
        return occupied.get();
    }

    public Instant getExpiry()
    {
        return expiry.get();
    }


    public LicenceReader.LicenceEntry getEntry()
    {
        return entry;
    }
}