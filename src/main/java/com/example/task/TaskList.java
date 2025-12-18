package com.example.task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskList {
    private final List<Task> tasks = new ArrayList<>();

    public TaskList(){ }

    public void add(Task t){ tasks.add(t); }
    public int size(){ return tasks.size(); }
    public List<Task> getAll(){ return Collections.unmodifiableList(tasks); }
}
