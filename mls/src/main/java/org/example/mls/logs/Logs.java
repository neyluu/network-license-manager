package org.example.mls.logs;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Logs
{
    private ObservableList<Log> logs = FXCollections.observableArrayList();

    public void add(String message)
    {
        Platform.runLater(()->
        {
            logs.add(new Log(message));
        });
    }

    public ObservableList<Log> getAll()
    {
        return logs;
    }
}