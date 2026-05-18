package org.example.demoapp;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class DemoApplication extends Application
{
    @Override
    public void start(Stage stage) throws IOException
    {
        DemoScene scene = new DemoScene();

        stage.setTitle("Demo App");
        stage.setScene(scene);
        stage.setAlwaysOnTop(true);
        stage.setOnCloseRequest(e -> scene.stop());
        stage.show();
    }

    static void main(String[] args)
    {
        launch();
    }
}
