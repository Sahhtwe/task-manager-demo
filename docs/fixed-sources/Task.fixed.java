package com.example.task;

public class Task {
    private final String name;
    private final boolean done;

    public Task(String name, boolean done){
        this.name = name;
        this.done = done;
    }

    public String getName(){ return name; }
    public boolean isDone(){ return done; }
}
