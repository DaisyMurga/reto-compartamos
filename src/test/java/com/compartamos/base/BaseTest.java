package com.compartamos.base;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * BaseTest es la clase padre de todos los tests del framework.
 * Gestiona el ciclo de vida del driver por cada método de prueba.
 */
public class BaseTest {

    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    /**
     * Inicializa el driver antes de cada método de prueba.
     */
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        log.info("=== Iniciando driver para el test ===");
        DriverManager.initDriver();
    }

    /**
     * Cierra el driver después de cada método de prueba.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        log.info("=== Cerrando driver después del test ===");
        DriverManager.quitDriver();
    }
}

