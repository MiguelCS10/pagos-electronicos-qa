package pages;

import model.PaymentRequest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waits;

public class PaymentPage {

    private final WebDriver driver;
    private final Waits waits;

    private final By cardSelector = By.cssSelector("[data-testid='TODO-card-selector']");
    private final By amountInput = By.cssSelector("[data-testid='TODO-payment-amount']");
    private final By currencySelector = By.cssSelector("[data-testid='TODO-currency']");
    private final By payButton = By.cssSelector("[data-testid='TODO-pay']");
    private final By paymentResult = By.cssSelector("[data-testid='TODO-payment-result']");
    private final By transactionId = By.cssSelector("[data-testid='TODO-transaction-id']");

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    public void open(String baseWebUrl) {
        driver.get(baseWebUrl + "/TODO-payments");
    }

    public void submitPayment(PaymentRequest payment) {
        waits.visible(cardSelector).sendKeys(String.valueOf(payment.getCardId()));
        waits.visible(amountInput).sendKeys(payment.getAmount().toPlainString());
        waits.visible(currencySelector).sendKeys(payment.getCurrency());
        waits.clickable(payButton).click();
    }

    public String paymentResult() {
        return waits.visible(paymentResult).getText();
    }

    public String transactionId() {
        return waits.visible(transactionId).getText();
    }
}
