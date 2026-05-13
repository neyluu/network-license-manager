package org.example.mls.logs;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Logs
{
    private final ObservableList<Log> logs = FXCollections.observableArrayList();
    private final ObservableList<Log> readonlyLogs = FXCollections.unmodifiableObservableList(logs);

    public void add(String message)
    {
        Platform.runLater(() ->
        {
            logs.add(new Log(message));
        });
    }

    public ObservableList<Log> getAll()
    {
        return readonlyLogs;
    }
}