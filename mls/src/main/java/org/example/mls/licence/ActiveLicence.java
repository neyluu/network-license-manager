package org.example.mls.licence;

import java.time.Instant;

public class ActiveLicence
{
    private final LicenceReader.LicenceEntry entry;

    private Instant expiry;

    public ActiveLicence(LicenceReader.LicenceEntry entry)
    {
        this.entry = entry;
    }

    public synchronized boolean tryAcquire()
    {
        cleanupIfExpired();

        if(expiry != null && Instant.now().isBefore(expiry))
        {
            return false;
        }

        lock();

        return true;
    }

    private void lock()
    {
        if(entry.validationTime() == 0)
        {
            expiry = Instant.MAX;
            return;
        }

        expiry = Instant.now().plusSeconds(entry.validationTime());
    }

    private void cleanupIfExpired()
    {
        if(expiry == null)
        {
            return;
        }

        if(expiry.equals(Instant.MAX))
        {
            return;
        }

        if(Instant.now().isAfter(expiry))
        {
            expiry = null;
        }
    }

    public synchronized Instant getExpiry()
    {
        cleanupIfExpired();

        if(expiry != null && expiry.equals(Instant.MAX))
        {
            return null;
        }

        return expiry;
    }

    public LicenceReader.LicenceEntry getEntry()
    {
        return entry;
    }
}