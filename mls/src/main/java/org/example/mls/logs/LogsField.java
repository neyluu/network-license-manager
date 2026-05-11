package org.example.mls.logs;

import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class LogsField extends VBox
{
    private final ObservableList<Log> logs;
    private VBox logsContainer;

    public LogsField(ObservableList<Log> logs)
    {
        this.logs = logs;

        initLayout();
        setupListener();
    }

    private void initLayout()
    {
        Label logsLabel = new Label("Logs");
        logsContainer = new VBox();

        for (Log log : logs)
        {
            addLogLabel(log);
        }

        getChildren().addAll(logsLabel, logsContainer);
    }

    private void setupListener()
    {
        logs.addListener((ListChangeListener<Log>) change ->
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