package org.example.mls.logs;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Log
{
    private final StringProperty message = new SimpleStringProperty();

    public Log(String message)
    {
        this.message.set(message);
    }

    public String getMessage()
    {
        return message.get();
    }

    public void setMessage(String message)
    {
        this.message.set(message);
    }

    public StringProperty messageProperty()
    {
        return message;
    }
}