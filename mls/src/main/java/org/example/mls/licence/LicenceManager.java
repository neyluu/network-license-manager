package org.example.mls.licence;

import java.time.Instant;
import java.util.List;

public class LicenceManager
{
    private final List<ActiveLicence> licences;
    private final Object lock = new Object();

    public LicenceManager(List<ActiveLicence> licences)
    {
        this.licences = licences;
    }

    public ActiveLicence tryAcquire(String user)
    {
        IO.println(licences.size());

        synchronized (lock)
        {
            for (ActiveLicence l : licences)
            {
                if (l.getEntry().licenceUserName().equals(user) && !l.isOccupied())
                {
                    if (l.tryOccupy())
                    {
                        return l;
                    }
                }
            }

            return null;
        }
    }

    public void releaseExpired()
    {
        long now = Instant.now().getEpochSecond();

        synchronized (lock)
        {
            for (ActiveLicence l : licences)
            {
                if (l.isOccupied() && l.isExpired())
                {
                    l.release();
                }
            }
        }
    }
}