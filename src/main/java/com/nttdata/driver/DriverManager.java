package com.nttdata.driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

/**
 * Gestor centralizado del driver Appium para Android.
 * Implementa el patrón Singleton con ThreadLocal para soporte multi-threading.
 */
public class DriverManager {

    private static ThreadLocal<AppiumDriver> driverThreadLocal = new ThreadLocal<>();
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    public static AppiumDriver getDriver() {
        if (driverThreadLocal.get() == null) {
            initializeDriver();
        }
        return driverThreadLocal.get();
    }

    private static void initializeDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();

            // Configuración de tu dispositivo físico real
            options.setDeviceName("RF8XA0EP2PZ");
            options.setPlatformVersion("14");
            options.setAutomationName("UiAutomator2");
            options.setPlatformName("Android");

            // Configuración de la App apuntando a tu ruta de Descargas real
            String apkPath = "C:\\Users\\Asus\\Downloads\\mda-2.0.2-23.apk";
            File apkFile = new File(apkPath);

            if (apkFile.exists()) {
                options.setApp(apkFile.getAbsolutePath());
            } else {
                // Fallback a paquete y actividad directa si el APK no se halla en la ruta
                options.setAppPackage("com.saucelabs.mydemoapp.android");
                options.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");
            }

            // Forzar explícitamente el paquete y actividad de inicio para evitar errores en Android 14
            options.setAppPackage("com.saucelabs.mydemoapp.android");
            options.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

            options.setAutoGrantPermissions(true);
            options.setNewCommandTimeout(Duration.ofSeconds(300));

            AppiumDriver driver = new AndroidDriver(URI.create(APPIUM_SERVER_URL).toURL(), options);
            driverThreadLocal.set(driver);

            System.out.println("[DRIVER] Appium Driver inicializado correctamente");
        } catch (MalformedURLException e) {
            throw new RuntimeException("URL de Appium Server inválida", e);
        } catch (Exception e) {
            throw new RuntimeException("Error al inicializar el Appium Driver", e);
        }
    }

    public static void quitDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
            System.out.println("[DRIVER] Driver cerrado");
        }
    }
}