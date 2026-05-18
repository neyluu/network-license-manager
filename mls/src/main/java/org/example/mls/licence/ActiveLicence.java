package org.example.mls.licence;

import java.time.Instant;

public class ActiveLicence
{
    private final LicenceReader.LicenceEntry entry;

    private String owner;
    private Instant expiry;

    public ActiveLicence(LicenceReader.LicenceEntry entry)
    {
        this.entry = entry;
    }

    public synchronized boolean tryAcquire(String user)
    {
        cleanupIfExpired();

        // renew
        if(user.equals(owner))
        {
            extend();
            return true;
        }

        // occupied by someone else
        if(owner != null)
        {
            return false;
        }

        // new acquire
        owner = user;
        extend();

        return true;
    }

    private void extend()
    {
        if(entry.validationTime() == 0)
        {
            expiry = null;
            return;
        }

        expiry = Instant.now()
                .plusSeconds(entry.validationTime());
    }

    private void cleanupIfExpired()
    {
        if(expiry == null)
        {
            return;
        }

        if(Instant.now().isAfter(expiry))
        {
            owner = null;
            expiry = null;
        }
    }

    public synchronized Instant getExpiry()
    {
        cleanupIfExpired();
        return expiry;
    }

    public LicenceReader.LicenceEntry getEntry()
    {
        return entry;
    }
}