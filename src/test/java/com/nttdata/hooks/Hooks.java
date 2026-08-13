package com.nttdata.hooks;

import com.nttdata.driver.DriverManager;
import com.nttdata.support.ScreenshotAttacher;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Hooks globales de Cucumber: aplican a TODOS los escenarios.
 * Manejan el ciclo de vida del driver y la generación de evidencias.
 */
public class Hooks {

    @Before(order = 0)
    public void antesDelEscenario(Scenario scenario) {
        System.out.println("========================================");
        System.out.println("[Hooks] Iniciando escenario: " + scenario.getName());
        System.out.println("========================================");

        // Inicializa el driver antes de que comience cualquier paso del escenario
        DriverManager.getDriver();
    }

    @After(order = 0)
    public void despuesDelEscenario(Scenario scenario) {
        String estado = scenario.isFailed() ? "FALLIDO" : "EXITOSO";
        System.out.println("[Hooks] Escenario '" + scenario.getName() + "' finalizo: " + estado);

        // Adjunta la captura de pantalla al reporte de Cucumber usando tu clase de soporte
        String nombreEvidencia = scenario.isFailed() ? "Estado final (FALLO)" : "Estado final";
        ScreenshotAttacher.attach(scenario, nombreEvidencia);

        // Cierra el driver y libera los recursos del dispositivo al terminar
        DriverManager.quitDriver();
        System.out.println("========================================");
    }
}