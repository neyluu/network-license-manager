package org.example.mls;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class MLSApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        ApplicationScene scene = new ApplicationScene();

        stage.setTitle("MLS Server");
        stage.setScene(scene);
        stage.show();
    }

    static void main(String[] args)
    {
        launch();
    }
}
