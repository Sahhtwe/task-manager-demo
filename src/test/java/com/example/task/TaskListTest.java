package com.example.task;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TaskListTest {

    @Test
    void add_and_size(){
        TaskList list = new TaskList();
        list.add(new Task("Read", false));
        list.add(new Task("Code", true));
        assertEquals(2, list.size());
    }

    @Test
    void get_all_returns_mutable(){
        TaskList list = new TaskList();
        list.add(new Task("Read", false));
        assertInstanceOf(java.util.List.class, list.getAll());
    }

    @Test
    void get_all_is_unmodifiable(){
        TaskList list = new TaskList();
        list.add(new Task("Read", false));
        var view = list.getAll();
        Task toAdd = new Task("Write", true);
        assertThrows(UnsupportedOperationException.class, () -> view.add(toAdd));
    }
}
