package org.example.mls;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.mls.logs.Log;
import org.example.mls.logs.LogsField;
import org.example.mls.server.MLSServer;
import org.example.mls.utils.LicenceReader;

import java.io.IOException;

public class ApplicationScene extends Scene
{
    private final LicenceReader licenseReader = new LicenceReader();
    private final MLSServer server = new MLSServer();

    private VBox layout;
    private TextField portInputField;
    private Button startButton;

    private ObservableList<Log> logs = FXCollections.observableArrayList();

    public ApplicationScene()
    {
        super(new VBox(), Settings.screenWidth, Settings.screenHeight);

        layout = (VBox) getRoot();

        try
        {
            licenseReader.load();
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }

        IO.println(licenseReader.getLicences());


        HBox portContainer = new HBox();
        Label portLabel = new Label("Port: ");
        portInputField = new TextField();
        portInputField.setPromptText("PORT");
        portInputField.setTextFormatter(getNumberFormatter());
        startButton = new Button();
        startButton.setText("Start");
        portContainer.getChildren().addAll(portLabel, portInputField, startButton);


        // ==== TMP
            logs.add(new Log("TEST LOG 1"));
            logs.add(new Log("TEST LOG 2"));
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
}
