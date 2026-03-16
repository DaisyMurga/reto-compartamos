package com.compartamos.steps;

import com.compartamos.base.DriverManager;
import com.compartamos.pages.BookingHomePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

/**
 * BookingHomeSteps define los Step Definitions para los escenarios
 * de validación de la página principal de la aplicación Booking.
 * Cada paso hace uso del Page Object {@link BookingHomePage}.
 */
public class BookingHomeSteps {

    private static final Logger log = LoggerFactory.getLogger(BookingHomeSteps.class);
    private BookingHomePage bookingHomePage;
    private int cantidadNinos = 0;

    // ----------------------------------------------------------------
    // Hooks de escenario (nivel Cucumber)
    // ----------------------------------------------------------------

    @Before("@booking")
    public void initDriverForScenario() {
        log.info("--- [Cucumber @Before] Inicializando driver para escenario Booking ---");
        DriverManager.initDriver();
        bookingHomePage = new BookingHomePage();
    }

    @After("@booking")
    public void quitDriverAfterScenario() {
        log.info("--- [Cucumber @After] Cerrando driver al finalizar escenario Booking ---");
        DriverManager.quitDriver();
    }

    // ----------------------------------------------------------------
    // Step Definitions – Given
    // ----------------------------------------------------------------

    @Given("que la aplicación Booking está abierta en el dispositivo Android")
    public void queLaAplicacionBookingEstaAbiertaEnElDispositivoAndroid() {
        log.info("Verificando que el driver Android está activo y la app Booking fue lanzada...");
        Assert.assertNotNull(DriverManager.getDriver(),
                "El driver no debe ser nulo. Verifica que el servidor Appium esté corriendo "
                        + "y que app.package/app.activity estén configurados en config.properties.");
    }

    // ----------------------------------------------------------------
    // Step Definitions – Then
    // ----------------------------------------------------------------

    @Then("la página principal de Booking debe estar visible")
    public void laPaginaPrincipalDeBookingDebeEstarVisible() {
        log.info("Validando que la página principal de Booking está visible...");
        Assert.assertTrue(bookingHomePage.isHomePageVisible(),
                "La página principal de Booking no está visible. "
                        + "Verifica que la app se haya cargado correctamente.");
    }

    @Then("el campo de búsqueda de destino debe estar visible")
    public void elCampoDeBusquedaDeDestinoDebeEstarVisible() {
        log.info("Validando que el campo de búsqueda de destino está visible...");
        String labelText = bookingHomePage.getSearchLabelText();
        Assert.assertFalse(labelText.isEmpty(),
                "El campo de búsqueda de destino no está visible o no tiene texto.");
        log.info("Campo de búsqueda encontrado con texto: '{}'", labelText);
    }


    @And("cierro la ventana de notificaciones si está presente")
    public void cierroLaVentanaDeNotificacionesSiEstáPresente() {
        log.info("Intentando cerrar la ventana de notificaciones si está presente...");
        try {
            bookingHomePage.closeNotificationsPopup();
            bookingHomePage.closeLoginPopupIfPresent();
        } catch (Exception e) {
            log.warn("No se pudo cerrar la ventana de notificaciones: {}", e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // Step Definitions – When / And (acciones)
    // ----------------------------------------------------------------

    @And("escribo {string} en el campo de búsqueda de destino")
    public void escriboEnElCampoDeBusquedaDeDestino(String destino) {
        log.info("Escribiendo '{}' en el campo de búsqueda de destino...", destino);
        bookingHomePage.searchDestination(destino);
    }

    @And("selecciono la opción {string} de las sugerencias de búsqueda")
    public void seleccionoLaOpcionDeLasSugerenciasDeBusqueda(String opcion) {
        log.info("Seleccionando la opción '{}' de las sugerencias de búsqueda...", opcion);
        bookingHomePage.selectSearchSuggestion(opcion);
    }

    @And("selecciono fechas de viaje {string} a {string}")
    public void seleccionoFechasDeViaje(String fechaInicio, String fechaFin) {
        log.info("Seleccionando fechas de viaje: '{}' a '{}'", fechaInicio, fechaFin);
        bookingHomePage.selectTravelDates(fechaInicio, fechaFin);
        bookingHomePage.confirmSelectedDates();
    }

    @And("selecciono {string} habitaciones")
    public void seleccionoHabitaciones(String habitaciones) {
        int cantidad = Integer.parseInt(habitaciones);
        log.info("Seleccionando {} habitaciones...", cantidad);
        bookingHomePage.openOccupancySelector();
        bookingHomePage.seleccionarHabitaciones(cantidad);
    }

    @And("selecciono {string} adultos")
    public void seleccionoAdultos(String adultos) {
        int cantidad = Integer.parseInt(adultos);
        log.info("Seleccionando {} adultos...", cantidad);
        bookingHomePage.seleccionarAdultos(cantidad);
    }

    @And("selecciono {string} niños")
    public void seleccionoNinos(String ninos) {
        int cantidad = Integer.parseInt(ninos);
        log.info("Seleccionando {} niños...", cantidad);
        bookingHomePage.seleccionarNinos(cantidad);
        // Guardar la cantidad de niños para usarla al seleccionar la edad
        this.cantidadNinos = cantidad;
    }

    @And("selecciono {string} años para los niños")
    public void seleccionoAnosParaLosNinos(String edad) throws InterruptedException {
        log.info("Seleccionando edad '{}' para {} niño(s)...", edad, cantidadNinos);
        bookingHomePage.seleccionarEdadNinos(cantidadNinos, edad + " años");
    }
}
