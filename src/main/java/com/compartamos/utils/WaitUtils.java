package com.compartamos.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * WaitUtils centraliza las esperas explícitas reutilizables del framework.
 */
public class WaitUtils {

    private static final Logger log = LoggerFactory.getLogger(WaitUtils.class);
    private static final int DEFAULT_TIMEOUT_SECONDS = 15;

    private WaitUtils() {
        // Clase utilitaria – no instanciar
    }

    /**
     * Espera hasta que el elemento sea visible en pantalla.
     *
     * @param driver  AndroidDriver activo
     * @param locator By del elemento
     * @return WebElement visible
     */
    public static WebElement waitForVisibility(AndroidDriver driver, By locator) {
        log.debug("Esperando visibilidad del elemento: {}", locator);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Espera hasta que el elemento sea clickeable.
     *
     * @param driver  AndroidDriver activo
     * @param locator By del elemento
     * @return WebElement clickeable
     */
    public static WebElement waitForClickability(AndroidDriver driver, By locator) {
        log.debug("Esperando que el elemento sea clickeable: {}", locator);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Espera que la URL del navegador contenga el texto indicado.
     *
     * @param driver          AndroidDriver activo
     * @param urlFragment     fragmento esperado en la URL
     * @param timeoutSeconds  tiempo máximo de espera en segundos
     * @return true si la URL contiene el fragmento antes del timeout
     */
    public static boolean waitForUrlContains(AndroidDriver driver, String urlFragment, int timeoutSeconds) {
        log.debug("Esperando que la URL contenga: {}", urlFragment);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.urlContains(urlFragment));
    }
}

