package com.nttdata.stepsdefinitions;

import com.nttdata.steps.SauceLabsSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

public class SauceLabsStepDefs {

    SauceLabsSteps sauceLabsSteps = new SauceLabsSteps();

    @Dado("que me encuentro en la aplicación de SauceLabs")
    public void que_me_encuentro_en_la_aplicación_de_sauce_labs() {
        // Esto inicializa la app y hace clic en el menú hamburguesa y luego en Login
        sauceLabsSteps.abrirMenuLogin();
    }

    @Cuando("ingresa mi usuario {string} y contraseña {string}")
    public void ingresa_mi_usuario_y_contraseña(String user, String password) {
        sauceLabsSteps.ingresarCredenciales(user, password);
    }

    @Cuando("hago clic en el botón Login")
    public void hago_clic_en_el_botón_login() {
        sauceLabsSteps.clicBotonLogin();
    }

    @Entonces("valido que carguen correctamente los productos en la galería")
    public void valido_que_carguen_correctamente_los_productos_en_la_galería() {
        sauceLabsSteps.validarGaleria();
    }
}