package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P06_FinishingOrder {
    private final By thanksMessage = By.tagName("h2");
    WebDriver driver;

    public P06_FinishingOrder(WebDriver driver) {
        this.driver = driver;
    }

    public boolean displayMessage() {
        return driver.findElement(thanksMessage).isDisplayed();
    }
}



