package tests;

import config.TestConfig;
import model.CardRequest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CardRegistrationPage;

public class CardRegistrationUiTest extends BaseUiTest {

    @Test(enabled = false, description = "TC-01 TODO_REQUIRES_REAL_FRONTEND: registrar tarjeta valida via UI.")
    public void shouldRegisterValidCard() {
        CardRegistrationPage page = new CardRegistrationPage(driver);
        page.open(TestConfig.BASE_WEB_URL);
        page.submitCard(new CardRequest(123, "4111111111111111", "John Doe", "12/30", "123"));

        Assert.assertTrue(page.successMessage().contains("registrada"));
    }

    @Test(
            enabled = false,
            dataProvider = "invalidCards",
            description = "TC-02 TODO_REQUIRES_REAL_FRONTEND: rechazar tarjetas invalidas o expiradas."
    )
    public void shouldRejectInvalidOrExpiredCards(CardRequest invalidCard, String expectedMessage) {
        CardRegistrationPage page = new CardRegistrationPage(driver);
        page.open(TestConfig.BASE_WEB_URL);
        page.submitCard(invalidCard);

        Assert.assertTrue(page.validationMessage().contains(expectedMessage));
    }

    @Test(
            enabled = false,
            dataProvider = "invalidFields",
            description = "TC-03 TODO_REQUIRES_REAL_FRONTEND: validar campos vacios o incorrectos."
    )
    public void shouldValidateRequiredAndMalformedFields(CardRequest invalidCard, String expectedMessage) {
        CardRegistrationPage page = new CardRegistrationPage(driver);
        page.open(TestConfig.BASE_WEB_URL);
        page.submitCard(invalidCard);

        Assert.assertTrue(page.validationMessage().contains(expectedMessage));
    }

    @DataProvider
    public Object[][] invalidCards() {
        return new Object[][] {
                {new CardRequest(123, "1234567890123456", "John Doe", "12/30", "123"), "numero invalido"},
                {new CardRequest(123, "411111", "John Doe", "12/30", "123"), "numero incompleto"},
                {new CardRequest(123, "4111111111111111", "John Doe", "01/20", "123"), "tarjeta expirada"}
        };
    }

    @DataProvider
    public Object[][] invalidFields() {
        return new Object[][] {
                {new CardRequest(123, "", "John Doe", "12/30", "123"), "obligatorio"},
                {new CardRequest(123, "4111111111111111", "John123", "12/30", "123"), "nombre invalido"},
                {new CardRequest(123, "4111111111111111", "John Doe", "1230", "123"), "formato invalido"},
                {new CardRequest(123, "4111111111111111", "John Doe", "12/30", ""), "datos incompletos"}
        };
    }
}
