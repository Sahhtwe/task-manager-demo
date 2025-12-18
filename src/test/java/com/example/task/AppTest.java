package com.example.task;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void main_runs_without_exception(){
        assertDoesNotThrow(() -> App.main(new String[0]));
    }
}
