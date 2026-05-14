package org.example.mls.licence;

import java.util.List;

public class LicenceManager
{
    private final List<ActiveLicence> licences;

    public LicenceManager(List<ActiveLicence> licences)
    {
        this.licences = licences;
    }

    public LicenceResult tryAcquire(String user)
    {
        ActiveLicence licence = licences.stream()
                .filter(l -> l.getEntry().licenceUserName().equals(user))
                .findFirst()
                .orElse(null);

        if (licence == null)
        {
            return LicenceResult.noLicence();
        }

        if (!licence.tryOccupy())
        {
            return LicenceResult.occupied();
        }

        return LicenceResult.ok(licence);
    }

    public List<ActiveLicence> getLicences()
    {
        return licences;
    }

    public void close()
    {
        ActiveLicence.shutdownScheduler();
    }
}