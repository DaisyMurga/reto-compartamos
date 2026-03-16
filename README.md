# Compartamos – QA Automation Mobile (Android)

Framework de automatización web sobre dispositivos Android usando **Appium + Cucumber + TestNG**, estructurado con el patrón **Page Object Model (POM)**.

---

## Stack tecnológico

| Componente          | Tecnología              |
|---------------------|-------------------------|
| Lenguaje            | Java 17                 |
| Build tool          | Maven                   |
| Framework de tests  | TestNG 7                |
| BDD                 | Cucumber 7              |
| Automatización      | Appium 9 (Java Client)  |
| Patrón              | Page Object Model (POM) |
| Logging             | SLF4J Simple            |

---

## Estructura del proyecto

```
src
├── main/java/com/compartamos
│   ├── base
│   │   ├── BasePage.java          ← Clase padre de todas las páginas POM
│   │   └── DriverManager.java     ← Gestión centralizada del AndroidDriver
│   ├── config
│   │   └── ConfigReader.java      ← Lectura de config.properties
│   ├── pages
│   │   └── BrowserPage.java       ← Página del navegador Chrome Android
│   └── utils
│       ├── WaitUtils.java         ← Esperas explícitas reutilizables
│       └── ElementActions.java    ← Acciones de UI con logging
└── test
    ├── java/com/compartamos
    │   ├── base
    │   │   └── BaseTest.java      ← Ciclo de vida del driver por método
    │   ├── runner
    │   │   └── SuiteRunner.java   ← Runner Cucumber + TestNG (@BeforeSuite/@AfterSuite)
    │   └── steps
    │       └── BrowserSteps.java  ← Step Definitions del .feature
    └── resources
        ├── features
        │   └── AbrirNavegador.feature  ← Escenarios BDD para abrir el navegador
        ├── config.properties           ← Configuración del entorno
        └── testng.xml                  ← Suite TestNG
```

---

## Prerrequisitos

1. **Java 17+** instalado y en el `PATH`.
2. **Maven 3.8+** instalado y en el `PATH`.
3. **Android SDK** instalado (incluye `adb`).
4. **Appium Server** levantado localmente:
   ```bash
   appium
   # o con el driver UiAutomator2 instalado:
   appium driver install uiautomator2
   appium
   ```
5. **Dispositivo físico o emulador Android** conectado y visible en `adb devices`.
6. **Chrome instalado** en el dispositivo (versión ≥ 80).
7. **ChromeDriver** compatible con la versión de Chrome del dispositivo.  
   Appium lo gestiona automáticamente si tienes `appium-chromedriver` instalado:
   ```bash
   npm install -g appium-chromedriver
   ```

---

## Configuración antes de ejecutar

Edita `src/test/resources/config.properties` y completa los valores marcados:

```properties
# Nombre del dispositivo (obtenlo con: adb devices)
device.name=[COMPLETAR – ejecuta: adb devices]

# URL base de pruebas (puedes cambiarla)
base.url=https://www.google.com
```

---

## Ejecución

### Desde IntelliJ IDEA
1. Abre el proyecto como proyecto Maven.
2. Refresca las dependencias Maven (botón ↺ en el panel Maven).
3. Completa `config.properties` con los datos de tu dispositivo.
4. Clic derecho en `SuiteRunner.java` → **Run 'SuiteRunner'**.
5. O clic derecho en `testng.xml` → **Run 'testng.xml'**.

### Desde la terminal
```bash
mvn clean test
```

### Filtrar por tags
```bash
# Solo escenarios @smoke
mvn clean test -Dcucumber.filter.tags="@smoke"

# Solo escenarios @regression
mvn clean test -Dcucumber.filter.tags="@regression"
```

---

## Reporte HTML

Después de cada ejecución, los reportes quedan en:

| Reporte                  | Ruta                                                  |
|--------------------------|-------------------------------------------------------|
| Cucumber HTML            | `target/cucumber-reports/cucumber-report.html`        |
| Cucumber JSON            | `target/cucumber-reports/cucumber-report.json`        |
| TestNG (Surefire)        | `target/surefire-reports/index.html`                  |
| Cucumber enriquecido     | `target/cucumber-html-reports/` *(ejecuta `mvn verify`)* |

> **Nota:** El `SuiteRunner` está configurado con el tag `@android`.  
> Para ejecutar todos los escenarios sin filtro, cambia `tags = "@android"` a `tags = ""` en `SuiteRunner.java`.

---

## Tags de Cucumber

| Tag           | Descripción                          |
|---------------|--------------------------------------|
| `@android`    | Escenarios para dispositivos Android |
| `@navegador`  | Escenarios de navegador              |
| `@smoke`      | Pruebas de humo (rápidas)            |
| `@regression` | Pruebas de regresión completas       |

---

## Cómo agregar una nueva pantalla (POM)

1. Crea `src/main/java/com/compartamos/pages/MiPagina.java` extendiendo `BasePage`:
   ```java
   public class MiPagina extends BasePage {
       @AndroidFindBy(id = "com.mi.app:id/elemento")
       private WebElement miElemento;

       public MiPagina() { super(); }

       public void hacerAlgo() { miElemento.click(); }
   }
   ```
2. Crea el `.feature` en `src/test/resources/features/`.
3. Crea los Step Definitions en `src/test/java/com/compartamos/steps/`.

---

## Próximos pasos

- [ ] Completar `device.name` en `config.properties`.
- [ ] Agregar más páginas POM para las pantallas de la app.
- [ ] Crear Step Definitions adicionales para los nuevos escenarios.
- [ ] Configurar ejecución en CI/CD (GitHub Actions, Jenkins, etc.).
- [ ] Agregar soporte para screenshots en caso de fallo.