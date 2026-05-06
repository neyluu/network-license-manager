package org.example.mls;

import javafx.scene.Scene;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class ApplicationScene extends Scene
{
    private final LicenseReader lr = new LicenseReader();

    public ApplicationScene()
    {
        super(new VBox(), Settings.screenWidth, Settings.screenHeight);

        try {
            lr.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        IO.println(lr.getLicences());
    }
}
