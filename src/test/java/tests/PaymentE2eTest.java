package tests;

import config.TestConfig;
import java.math.BigDecimal;
import model.CardRequest;
import model.PaymentRequest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CardRegistrationPage;
import pages.PaymentPage;
import pages.TransactionHistoryPage;

public class PaymentE2eTest extends BaseUiTest {

    @Test(enabled = false, description = "TC-12 TODO_REQUIRES_REAL_FRONTEND_AND_BACKEND: pago e historial consistentes.")
    public void shouldShowSuccessfulPaymentInHistory() {
        CardRegistrationPage cardPage = new CardRegistrationPage(driver);
        cardPage.open(TestConfig.BASE_WEB_URL);
        cardPage.submitCard(new CardRequest(123, "4111111111111111", "John Doe", "12/30", "123"));
        Assert.assertTrue(cardPage.successMessage().contains("registrada"));

        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.open(TestConfig.BASE_WEB_URL);
        paymentPage.submitPayment(new PaymentRequest(123, 456, new BigDecimal("100.50"), "USD"));
        Assert.assertTrue(paymentPage.paymentResult().contains("aceptado"));

        TransactionHistoryPage historyPage = new TransactionHistoryPage(driver);
        historyPage.open(TestConfig.BASE_WEB_URL);
        historyPage.searchTransaction(paymentPage.transactionId());

        Assert.assertTrue(historyPage.containsTransaction(paymentPage.transactionId()));
    }

    @Test(enabled = false, description = "TODO_KNOWN_DEFECT_REGRESSION: historial no muestra pagos de ultimas 24 horas.")
    public void shouldDisplayPaymentCreatedInLast24HoursInHistory() {
        shouldShowSuccessfulPaymentInHistory();
    }
}
