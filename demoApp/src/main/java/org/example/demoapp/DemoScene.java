package org.example.demoapp;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import org.example.api.MLSConnection;
import org.example.dto.Request;
import org.example.dto.Response;
import org.example.logs.Logs;
import org.example.logs.LogsField;
import org.example.utils.IntFormatter;

import java.util.List;

public class DemoScene extends Scene
{
    private final TextField portInputField;
    private final ComboBox<Request> comboBox = new ComboBox<>();
    private final Button startButton = new Button("Connect");
    private final Button stopButton = new Button("Stop");
    private final Logs logs = new Logs();

    private final MLSConnection api = new MLSConnection();

    private final List<Request> requests = List.of(
            new Request("Dawid", "CA7976F952D10E93D0A3AA9DD38E8CB5"),
            new Request("Invalid", "CA7976F952D10E93D0A3AA9DD38E8CBX"),
            new Request("Admin", "E3AFED0047B08059D0FADA10F400C1E5"),
            new Request("Jan", "E68564F23E0E939ACEA76DC3D2BC01BF"),
            new Request("Adam", "7EFD721C8BFFF2937C66235F2D0DBAC1")
    );

    public DemoScene()
    {
        super(new VBox(), 600, 400);
        VBox layout = (VBox) getRoot();

        api.setLogs(logs);

        HBox container = new HBox();
        Label label = new Label("Select licence: ");

        comboBox.getItems().addAll(requests);
        comboBox.setConverter(new StringConverter<>()
        {
            @Override
            public String toString(Request request)
            {
                if (request == null) return "";
                return request.licenceUserName();
            }

            @Override
            public Request fromString(String string)
            {
                return null;
            }
        });

        portInputField = new TextField();
        portInputField.setPromptText("PORT");
        portInputField.setTextFormatter(IntFormatter.get());

        startButton.setOnAction(e -> onStart());

        stopButton.setOnAction(e -> onStop());
        stopButton.setDisable(true);

        container.getChildren().addAll(portInputField, label, comboBox, startButton, stopButton);

        LogsField logsField = new LogsField(logs);

        layout.getChildren().addAll(container, logsField);
    }

    public void stop()
    {
        api.stop();
    }

    private void onStart()
    {
        try
        {
            int port = Integer.parseInt(portInputField.getText());
            api.start("localhost", port);
        }
        catch (NumberFormatException e)
        {
            logs.add("Enter valid port number!");
            return;
        }

        Request r = comboBox.getValue();
        if(r == null)
        {
            logs.add("Select licence!");
            return;
        }

        api.setLicence(r.licenceUserName(), r.licenceKey());

        Response response = api.getLicenceToken();
        logs.add("APP: " + response.toString());

        startButton.setDisable(true);
        stopButton.setDisable(false);
    }

    private void onStop()
    {
        api.stop();
        logs.add("Stopped!");

        startButton.setDisable(false);
        stopButton.setDisable(true);
    }
}
