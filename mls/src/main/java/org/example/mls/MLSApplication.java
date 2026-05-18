package org.example.mls;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.mls.ui.ServerScene;

public class MLSApplication extends Application
{
    @Override
    public void start(Stage stage)
    {
        ServerScene scene = new ServerScene();

        stage.setTitle("MLS Server");
        stage.setScene(scene);
        stage.setAlwaysOnTop(Settings.alwaysOnTop);
        stage.setOnCloseRequest(e -> scene.stop());
        stage.show();
    }

    static void main(String[] args)
    {
        launch();
    }
}
