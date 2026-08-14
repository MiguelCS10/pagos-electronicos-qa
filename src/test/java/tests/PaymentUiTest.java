package tests;

import config.TestConfig;
import java.math.BigDecimal;
import model.PaymentRequest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.PaymentPage;

public class PaymentUiTest extends BaseUiTest {

    @Test(enabled = false, description = "TC-04 TODO_REQUIRES_REAL_FRONTEND: realizar pago con tarjeta registrada.")
    public void shouldPayWithRegisteredCard() {
        PaymentPage page = new PaymentPage(driver);
        page.open(TestConfig.BASE_WEB_URL);
        page.submitPayment(new PaymentRequest(123, 456, new BigDecimal("100.50"), "USD"));

        Assert.assertTrue(page.paymentResult().contains("aceptado"));
        Assert.assertFalse(page.transactionId().isBlank());
    }

    @Test(enabled = false, description = "TC-06 TODO_REQUIRES_REAL_FRONTEND: rechazar pago por fondos insuficientes.")
    public void shouldRejectPaymentWithInsufficientFunds() {
        PaymentPage page = new PaymentPage(driver);
        page.open(TestConfig.BASE_WEB_URL);
        page.submitPayment(new PaymentRequest(123, 456, new BigDecimal("999999.99"), "USD"));

        Assert.assertTrue(page.paymentResult().contains("fondos insuficientes"));
    }

    @Test(enabled = false, description = "TC-07 TODO_REQUIRES_REAL_FRONTEND: rechazar pago con tarjeta bloqueada.")
    public void shouldRejectPaymentWithBlockedCard() {
        PaymentPage page = new PaymentPage(driver);
        page.open(TestConfig.BASE_WEB_URL);
        page.submitPayment(new PaymentRequest(123, 999, new BigDecimal("100.50"), "USD"));

        Assert.assertTrue(page.paymentResult().contains("tarjeta bloqueada"));
    }

    @Test(enabled = false, description = "TC-08 TODO_REQUIRES_REAL_FRONTEND: manejar error del procesador.")
    public void shouldHandleProcessorError() {
        PaymentPage page = new PaymentPage(driver);
        page.open(TestConfig.BASE_WEB_URL);
        page.submitPayment(new PaymentRequest(123, 456, new BigDecimal("100.50"), "USD"));

        Assert.assertTrue(page.paymentResult().contains("procesador"));
    }
}
