package org.example.mls.licence;

public class LicenceResult
{
    public enum Status
    {
        OK,
        NO_LICENCE,
        OCCUPIED
    }

    private final Status status;
    private final ActiveLicence licence;
    private final String message;

    private LicenceResult(Status status, ActiveLicence licence, String message)
    {
        this.status = status;
        this.licence = licence;
        this.message = message;
    }

    public static LicenceResult ok(ActiveLicence licence)
    {
        return new LicenceResult(Status.OK, licence, null);
    }

    public static LicenceResult noLicence()
    {
        return new LicenceResult(
                Status.NO_LICENCE,
                null,
                "No licence for this user"
        );
    }

    public static LicenceResult occupied()
    {
        return new LicenceResult(
          Status.OCCUPIED,
          null,
          "Licence already in use"
        );
    }

    public Status getStatus()
    {
        return status;
    }

    public ActiveLicence getLicence()
    {
        return licence;
    }

    public String getMessage()
    {
        return message;
    }
}
