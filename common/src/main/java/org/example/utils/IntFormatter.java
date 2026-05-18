package org.example.utils;

import javafx.scene.control.TextFormatter;

public class IntFormatter {
    public static TextFormatter<String> get()
    {
        return
                new TextFormatter<>(change ->
                {
                    String newText = change.getControlNewText();
                    if (newText.matches("[0-9]*")) {
                        return change;
                    }
                    return null;
                });
    }
}
