package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import model.CardRequest;
import model.PaymentRequest;

public class PaymentApiClient {

    private final RequestSpecification request;

    public PaymentApiClient(String baseUrl) {
        this.request = RestAssured.given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .accept("application/json");
    }

    public Response registerCard(CardRequest cardRequest) {
        return RestAssured.given(request)
                .body(cardRequest)
                .post("/api/v1/cards");
    }

    public Response makePayment(PaymentRequest paymentRequest) {
        return RestAssured.given(request)
                .body(paymentRequest)
                .post("/api/v1/payments");
    }

    public Response getTransactions() {
        return RestAssured.given(request)
                .get("/api/v1/transactions");
    }

    public Response getTransaction(String transactionId) {
        return RestAssured.given(request)
                .pathParam("transactionId", transactionId)
                .get("/api/v1/transactions/{transactionId}");
    }
}
