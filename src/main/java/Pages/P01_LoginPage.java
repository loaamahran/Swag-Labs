package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P01_LoginPage {
    WebDriver driver;
    private By usernameLocator = By.id("user-name");
    private By passwordLocator = By.id("password");
    private By login = By.id("login-button");

    public P01_LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public P01_LoginPage enterUsername(String username) {
        Utility.sendKeys(driver, usernameLocator, username);
        return this;
    }

    public P01_LoginPage enterPassword(String password) {
        Utility.sendKeys(driver, passwordLocator, password);
        return this;
    }

    public P02_LandingPage clickLogin() {
        Utility.clickElement(driver, login);
        return new P02_LandingPage(driver);
    }

    public boolean assertLogin(String expected) {
        return driver.getCurrentUrl().equals(expected);
    }
}
