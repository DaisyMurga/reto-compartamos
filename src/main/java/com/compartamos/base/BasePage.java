package com.compartamos.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * BasePage es la clase padre de todas las páginas del framework POM.
 * Centraliza el driver, el PageFactory y las esperas base.
 */
public abstract class BasePage {

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;
    private static final Logger log = LoggerFactory.getLogger(BasePage.class);

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(15));
        // Usa AppiumFieldDecorator para inicializar @FindBy y @AndroidFindBy correctamente
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
        log.debug("Página inicializada: {}", this.getClass().getSimpleName());
    }
}


