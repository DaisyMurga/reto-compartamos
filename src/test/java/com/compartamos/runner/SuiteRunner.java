package com.compartamos.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;

/**
 * SuiteRunner es el punto de entrada para toda la suite de pruebas Cucumber + TestNG.
 *
 * <p>Extiende {@link AbstractTestNGCucumberTests} para delegar la ejecución de escenarios
 * a Cucumber, y agrega hooks de suite ({@code @BeforeSuite} / {@code @AfterSuite}) para
 * preparar y limpiar recursos globales.</p>
 *
 * <p>Opciones configurables en {@code @CucumberOptions}:
 * <ul>
 *   <li>{@code features}  – directorio donde viven los archivos {@code .feature}</li>
 *   <li>{@code glue}      – paquete donde Cucumber busca los Step Definitions</li>
 *   <li>{@code plugin}    – reportes de salida (pretty en consola + HTML)</li>
 *   <li>{@code tags}      – filtro de escenarios a ejecutar (vacío = todos)</li>
 * </ul>
 * </p>
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue     = "com.compartamos.steps",
        plugin   = {
                "pretty",
                "html:target/cucumber-reports/cucumber-report.html",
                "json:target/cucumber-reports/cucumber-report.json",
                "testng:target/surefire-reports/index.html"
        },
        tags     = "@booking"
)
public class SuiteRunner extends AbstractTestNGCucumberTests {

    private static final Logger log = LoggerFactory.getLogger(SuiteRunner.class);

    // ----------------------------------------------------------------
    // Ciclo de vida de suite
    // ----------------------------------------------------------------

    /**
     * Ejecutado una sola vez antes de que arranque toda la suite.
     * Se usa para validar prerequisitos globales (e.g., verificar que
     * el servidor Appium está disponible, limpiar reportes anteriores, etc.).
     */
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        log.info("======================================================");
        log.info("  SUITE INICIADA – Compartamos QA Automation Mobile");
        log.info("======================================================");
        // TODO: validar conexión con servidor Appium si se requiere
    }

    /**
     * Ejecutado una sola vez después de que termina toda la suite.
     * Usado para limpiar recursos globales y publicar resúmenes.
     */
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        log.info("======================================================");
        log.info("  SUITE FINALIZADA – Compartamos QA Automation Mobile");
        log.info("======================================================");
    }

    // ----------------------------------------------------------------
    // DataProvider para Cucumber (obligatorio en cucumber-testng)
    // ----------------------------------------------------------------

    /**
     * Sobreescribe el DataProvider para permitir la ejecución en paralelo
     * Por ahora se deja {@code parallel = false}.
     */
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

