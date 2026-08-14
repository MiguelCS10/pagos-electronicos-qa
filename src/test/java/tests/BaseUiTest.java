package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseUiTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        throw new IllegalStateException("TODO_REQUIRES_REAL_FRONTEND: configure WebDriver and real base URL.");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
