package com.eztest.login.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        System.out.println("Configuración inicial...");
    }

    @After
    public void tearDown() {
        System.out.println("Finalizando prueba...");
    }
}