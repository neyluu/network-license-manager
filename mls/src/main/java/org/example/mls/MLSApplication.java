package org.example.mls;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.mls.ui.ApplicationScene;

public class MLSApplication extends Application {
    @Override
    public void start(Stage stage)
    {
        ApplicationScene scene = new ApplicationScene();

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
