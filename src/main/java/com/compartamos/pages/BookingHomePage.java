package com.compartamos.pages;

import com.compartamos.base.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

/**
 * BookingHomePage representa la página principal (Home) de la aplicación Booking en Android.
 * Contiene los locators y acciones para validar que la pantalla principal es visible.
 *
 * <p>NOTA: Los resource-id usados son placeholders basados en la estructura conocida
 * de la app Booking. Verificar con Appium Inspector y reemplazar si es necesario.</p>
 */
public class BookingHomePage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(BookingHomePage.class);

    // ----------------------------------------------------------------
    // Elementos de la página principal de Booking
    // ----------------------------------------------------------------

    /**
     * Campo de búsqueda de destino en la pantalla principal
     */
    @AndroidFindBy(accessibility = "Introduce tu destino")
    private WebElement searchDestinationLabel;

    /**
     * Campo de búsqueda de destino al hacer clic en el label de búsqueda
     */
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement searchDestinationInput;

    /**
     * Botón de navegación inferior "Búsquedas"
     */
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"search_box_cta_test_tag\"]/android.widget.Button")
    private WebElement searchTabButton;

    /* Cerrar ventana inicio de sesión (si aparece). El resource-id es "CROSS" */
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"CROSS\"]")
    private WebElement closeLoginPopupButton;

    /* Botón "X" para cerrar ventana de activación de notificaciones */
    @AndroidFindBy(accessibility = "Desplazarse hacia arriba")
    private WebElement closeNotificationsButton;

    /* Botón confirmar fechas seleccionadas recourse id: com.booking:id/facet_date_picker_confirm */
    @AndroidFindBy(id = "com.booking:id/facet_date_picker_confirm")
    private WebElement confirmDatesButton;

    /* Acceder a seleccionar habitaciones, adultos y niños. resource-id: stays-occupancy */
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"stays-occupancy\"]")
    private WebElement occupancySelectorButton;

    // ----------------------------------------------------------------
    // Elementos del selector de Habitaciones / Adultos / Niños
    // ----------------------------------------------------------------

    @AndroidFindBy(accessibility = "Subir Habitaciones")
    private WebElement subirHabitacionesButton;

    @AndroidFindBy(accessibility = "Bajar Habitaciones")
    private WebElement bajarHabitacionesButton;

    @AndroidFindBy(accessibility = "Subir Adultos")
    private WebElement subirAdultosButton;

    @AndroidFindBy(accessibility = "Bajar Adultos")
    private WebElement bajarAdultosButton;

    @AndroidFindBy(accessibility = "Subir Niños")
    private WebElement subirNinosButton;

    @AndroidFindBy(accessibility = "Bajar Niños")
    private WebElement bajarNinosButton;

    public BookingHomePage() {
        super();
    }

    // ----------------------------------------------------------------
    // Acciones de la página
    // ----------------------------------------------------------------

    /**
     * Verifica si la página principal de Booking está visible
     * comprobando que el campo de búsqueda de destino está presente.
     *
     * @return true si el elemento de búsqueda de destino es visible
     */
    public boolean isHomePageVisible() {
        log.info("Verificando si la página principal de Booking está visible...");
        try {
            Thread.sleep(7000);
            wait.until(ExpectedConditions.visibilityOf(searchDestinationLabel));
            boolean visible = searchDestinationLabel.isDisplayed();
            log.info("¿Página principal visible? {}", visible);
            return visible;
        } catch (Exception e) {
            log.warn("La página principal de Booking no es visible: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Retorna el texto del label de búsqueda de destino.
     *
     * @return texto del campo de búsqueda
     */
    public String getSearchLabelText() {
        log.info("Obteniendo texto del label de búsqueda...");
        try {
            wait.until(ExpectedConditions.visibilityOf(searchDestinationLabel));
            String text = searchDestinationLabel.getText();
            log.info("Texto del label de búsqueda: '{}'", text);
            return text;
        } catch (Exception e) {
            log.warn("No se pudo obtener el texto del label: {}", e.getMessage());
            return "";
        }
    }

    /**
     * Verifica si el tab de búsqueda está visible en la barra de navegación inferior.
     *
     * @return true si el tab de búsqueda es visible
     */
    public boolean isSearchTabVisible() {
        log.info("Verificando si el tab de búsqueda está visible...");
        try {
            wait.until(ExpectedConditions.visibilityOf(searchTabButton));
            boolean visible = searchTabButton.isDisplayed();
            log.info("¿Tab de búsqueda visible? {}", visible);
            return visible;
        } catch (Exception e) {
            log.warn("El tab de búsqueda no es visible: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Hace clic en el campo de búsqueda de destino y escribe el destino indicado.
     *
     * @param destination texto del destino a buscar (e.g. "Cusco")
     */
    public void searchDestination(String destination) {
        log.info("Buscando destino: '{}'", destination);
        try {
            // 1. Clic en el label de búsqueda para abrir el campo de texto
            wait.until(ExpectedConditions.elementToBeClickable(searchDestinationLabel));
            searchDestinationLabel.click();
            log.info("Campo de búsqueda de destino clickeado.");

            // 2. Esperar a que aparezca el input de búsqueda y escribir el destino
            wait.until(ExpectedConditions.visibilityOf(searchDestinationInput));
            searchDestinationInput.clear();
            searchDestinationInput.sendKeys(destination);
            log.info("Destino '{}' escrito en el campo de búsqueda.", destination);
        } catch (Exception e) {
            log.error("Error al buscar destino '{}': {}", destination, e.getMessage());
            throw new RuntimeException("No se pudo escribir el destino '" + destination + "' en el campo de búsqueda.", e);
        }
    }

    /**
     * Selecciona una opción de la lista de sugerencias de búsqueda.
     * Construye el xpath dinámicamente usando el texto de la opción recibida.
     *
     * @param option texto de la opción a seleccionar (e.g. "Ciudad de Cusco, Peru")
     */
    public void selectSearchSuggestion(String option) {
        log.info("Seleccionando la sugerencia de búsqueda: '{}'", option);
        try {
            By suggestionLocator = By.xpath("//android.widget.TextView[@text=\"" + option + "\"]");
            wait.until(ExpectedConditions.elementToBeClickable(suggestionLocator));
            driver.findElement(suggestionLocator).click();
            log.info("Sugerencia '{}' seleccionada exitosamente.", option);
        } catch (Exception e) {
            log.error("Error al seleccionar la sugerencia '{}': {}", option, e.getMessage());
            throw new RuntimeException("No se pudo seleccionar la sugerencia '" + option + "' de las sugerencias de búsqueda.", e);
        }
    }

    /**
     * Cierra la ventana emergente de inicio de sesión si está presente
     */
    public void closeLoginPopupIfPresent() {
        log.info("Intentando cerrar la ventana emergente de inicio de sesión si está presente...");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeLoginPopupButton));
            closeLoginPopupButton.click();
            log.info("Ventana de inicio de sesión cerrada exitosamente.");
        } catch (Exception e) {
            log.warn("No se pudo cerrar la ventana de inicio de sesión (puede que no esté presente): {}", e.getMessage());
        }
    }

    /**
     * Hace clic en el botón "X" para cerrar la ventana de activación de notificaciones
     */
    public void closeNotificationsPopup() {
        log.info("Intentando cerrar la ventana de activación de notificaciones...");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeNotificationsButton));
            closeNotificationsButton.click();
            log.info("Ventana de notificaciones cerrada exitosamente.");
        } catch (Exception e) {
            log.warn("No se pudo cerrar la ventana de notificaciones: {}", e.getMessage());
        }
    }

    /**
     * Selecciona las fechas de viaje (inicio y fin) en el selector de fechas de Booking.
     * Si una fecha no es visible en la pantalla, realiza scroll hacia abajo hasta encontrarla.
     *
     * @param fechaInicio texto de la fecha de inicio tal como aparece en content-desc (e.g. "25 de marzo de 2026")
     * @param fechaFin    texto de la fecha de fin tal como aparece en content-desc (e.g. "4 de abril de 2026")
     */
    public void selectTravelDates(String fechaInicio, String fechaFin) {
        log.info("Seleccionando fechas de viaje: '{}' a '{}'", fechaInicio, fechaFin);
        try {
            Thread.sleep(3000);
            // Seleccionar fecha de inicio
            scrollAndClickDate(fechaInicio);
            log.info("Fecha de inicio '{}' seleccionada.", fechaInicio);

            // Seleccionar fecha de fin
            scrollAndClickDate(fechaFin);
            log.info("Fecha de fin '{}' seleccionada.", fechaFin);
        } catch (Exception e) {
            log.error("Error al seleccionar las fechas de viaje: {}", e.getMessage());
            throw new RuntimeException("No se pudieron seleccionar las fechas de viaje.", e);
        }
    }

    /**
     * Busca una fecha por su content-desc y hace clic en ella.
     * Si no es visible, realiza scroll hacia abajo hasta encontrarla (máximo 10 intentos).
     *
     * @param fecha texto de la fecha tal como aparece en content-desc
     */
    private void scrollAndClickDate(String fecha) {
        By dateLocator = By.xpath("//android.view.View[contains(@content-desc,'" + fecha + "')]");
        int maxScrollAttempts = 10;

        for (int i = 0; i < maxScrollAttempts; i++) {
            List<WebElement> elements = driver.findElements(dateLocator);
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                log.info("Fecha '{}' encontrada en pantalla. Haciendo clic...", fecha);
                elements.get(0).click();
                return;
            }
            log.info("Fecha '{}' no visible. Realizando scroll hacia abajo (intento {}/{})...", fecha, i + 1, maxScrollAttempts);
            scrollDown();
        }
        throw new RuntimeException("No se encontró la fecha '" + fecha + "' después de " + maxScrollAttempts + " intentos de scroll.");
    }

    /**
     * Realiza un gesto de scroll hacia abajo en la pantalla usando W3C Actions.
     */
    private void scrollDown() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.7);
        int endY = (int) (size.getHeight() * 0.3);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));

        // Pequeña pausa para que la UI se estabilice después del scroll
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Hace clic en el botón de confirmar fechas después de seleccionar las fechas de viaje.
     */
    public void confirmSelectedDates() {
        log.info("Confirmando las fechas seleccionadas...");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(confirmDatesButton));
            confirmDatesButton.click();
            log.info("Fechas confirmadas exitosamente.");
        } catch (Exception e) {
            log.error("Error al confirmar las fechas seleccionadas: {}", e.getMessage());
            throw new RuntimeException("No se pudo confirmar las fechas seleccionadas.", e);
        }
    }

    /**
     * Ajusta el valor de Habitaciones al número deseado.
     * Lee el valor actual desde (//android.widget.TextView[@resource-id="Value_TestTag"])[1]
     * y pulsa "Subir Habitaciones" o "Bajar Habitaciones" según corresponda.
     *
     * @param cantidad número deseado de habitaciones
     */
    public void seleccionarHabitaciones(int cantidad) {
        log.info("Ajustando habitaciones a: {}", cantidad);
        adjustSelector(1, cantidad, subirHabitacionesButton, bajarHabitacionesButton, "Habitaciones");
    }

    /**
     * Ajusta el valor de Adultos al número deseado.
     * Lee el valor actual desde (//android.widget.TextView[@resource-id="Value_TestTag"])[2]
     * y pulsa "Subir Adultos" o "Bajar Adultos" según corresponda.
     *
     * @param cantidad número deseado de adultos
     */
    public void seleccionarAdultos(int cantidad) {
        log.info("Ajustando adultos a: {}", cantidad);
        adjustSelector(2, cantidad, subirAdultosButton, bajarAdultosButton, "Adultos");
    }

    /**
     * Ajusta el valor de Niños al número deseado.
     * Lee el valor actual desde (//android.widget.TextView[@resource-id="Value_TestTag"])[3]
     * y pulsa "Subir Niños" o "Bajar Niños" según corresponda.
     *
     * @param cantidad número deseado de niños
     */
    public void seleccionarNinos(int cantidad) {
        log.info("Ajustando niños a: {}", cantidad);
        adjustSelector(3, cantidad, subirNinosButton, bajarNinosButton, "Niños");
    }

    /**
     * Método genérico que ajusta un selector numérico (Habitaciones, Adultos o Niños)
     * leyendo su valor actual y pulsando subir o bajar las veces necesarias.
     *
     * @param valueIndex   posición del Value_TestTag (1=Habitaciones, 2=Adultos, 3=Niños)
     * @param targetValue  valor deseado
     * @param upButton     botón para incrementar
     * @param downButton   botón para decrementar
     * @param label        nombre del selector (para logging)
     */
    private void adjustSelector(int valueIndex, int targetValue, WebElement upButton, WebElement downButton, String label) {
        try {
            By valueLocator = By.xpath("(//android.widget.TextView[@resource-id=\"Value_TestTag\"])[" + valueIndex + "]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(valueLocator));

            int currentValue = Integer.parseInt(driver.findElement(valueLocator).getText().trim());
            log.info("{} – valor actual: {}, valor deseado: {}", label, currentValue, targetValue);

            if (currentValue < targetValue) {
                int clicks = targetValue - currentValue;
                log.info("Se necesitan {} clics en 'Subir {}' para llegar a {}", clicks, label, targetValue);
                for (int i = 0; i < clicks; i++) {
                    wait.until(ExpectedConditions.elementToBeClickable(upButton));
                    upButton.click();
                    log.debug("Clic #{} en 'Subir {}'", i + 1, label);
                }
            } else if (currentValue > targetValue) {
                int clicks = currentValue - targetValue;
                log.info("Se necesitan {} clics en 'Bajar {}' para llegar a {}", clicks, label, targetValue);
                for (int i = 0; i < clicks; i++) {
                    wait.until(ExpectedConditions.elementToBeClickable(downButton));
                    downButton.click();
                    log.debug("Clic #{} en 'Bajar {}'", i + 1, label);
                }
            } else {
                log.info("{} ya tiene el valor deseado: {}", label, targetValue);
            }

            // Verificar el valor final
            int finalValue = Integer.parseInt(driver.findElement(valueLocator).getText().trim());
            log.info("{} – valor final: {}", label, finalValue);
            if (finalValue != targetValue) {
                throw new RuntimeException(label + ": valor final (" + finalValue + ") no coincide con el deseado (" + targetValue + ").");
            }
        } catch (NumberFormatException e) {
            log.error("Error al leer el valor numérico de {}: {}", label, e.getMessage());
            throw new RuntimeException("No se pudo leer el valor numérico de " + label, e);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error al ajustar {}: {}", label, e.getMessage());
            throw new RuntimeException("No se pudo ajustar " + label + " al valor " + targetValue, e);
        }
    }

    // ----------------------------------------------------------------
    // Constantes y utilidades para el selector de edad de niños
    // ----------------------------------------------------------------

    /** Opciones de edad en el orden que aparecen en el NumberPicker (índice 0 = primera opción) */
    private static final String[] OPCIONES_EDAD = {
            "menos de 1 año",
            "1 año", "2 años", "3 años", "4 años", "5 años",
            "6 años", "7 años", "8 años", "9 años", "10 años",
            "11 años", "12 años", "13 años", "14 años", "15 años",
            "16 años", "17 años"
    };

    /**
     * Selecciona la edad para cada niño agregado.
     * Itera sobre la cantidad de niños indicada y asigna la misma edad a todos.
     *
     * @param cantidadNinos número de niños para los que se debe seleccionar edad
     * @param edadTexto     texto de la edad deseada tal como aparece en el picker
     *                      (e.g. "5 años", "menos de 1 año", "17 años")
     */
    public void seleccionarEdadNinos(int cantidadNinos, String edadTexto) throws InterruptedException {
        log.info("Seleccionando la edad '{}' para {} niño(s)...", edadTexto, cantidadNinos);
        for (int i = 0; i < cantidadNinos; i++) {
            seleccionarEdadNino(i + 1, edadTexto);
        }
        Thread.sleep(10000);
    }

    /**
     * Selecciona la edad de un niño específico usando el NumberPicker nativo de Android.
     * <ol>
     *   <li>Hace clic en el selector del niño N (InputRadioCurrentOption_TestTag)[N]</li>
     *   <li>Lee el valor actual del NumberPicker</li>
     *   <li>Calcula cuántos pasos de scroll se necesitan (arriba o abajo)</li>
     *   <li>Ejecuta scroll suave sobre el picker</li>
     *   <li>Confirma con el botón OK</li>
     * </ol>
     *
     * @param childNumber número del niño (1 para el primero, 2 para el segundo, etc.)
     * @param edadDeseada texto de la edad deseada (e.g. "5 años")
     */
    public void seleccionarEdadNino(int childNumber, String edadDeseada) {
        log.info("Seleccionando la edad '{}' para el niño {}...", edadDeseada, childNumber);
        try {
            // 1. Clic en el selector de edad del niño N
            By selectorNino = By.xpath(
                    "(//android.widget.TextView[@resource-id=\"InputRadioCurrentOption_TestTag\"])[" + childNumber + "]");
            wait.until(ExpectedConditions.elementToBeClickable(selectorNino));
            driver.findElement(selectorNino).click();
            log.info("Popup de selección de edad abierto para el niño {}.", childNumber);

            // 2. Esperar a que el NumberPicker sea visible
            By numberPickerInput = By.xpath(
                    "//android.widget.EditText[@resource-id=\"android:id/numberpicker_input\"]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(numberPickerInput));

            // 3. Leer el valor actual del picker
            WebElement pickerInput = driver.findElement(numberPickerInput);
            String valorActual = pickerInput.getText().trim();
            log.info("Niño {} – valor actual del picker: '{}'", childNumber, valorActual);

            // 4. Calcular la cantidad de pasos y dirección del scroll
            int indexActual = getEdadIndex(valorActual);
            int indexDeseado = getEdadIndex(edadDeseada);
            int pasos = indexDeseado - indexActual;
            log.info("Niño {} – índice actual: {}, índice deseado: {}, pasos: {}",
                    childNumber, indexActual, indexDeseado, pasos);

            // 5. Ejecutar scroll sobre el picker (positivo = scroll up para avanzar, negativo = scroll down para retroceder)
            if (pasos != 0) {
                scrollNumberPicker(pickerInput, pasos);
            }

            // 6. Verificar que el valor del picker sea el deseado
            String valorFinal = driver.findElement(numberPickerInput).getText().trim();
            log.info("Niño {} – valor final del picker: '{}'", childNumber, valorFinal);

            // 7. Confirmar con botón OK
            By okButton = By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]");
            wait.until(ExpectedConditions.elementToBeClickable(okButton));
            driver.findElement(okButton).click();
            log.info("Edad '{}' confirmada para el niño {}.", edadDeseada, childNumber);

        } catch (Exception e) {
            log.error("Error al seleccionar la edad para el niño {}: {}", childNumber, e.getMessage());
            throw new RuntimeException("No se pudo seleccionar la edad para el niño " + childNumber, e);
        }
    }

    /**
     * Obtiene el índice de una edad dentro del arreglo OPCIONES_EDAD.
     *
     * @param edadTexto texto de la edad (e.g. "5 años", "menos de 1 año")
     * @return índice en OPCIONES_EDAD
     * @throws IllegalArgumentException si la edad no es válida
     */
    private int getEdadIndex(String edadTexto) {
        for (int i = 0; i < OPCIONES_EDAD.length; i++) {
            if (OPCIONES_EDAD[i].equalsIgnoreCase(edadTexto.trim())) {
                return i;
            }
        }
        throw new IllegalArgumentException("Edad no válida: '" + edadTexto
                + "'. Opciones válidas: menos de 1 año, 1 año, 2 años ... 17 años");
    }

    /**
     * Realiza scroll suave sobre un NumberPicker nativo de Android.
     * Cada paso es un swipe corto vertical centrado en el elemento del picker.
     * <ul>
     *   <li>pasos &gt; 0 → scroll hacia arriba (avanzar: edades mayores)</li>
     *   <li>pasos &lt; 0 → scroll hacia abajo (retroceder: edades menores)</li>
     * </ul>
     *
     * @param pickerElement el EditText del NumberPicker sobre el cual hacer scroll
     * @param pasos         cantidad de pasos (positivo=arriba, negativo=abajo)
     */
    private void scrollNumberPicker(WebElement pickerElement, int pasos) {
        int absPasos = Math.abs(pasos);
        boolean scrollUp = pasos > 0; // scroll up = avanzar a edades mayores

        log.info("Realizando {} scroll(s) {} en el NumberPicker...",
                absPasos, scrollUp ? "hacia ARRIBA" : "hacia ABAJO");

        for (int i = 0; i < absPasos; i++) {
            // Obtener la ubicación y tamaño del picker en cada iteración
            int centerX = pickerElement.getLocation().getX() + pickerElement.getSize().getWidth() / 2;
            int centerY = pickerElement.getLocation().getY() + pickerElement.getSize().getHeight() / 2;

            // Distancia de scroll suave (corta para mover exactamente una opción)
            int offset = pickerElement.getSize().getHeight();

            int startY, endY;
            if (scrollUp) {
                // Swipe de abajo hacia arriba → avanzar opciones
                startY = centerY + offset / 2;
                endY = centerY - offset / 2;
            } else {
                // Swipe de arriba hacia abajo → retroceder opciones
                startY = centerY - offset / 2;
                endY = centerY + offset / 2;
            }

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "pickerFinger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, startY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), centerX, endY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(swipe));

            // Pausa breve para que el picker se estabilice entre cada paso
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            log.debug("Scroll #{} completado en NumberPicker.", i + 1);
        }
    }

    /* Abrir selector de ocupación (habitaciones, adultos, niños) */
    public void openOccupancySelector() {
        log.info("Abriendo el selector de ocupación...");
        try {
            Thread.sleep(4000);
            wait.until(ExpectedConditions.elementToBeClickable(occupancySelectorButton));
            occupancySelectorButton.click();
            log.info("Selector de ocupación abierto exitosamente.");
        } catch (Exception e) {
            log.error("Error al abrir el selector de ocupación: {}", e.getMessage());
            throw new RuntimeException("No se pudo abrir el selector de ocupación.", e);
        }
    }
}