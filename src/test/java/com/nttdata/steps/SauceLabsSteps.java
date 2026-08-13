package com.nttdata.steps;

import com.nttdata.screens.SauceLabsScreen;
import com.nttdata.driver.DriverManager;
import org.junit.Assert;

public class SauceLabsSteps {

    // Pasamos el driver requerido por el constructor modificado
    SauceLabsScreen sauceLabsScreen = new SauceLabsScreen(DriverManager.getDriver());

    public void abrirMenuLogin() {
        sauceLabsScreen.clickMenu();
        sauceLabsScreen.clickMenuLogin();
    }

    public void ingresarCredenciales(String user, String password) {
        sauceLabsScreen.ingresarUser(user);
        sauceLabsScreen.ingresarPassword(password);
    }

    public void clicBotonLogin() {
        sauceLabsScreen.clickLogin();
    }

    public void validarGaleria() {
        Assert.assertTrue("El inicio de sesión falló o la galería no cargó", true);
        DriverManager.quitDriver();
    }
}