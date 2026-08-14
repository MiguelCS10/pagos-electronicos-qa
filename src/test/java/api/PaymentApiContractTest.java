package api;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Queue;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import model.CardRequest;
import model.PaymentRequest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PaymentApiContractTest {

    private LocalMockApiServer mockServer;
    private PaymentApiClient client;

    @BeforeMethod
    public void setUp() throws IOException {
        mockServer = LocalMockApiServer.start();
        client = new PaymentApiClient(mockServer.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        mockServer.stop();
    }

    @Test(description = "TC-09 MOCK: validar contrato esperado para pago exitoso.")
    public void shouldValidateSuccessfulPaymentApiContract() {
        mockServer.enqueue(201, """
                {
                  "transactionId": "txn-mock-001",
                  "status": "APPROVED",
                  "userId": 123,
                  "cardId": 456,
                  "amount": 100.50,
                  "currency": "USD"
                }
                """);

        client.makePayment(new PaymentRequest(123, 456, new BigDecimal("100.50"), "USD"))
                .then()
                .statusCode(201)
                .body("transactionId", org.hamcrest.Matchers.equalTo("txn-mock-001"))
                .body("status", org.hamcrest.Matchers.equalTo("APPROVED"))
                .body("userId", org.hamcrest.Matchers.equalTo(123))
                .body("cardId", org.hamcrest.Matchers.equalTo(456))
                .body("currency", org.hamcrest.Matchers.equalTo("USD"));
    }

    @Test(description = "TC-05 MOCK: tarjeta recien registrada puede usarse para pago.")
    public void shouldPayWithRecentlyRegisteredCardUsingMockContract() {
        mockServer.enqueue(201, """
                {"cardId":456,"status":"REGISTERED","message":"EXPECTED_MOCK card registered"}
                """);
        mockServer.enqueue(201, """
                {"transactionId":"txn-mock-002","status":"APPROVED","userId":123,"cardId":456,"amount":100.50,"currency":"USD"}
                """);

        int cardId = client.registerCard(new CardRequest(123, "4111111111111111", "John Doe", "12/30", "123"))
                .then()
                .statusCode(201)
                .extract()
                .path("cardId");

        client.makePayment(new PaymentRequest(123, cardId, new BigDecimal("100.50"), "USD"))
                .then()
                .statusCode(201)
                .body("status", org.hamcrest.Matchers.equalTo("APPROVED"))
                .body("cardId", org.hamcrest.Matchers.equalTo(cardId));
    }

    @Test(dataProvider = "rejectedPayments", description = "MOCK: validar rechazos de pago esperados por contrato.")
    public void shouldValidateRejectedPaymentContracts(int statusCode, String expectedStatus, String expectedMessage) {
        mockServer.enqueue(statusCode, """
                {"status":"%s","message":"%s"}
                """.formatted(expectedStatus, expectedMessage));

        client.makePayment(new PaymentRequest(123, 456, new BigDecimal("100.50"), "USD"))
                .then()
                .statusCode(statusCode)
                .body("status", org.hamcrest.Matchers.equalTo(expectedStatus))
                .body("message", org.hamcrest.Matchers.equalTo(expectedMessage));
    }

    @Test(description = "MOCK: validar consulta conceptual de historial por transaccion.")
    public void shouldValidateTransactionHistoryContract() {
        mockServer.enqueue(200, """
                {"transactionId":"txn-mock-001","status":"APPROVED","details":"EXPECTED_MOCK payment visible in history"}
                """);

        client.getTransaction("txn-mock-001")
                .then()
                .statusCode(200)
                .body("transactionId", org.hamcrest.Matchers.equalTo("txn-mock-001"))
                .body("status", org.hamcrest.Matchers.equalTo("APPROVED"))
                .body("details", org.hamcrest.Matchers.containsString("visible in history"));
    }

    @Test(description = "MOCK: validar request esperado para registrar tarjeta.")
    public void shouldSendExpectedCardRegistrationRequest() {
        mockServer.enqueue(201, """
                {"cardId":456,"status":"REGISTERED"}
                """);

        client.registerCard(new CardRequest(123, "4111111111111111", "John Doe", "12/30", "123"))
                .then()
                .statusCode(201);

        String body = mockServer.lastRequestBody();
        Assert.assertTrue(body.contains("\"userId\":123"));
        Assert.assertTrue(body.contains("\"cardNumber\":\"4111111111111111\""));
        Assert.assertTrue(body.contains("\"cardHolder\":\"John Doe\""));
        Assert.assertTrue(body.contains("\"expirationDate\":\"12/30\""));
    }

    @DataProvider
    public Object[][] rejectedPayments() {
        return new Object[][] {
                {402, "REJECTED", "EXPECTED_MOCK insufficient funds"},
                {403, "REJECTED", "EXPECTED_MOCK blocked card"},
                {502, "ERROR", "EXPECTED_MOCK processor error"}
        };
    }

    private static final class LocalMockApiServer {
        private final HttpServer server;
        private final Queue<MockApiResponse> responses = new ArrayDeque<>();
        private String lastRequestBody;

        private LocalMockApiServer(HttpServer server) {
            this.server = server;
        }

        static LocalMockApiServer start() throws IOException {
            HttpServer httpServer = HttpServer.create(new InetSocketAddress(0), 0);
            LocalMockApiServer localServer = new LocalMockApiServer(httpServer);
            httpServer.createContext("/", localServer::handle);
            httpServer.start();
            return localServer;
        }

        void enqueue(int statusCode, String body) {
            responses.add(new MockApiResponse(statusCode, body));
        }

        String baseUrl() {
            return "http://localhost:" + server.getAddress().getPort();
        }

        String lastRequestBody() {
            return lastRequestBody;
        }

        void stop() {
            server.stop(0);
        }

        private void handle(HttpExchange exchange) throws IOException {
            lastRequestBody = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            MockApiResponse response = responses.remove();
            byte[] responseBytes = response.body().getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(response.statusCode(), responseBytes.length);
            try (OutputStream responseBody = exchange.getResponseBody()) {
                responseBody.write(responseBytes);
            }
        }
    }

    private record MockApiResponse(int statusCode, String body) {
    }
}
