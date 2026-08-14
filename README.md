# Pagos Electronicos QA

Proyecto Maven pequeno para preparar automatizacion de una prueba tecnica QA sobre un sistema de pagos.

## Objetivo

Demostrar una base profesional y mantenible para validar:

- Registro de tarjetas.
- Pagos con tarjeta registrada.
- Historial de transacciones.
- Contratos API ficticios.
- Escenarios de regresion y E2E.
- Consultas SQL preparadas para validacion futura en BD.

## Tecnologias

- Java 17 como release de compilacion, ejecutado localmente con JDK 24.
- Maven.
- Selenium WebDriver.
- TestNG.
- REST Assured.
- Servidor HTTP local del JDK para contratos mock locales.

JUnit no se utiliza.

## Estructura

```text
src/main/java
  api/       Cliente REST Assured
  config/    Configuracion basica
  model/     Requests/responses conceptuales
  pages/     Page Objects Selenium con selectores TODO
  utils/     Waits explicitos y SQL constants

src/test/java
  api/        Pruebas API mock ejecutables
  tests/      Pruebas UI/E2E pendientes de ambiente real
  regression/ Marcador documental de regression suite

src/test/resources
  sql/                    Consultas SQL representativas
  testng-regression.xml   RegressionSuite
```

## Casos preparados

- TC-01 Registrar tarjeta valida: preparado en Selenium, pendiente de frontend real.
- TC-02 Rechazar tarjeta invalida o expirada: preparado con DataProvider, pendiente de frontend real.
- TC-03 Campos vacios o incorrectos: preparado con DataProvider, pendiente de frontend real.
- TC-04 Pago con tarjeta registrada: preparado en Selenium, pendiente de frontend real.
- TC-05 Pago con tarjeta recien registrada: cubierto como contrato MOCK API y preparado para E2E real.
- TC-06 Fondos insuficientes: cubierto como contrato MOCK API y preparado para UI real.
- TC-07 Tarjeta bloqueada: cubierto como contrato MOCK API y preparado para UI real.
- TC-08 Error del procesador: cubierto como contrato MOCK API y preparado para UI real.
- TC-09 Validar API de pago: cubierto con REST Assured contra mock local.
- TC-10 Persistencia del pago: SQL preparado, no automatizado por falta de Oracle.
- TC-11 Historial de transaccion: SQL preparado, no automatizado por falta de Oracle.
- TC-12 Pago e historial consistentes: flujo preparado y deshabilitado por falta de ambiente real.

## Partes ficticias

Los endpoints son contratos temporales:

- `POST /api/v1/cards`
- `POST /api/v1/payments`
- `GET /api/v1/transactions`
- `GET /api/v1/transactions/{transactionId}`

Los selectores Selenium usan `data-testid='TODO-*'` porque no existe DOM real. Las respuestas API usadas en tests ejecutables son `EXPECTED_MOCK` y no representan resultados reales del sistema.

## Pendiente de ambiente real

Cuando existan frontend, API y BD:

- Reemplazar `TODO_REAL_WEB_URL` y `TODO_REAL_API_URL`.
- Sustituir selectores placeholder por IDs o `data-testid` reales.
- Activar pruebas Selenium/E2E que estan con `enabled = false`.
- Reemplazar mocks por llamadas a la API real.
- Ejecutar las consultas SQL contra Oracle con datos controlados.
- Validar el defecto historico: historial no muestra pagos de las ultimas 24 horas.

## Como ejecutar

```bash
mvn test
```

Actualmente ejecuta solo los contratos mock locales de API. Las pruebas que requieren sistema real estan deshabilitadas de forma explicita.

Para compilar sin ejecutar tests:

```bash
mvn test -DskipTests
```

## Evidencia para documento tecnico

- Page Object: `src/main/java/pages/CardRegistrationPage.java`
- DataProvider: `src/test/java/tests/CardRegistrationUiTest.java`
- Assertion funcional/API: `src/test/java/api/PaymentApiContractTest.java`
- REST Assured: `src/main/java/api/PaymentApiClient.java`
- SQL: `src/test/resources/sql/`
- RegressionSuite: `src/test/resources/testng-regression.xml`
- Flujo E2E: `src/test/java/tests/PaymentE2eTest.java`
