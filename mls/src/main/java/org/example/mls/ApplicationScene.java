package org.example.mls;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.mls.logs.Logs;
import org.example.mls.logs.LogsField;
import org.example.mls.server.MLSServer;

public class ApplicationScene extends Scene
{
    private Logs logs = new Logs();

    private final MLSServer server = new MLSServer();

    private VBox layout;
    private TextField portInputField;
    private Button startButton;
    private Button stopButton;


    public ApplicationScene()
    {
        super(new VBox(), Settings.screenWidth, Settings.screenHeight);

        layout = (VBox) getRoot();


        HBox portContainer = new HBox();
        Label portLabel = new Label("Port: ");
        portInputField = new TextField();
        portInputField.setPromptText("PORT");
        portInputField.setTextFormatter(getNumberFormatter());
        startButton = new Button("Start");
        startButton.setOnAction(e -> onStart());
        stopButton = new Button("Stop");
        stopButton.setOnAction(e -> onStop());
        portContainer.getChildren().addAll(portLabel, portInputField, startButton, stopButton);


        // ==== TMP
        logs.add("TEST LOG 1");
        logs.add("TEST LOG 2");
        // =======

        LogsField logsField = new LogsField(logs);

        layout.getChildren().addAll(portContainer, logsField);
    }

    private TextFormatter<String> getNumberFormatter()
    {
        return
                new TextFormatter<>(change ->
                {
                    String newText = change.getControlNewText();
                    if (newText.matches("[0-9]*"))
                    {
                        return change;
                    }
                    return null;
                });
    }

    private void onStart()
    {
        int port = Integer.parseInt(portInputField.getText());

        try
        {
            server.start(port);
        }
        catch (Exception e)
        {
            logs.add(String.format("Failed to start server on port %d, reason: %s", port, e.getMessage()));
        }
    }

    private void onStop()
    {
        server.stop();
    }
}