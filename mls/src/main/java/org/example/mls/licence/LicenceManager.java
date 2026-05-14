package org.example.mls.licence;

import java.util.List;

public class LicenceManager
{
    private final List<ActiveLicence> licences;
    private final Object lock = new Object();

    public LicenceManager(List<ActiveLicence> licences)
    {
        this.licences = licences;
    }

    public LicenceResult tryAcquire(String user)
    {
        synchronized (lock)
        {
            ActiveLicence licence = licences.stream()
                    .filter(l -> l.getEntry().licenceUserName().equals(user))
                    .findFirst()
                    .orElse(null);

            if(licence == null)
            {
                return LicenceResult.noLicence();
            }

            if( ! licence.tryOccupy())
            {
                return LicenceResult.occupied();
            }

            return LicenceResult.ok(licence);
        }
    }

    public void releaseExpired()
    {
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

    public List<ActiveLicence> getLicences()
    {
        return licences;
    }
}