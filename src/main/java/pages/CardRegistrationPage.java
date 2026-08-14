package pages;

import model.CardRequest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waits;

public class CardRegistrationPage {

    private final WebDriver driver;
    private final Waits waits;

    private final By cardNumberInput = By.cssSelector("[data-testid='TODO-card-number']");
    private final By cardHolderInput = By.cssSelector("[data-testid='TODO-card-holder']");
    private final By expirationDateInput = By.cssSelector("[data-testid='TODO-expiration-date']");
    private final By cvvInput = By.cssSelector("[data-testid='TODO-cvv']");
    private final By registerButton = By.cssSelector("[data-testid='TODO-register-card']");
    private final By successMessage = By.cssSelector("[data-testid='TODO-card-registration-success']");
    private final By validationMessage = By.cssSelector("[data-testid='TODO-card-validation-message']");

    public CardRegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    public void open(String baseWebUrl) {
        driver.get(baseWebUrl + "/TODO-card-registration");
    }

    public void submitCard(CardRequest card) {
        waits.visible(cardNumberInput).sendKeys(card.getCardNumber());
        waits.visible(cardHolderInput).sendKeys(card.getCardHolder());
        waits.visible(expirationDateInput).sendKeys(card.getExpirationDate());
        waits.visible(cvvInput).sendKeys(card.getCvv());
        waits.clickable(registerButton).click();
    }

    public String successMessage() {
        return waits.visible(successMessage).getText();
    }

    public String validationMessage() {
        return waits.visible(validationMessage).getText();
    }
}
