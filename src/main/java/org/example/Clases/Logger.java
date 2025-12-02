package org.example.Clases;

import java.util.ArrayList;
import java.util.List;

public class Logger {
    private static Logger instance;

    private List<String> logs;

    private Logger() {
        logs = new ArrayList<>();
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        logs.add(message);
        System.out.println("[Logger] " + message + "\n");
    }

    public void showLogs() {
        System.out.println("=== LOGS TOTALES ===");
        for (String log : logs) {
            System.out.println("[Logger] " + log);
        }
    }
}
