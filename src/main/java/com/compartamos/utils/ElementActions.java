package com.compartamos.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * ElementActions centraliza las acciones de interacción con elementos de UI.
 * Envuelve las acciones estándar con logging y esperas integradas.
 */
public class ElementActions {

    private static final Logger log = LoggerFactory.getLogger(ElementActions.class);
    private final AndroidDriver driver;

    public ElementActions(AndroidDriver driver) {
        this.driver = driver;
    }

    /**
     * Hace click en el elemento identificado por el locator.
     *
     * @param locator By del elemento
     */
    public void click(By locator) {
        log.info("Haciendo click en: {}", locator);
        WebElement element = WaitUtils.waitForClickability(driver, locator);
        element.click();
    }

    /**
     * Escribe texto en el campo identificado por el locator.
     *
     * @param locator By del elemento
     * @param text    texto a escribir
     */
    public void sendKeys(By locator, String text) {
        log.info("Escribiendo '{}' en: {}", text, locator);
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Retorna el texto visible de un elemento.
     *
     * @param locator By del elemento
     * @return texto del elemento
     */
    public String getText(By locator) {
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        String text = element.getText();
        log.info("Texto obtenido de {}: '{}'", locator, text);
        return text;
    }

    /**
     * Verifica si un elemento está visible en pantalla.
     *
     * @param locator By del elemento
     * @return true si el elemento está visible
     */
    public boolean isVisible(By locator) {
        try {
            WebElement element = WaitUtils.waitForVisibility(driver, locator);
            return element.isDisplayed();
        } catch (Exception e) {
            log.warn("Elemento no visible: {}", locator);
            return false;
        }
    }
}

