package com.example.task;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class App {
    private static final Logger logger = Logger.getLogger(App.class.getName());
    private final List<String> logs = new ArrayList<>();

    public static void main(String[] args) {
        logger.log(Level.INFO, "Task app starting...");
        TaskList list = new TaskList();
        list.add(new Task("Read", false));
        list.add(new Task("Code", true));
        logger.log(Level.INFO, () -> "Total tasks: " + list.size());
    }
}
