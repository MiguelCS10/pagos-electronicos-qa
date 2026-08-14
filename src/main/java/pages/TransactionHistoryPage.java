package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waits;

public class TransactionHistoryPage {

    private final WebDriver driver;
    private final Waits waits;

    private final By transactionSearchInput = By.cssSelector("[data-testid='TODO-transaction-search']");
    private final By searchButton = By.cssSelector("[data-testid='TODO-search-transaction']");
    private final By transactionRow = By.cssSelector("[data-testid='TODO-transaction-row']");

    public TransactionHistoryPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    public void open(String baseWebUrl) {
        driver.get(baseWebUrl + "/TODO-transaction-history");
    }

    public void searchTransaction(String transactionId) {
        waits.visible(transactionSearchInput).sendKeys(transactionId);
        waits.clickable(searchButton).click();
    }

    public boolean containsTransaction(String expectedTransactionId) {
        return waits.visible(transactionRow).getText().contains(expectedTransactionId);
    }
}
