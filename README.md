# Testim Demo — Automatización E2E con Serenity BDD + Screenplay

Suite de pruebas end-to-end sobre [demo.testim.io](https://demo.testim.io) (SPA en React).
Cubre el flujo completo de reserva: búsqueda de destino → filtro de precio → checkout → confirmación.

---

## Stack

| Herramienta        | Versión  | Rol                                      |
|--------------------|----------|------------------------------------------|
| Java               | 17       | Lenguaje                                 |
| Gradle             | 8.x      | Build & dependencias                     |
| Serenity BDD       | 4.2.22   | Framework de reportes + patrón Screenplay |
| Cucumber           | 7.20.1   | BDD / Gherkin runner                     |
| Selenium WebDriver | 4.18.1   | Automatización de browser                |
| JUnit Platform     | 1.10.2   | Motor de ejecución paralela (Suite + cucumber-junit-platform-engine) |
| ChromeDriver       | auto     | Descarga automática vía Serenity         |

---

## Estructura del proyecto

```
serenity-testim/
├── BUG_REPORT.md
├── Dockerfile
├── docker-compose.yml
├── .dockerignore
├── build.gradle
├── src/
│   ├── main/java/com/testim/
│   │   ├── pages/
│   │   │   └── BookingPage.java          ← Todos los locators (Target)
│   │   ├── tasks/
│   │   │   ├── BookingTasks.java         ← Facade de tareas (punto de entrada)
│   │   │   ├── NavigateToHome.java
│   │   │   ├── FillSearchForm.java
│   │   │   ├── ClickSelectDestination.java
│   │   │   ├── LoadAllDestinations.java
│   │   │   ├── FilterByPrice.java
│   │   │   ├── SelectDestination.java
│   │   │   ├── FillPersonalData.java
│   │   │   ├── ApplyPromoCode.java
│   │   │   └── AcceptTermsAndPay.java
│   │   ├── utils/
│   │   │   ├── CalendarHelper.java       ← JS: navegación del date picker de React
│   │   │   ├── CheckoutHelper.java       ← JS + Actions: checkbox T&C y Pay now
│   │   │   ├── GalleryHelper.java        ← JS: paginación con "Load more"
│   │   │   ├── SliderHelper.java         ← Actions: posicionamiento del slider custom
│   │   │   └── TempFileHelper.java       ← Crea el .txt temporal para el file upload
│   │   └── questions/
│   │       └── BookingQuestions.java     ← Verificación de confirmación de reserva
│   └── test/
│       ├── java/com/testim/
│       │   ├── runners/
│       │   │   └── BookingTestRunner.java
│       │   └── steps/
│       │       └── BookingSteps.java     ← Step definitions Cucumber
│       └── resources/
│           ├── features/
│           │   └── booking.feature       ← Escenarios Gherkin
│           └── serenity.conf             ← Configuración driver y browser
```

---

## Decisiones técnicas relevantes

La SPA usa **React Toolbox**, lo que impone restricciones que no se resuelven con Selenium estándar:

| Componente           | Problema                                           | Solución                                                  |
|----------------------|----------------------------------------------------|-----------------------------------------------------------|
| Date picker          | Input `readonly`, no acepta `sendKeys`             | `CalendarHelper` navega el calendario con JS              |
| Dropdown (adultos/niños) | Input `readonly`, no acepta `sendKeys`         | Click en el dropdown + click en la opción via Serenity    |
| Slider de precio     | No es `input[type=range]`, es un `div` custom      | `SliderHelper` calcula posición proporcional con Actions  |
| "Load more"          | Falla con `actor.attemptsTo` (Serenity lo registra como error) | `GalleryHelper` usa JS puro                |
| Checkbox T&C         | Input oculto con `opacity:0`                       | `CheckoutHelper` hace scroll + click vía Actions sobre el `span` visible |
| Botón "Pay now"      | Permanece `disabled` hasta que se acepta T&C       | `CheckoutHelper` espera hasta que `disabled === false` antes de hacer click |
| Texto "BOOKED"       | CSS `text-transform: uppercase` — Selenium retorna el texto renderizado | Assertion con `containsIgnoringCase()` |

---

## Ejecución paralela

Los 3 escenarios del `Scenario Outline` corren en paralelo usando **JUnit Platform** con el engine de Cucumber.
Serenity gestiona una instancia de WebDriver por thread via `ThreadLocal`, por lo que cada escenario tiene su propio browser sin interferencia.

La configuración está en `BookingTestRunner.java`:

```java
@ConfigurationParameter(key = PARALLEL_EXECUTION_ENABLED_PROPERTY_NAME, value = "true")
@ConfigurationParameter(key = PARALLEL_CONFIG_STRATEGY_PROPERTY_NAME,   value = "fixed")
@ConfigurationParameter(key = PARALLEL_CONFIG_FIXED_PARALLELISM_PROPERTY_NAME, value = "3")
```

| Modo        | Tiempo aprox. |
|-------------|---------------|
| Secuencial  | ~45 s         |
| Paralelo ×3 | ~16 s         |

---

## Cómo ejecutar

### Local — 3 escenarios en paralelo (tag `@critical`)
```bash
./gradlew test
```

### Local — filtrar por tag distinto
```bash
./gradlew test -Dcucumber.filter.tags="@smoke"
```

### Docker
```bash
# Primera vez o tras cambios en el código
docker compose up --build

# Ejecuciones posteriores (imagen ya construida)
docker compose up
```

La suite levanta dos containers:

| Container | Imagen                        | Rol                                   |
|-----------|-------------------------------|---------------------------------------|
| `chrome`  | `selenium/standalone-chrome`  | Navegador + Selenium Grid (puerto 4444) |
| `tests`   | imagen propia (solo Java+Gradle) | Ejecuta la suite, conecta al Grid  |

El container `tests` espera a que el Grid esté healthy antes de arrancar (`depends_on: condition: service_healthy`).
Los tests se conectan al browser vía WebDriver remoto: `http://chrome:4444/wd/hub`.

Al finalizar, el reporte queda en el host en:
```
target/site/serenity/index.html
```
```bash
open target/site/serenity/index.html
```

### Ver reporte Serenity
```bash
open target/site/serenity/index.html
```

> El reporte se genera automáticamente al finalizar tanto `./gradlew test` como `docker compose up`.

---

## Datos de prueba

Definidos en la tabla `Examples` del `Scenario Outline` en `booking.feature`:

| Caso | Destino   | Max precio | Adultos | Niños | Promo     |
|------|-----------|------------|---------|-------|-----------|
| 1    | Tongli    | $300       | 2       | 1     | PROMO10   |
| 2    | Flagstaff | $400       | 1       | 0     | SUMMER20  |
| 3    | Shenji    | $1200      | 2       | 1     | WINTER15  |

---

## Escenarios manuales

El archivo `booking.feature` incluye escenarios con tag `@manual` que documentan casos no automatizados y la razón:

| Tag               | Escenario                                         | Razón no automatizado                              |
|-------------------|---------------------------------------------------|----------------------------------------------------|
| `@manual @negative` | Booking sin seleccionar destino                 | Cubierto implícitamente por el flujo crítico       |
| `@manual @negative` | Promo code inválido                             | App no muestra feedback de error (ver BUG-001)    |
| `@manual @negative` | SSN sin formato correcto                        | Campo no valida (ver BUG_REPORT)                  |
| `@manual @negative` | Phone sin prefijo                               | Campo no valida (ver BUG_REPORT)                  |
| `@manual @negative` | Pay now sin aceptar T&C                         | Botón sí se deshabilita — comportamiento correcto |
| `@manual @boundary` | Slider a cero                                  | Interacción con el slider no es fiable al extremo |
| `@manual @boundary` | Máximo de pasajeros                            | Dropdown Children llega solo a 4 (ver BUG-003)   |
| `@manual @upload`   | Upload de tipo de archivo no soportado         | Sin restricción de tipo en el demo actual         |

---

## Reporte de bugs

Ver [`BUG_REPORT.md`](./BUG_REPORT.md) — 10 bugs documentados (4 🔴 alta, 4 🟡 media, 2 🟢 baja).
Los bugs BUG-001, BUG-002, BUG-004 y BUG-009 fueron descubiertos y confirmados directamente por la suite de automatización.
