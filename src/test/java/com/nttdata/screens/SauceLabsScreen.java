package com.nttdata.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SauceLabsScreen extends BaseScreen {

    // Constructor que recibe el AppiumDriver y lo inicializa con AppiumFieldDecorator
    public SauceLabsScreen(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement btnMenu;

    @AndroidFindBy(accessibility = "Login Menu Item")
    private WebElement btnMenuLogin;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement inputUsername;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement inputPassword;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/loginBtn")
    private WebElement btnLogin;

    public void clickMenu() {
        // Espera explícita para asegurar que el menú hamburguesa sea clickeable al iniciar la app
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(btnMenu));
        btnMenu.click();
    }

    public void clickMenuLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(btnMenuLogin));
        btnMenuLogin.click();
    }

    public void ingresarUser(String user) {
        inputUsername.sendKeys(user);
    }

    public void ingresarPassword(String password) {
        inputPassword.sendKeys(password);
    }

    public void clickLogin() {
        btnLogin.click();
    }
}