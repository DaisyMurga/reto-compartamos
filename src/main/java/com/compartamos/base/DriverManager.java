package com.compartamos.base;

import com.compartamos.config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * DriverManager centraliza la creación y destrucción del AndroidDriver.
 * Utiliza ThreadLocal para soportar ejecuciones paralelas en el futuro.
 */
public class DriverManager {

    private static final Logger log = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<AndroidDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverManager() {
    }

    /**
     * Inicializa el AndroidDriver usando las capabilities definidas en config.properties.
     */
    public static void initDriver() {
        if (driverThreadLocal.get() != null) {
            log.warn("El driver ya está inicializado para este hilo. Se reutilizará la instancia existente.");
            return;
        }

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(ConfigReader.get("platform.name"));
        options.setAutomationName(ConfigReader.get("automation.name"));
        options.setDeviceName(ConfigReader.get("device.name"));
        //options.setNoReset(true); // Evita reiniciar la app entre escenarios
//        options.setFullReset(false); // No desinstala la app después de cada ejecución

        // Modo de ejecución: "browser" para Chrome, "app" para app nativa
        String driverMode = ConfigReader.getOrDefault("driver.mode", "browser");

        if ("app".equalsIgnoreCase(driverMode)) {
            log.info("Modo de ejecución: APP NATIVA");
            options.setAppPackage(ConfigReader.get("app.package"));
            options.setAppActivity(ConfigReader.get("app.activity"));
        } else {
            log.info("Modo de ejecución: NAVEGADOR");
            options.withBrowserName(ConfigReader.get("browser.name"));
        }

        // Timeouts
        options.setNewCommandTimeout(Duration.ofSeconds(60));

        try {
            String appiumServerUrl = ConfigReader.get("appium.server.url");
            log.info("Conectando al servidor Appium: {}", appiumServerUrl);
            AndroidDriver driver = new AndroidDriver(new URL(appiumServerUrl), options);
            driverThreadLocal.set(driver);
            log.info("AndroidDriver inicializado correctamente.");
        } catch (MalformedURLException e) {
            throw new RuntimeException("URL del servidor Appium inválida. Revisa config.properties.", e);
        }
    }

    /**
     * Retorna el driver activo para el hilo actual.
     *
     * @return AndroidDriver activo
     */
    public static AndroidDriver getDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("El driver no ha sido inicializado. Llama a initDriver() primero.");
        }
        return driver;
    }

    /**
     * Cierra el driver y lo elimina del ThreadLocal.
     */
    public static void quitDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                log.info("AndroidDriver cerrado correctamente.");
            } catch (Exception e) {
                log.error("Error al cerrar el AndroidDriver: {}", e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }
}


