package org.example.mls.ui;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.mls.Settings;
import org.example.mls.licence.ActiveLicence;
import org.example.mls.licence.LicenceReader;
import org.example.mls.logs.Logs;
import org.example.mls.logs.LogsField;
import org.example.mls.server.MLSServer;

public class ApplicationScene extends Scene
{
    private Logs logs = new Logs();

    private MLSServer server;

    private VBox layout;
    private TextField portInputField;
    private Button startButton;
    private Button stopButton;
    private Button showLicencesButton;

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

        showLicencesButton = new Button("Show licences");
        showLicencesButton.setOnAction(e -> onLicenceShow());

        portContainer.getChildren().addAll(portLabel, portInputField, startButton, stopButton, showLicencesButton);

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
            server = new MLSServer(logs);
            server.start(port);
        }
        catch (Exception e)
        {
            logs.add(String.format("Failed to start server on port %d, reason: %s", port, e.getMessage()));
        }
    }

    private void onStop()
    {
        server.close();
    }

    private void onLicenceShow()
    {
        Alert alert = new Alert(Alert.AlertType.NONE);
        alert.getButtonTypes().add(ButtonType.OK);
        alert.setHeaderText("Licence list:");

        StringBuilder licencesText = new StringBuilder();

        if(server != null)
        {
            for(ActiveLicence licence : server.getLicences())
            {
                LicenceReader.LicenceEntry entry = licence.getEntry();

                licencesText.append("LicenceUserName: ").append(entry.licenceUserName()).append("\n");
                licencesText.append("ValidationTime: ").append(entry.validationTime()).append("\n");
                licencesText.append("________________________________\n\n");
            }
        }
        else
        {
            licencesText.append("No licences, server not started!");
        }

        alert.setContentText(licencesText.toString());
        alert.show();
    }
}
