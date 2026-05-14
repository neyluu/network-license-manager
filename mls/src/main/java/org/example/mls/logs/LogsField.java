package org.example.mls.logs;

import javafx.collections.ListChangeListener;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

public class LogsField extends VBox
{
    private final Logs logs;
    private VBox logsContainer;

    public LogsField(Logs logs)
    {
        this.logs = logs;

        initLayout();
        setupListener();
    }

    private void initLayout()
    {
        Label logsLabel = new Label("Logs");

        logsContainer = new VBox();

        ScrollPane scrollPane = new ScrollPane(logsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(300);

        for (Log log : logs.getAll())
        {
            addLogLabel(log);
        }

        getChildren().addAll(logsLabel, scrollPane);
    }

    private void setupListener()
    {
        logs.getAll().addListener((ListChangeListener<Log>) change ->
        {
            while (change.next())
            {
                if (change.wasAdded())
                {
                    for (Log log : change.getAddedSubList())
                    {
                        addLogLabel(log);
                    }
                }
            }
        });
    }

    private void addLogLabel(Log log)
    {
        Label label = new Label();
        label.textProperty().bind(log.messageProperty());
        logsContainer.getChildren().add(label);
    }
}