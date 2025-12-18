package com.example.task;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void constructor_and_getters_work(){
        Task t = new Task("Read", false);
        assertEquals("Read", t.getName());
        assertFalse(t.isDone());

        Task t2 = new Task("Code", true);
        assertEquals("Code", t2.getName());
        assertTrue(t2.isDone());
    }
}
