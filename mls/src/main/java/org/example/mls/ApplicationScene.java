package org.example.mls;

import javafx.scene.Scene;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class ApplicationScene extends Scene
{
    private final LicenseReader licenseReader = new LicenseReader();

    public ApplicationScene()
    {
        super(new VBox(), Settings.screenWidth, Settings.screenHeight);

        try
        {
            licenseReader.load();
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }

        IO.println(licenseReader.getLicences());
    }
}
