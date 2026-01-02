package com.myconstruction;

import static org.junit.Assert.*;
import org.junit.Test;

public class AppTest {

    @Test
    public void loginCorrecto() {
        assertTrue(App.login("admin", "1234"));
    }

    @Test
    public void loginIncorrecto() {
        assertFalse(App.login("admin", "wrong"));
    }
}
