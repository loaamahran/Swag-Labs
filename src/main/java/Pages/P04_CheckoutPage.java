package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P04_CheckoutPage {
    private final WebDriver driver;
    private final By firstNameLocator = By.id("first-name");
    private final By lastNameLocator = By.id("last-name");
    private final By postalCodeLocator = By.id("postal-code");
    private final By continueButtonLocator = By.xpath("//input[@type='submit']");

    public P04_CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public P04_CheckoutPage addFirstName(String firstName) {
        Utility.sendKeys(driver, firstNameLocator, firstName);
        return this;
    }

    public P04_CheckoutPage addLastName(String lastName) {
        Utility.sendKeys(driver, lastNameLocator, lastName);
        return this;
    }

    public P04_CheckoutPage addPostalCode(String postalCode) {
        Utility.sendKeys(driver, postalCodeLocator, postalCode);
        return this;
    }

    public P05_OverviewPage clickOnContinueButton() {
        Utility.clickElement(driver, continueButtonLocator);
        return new P05_OverviewPage(driver);
    }

    public boolean verifyURL(String URL) {
        return Utility.VerifyURL(driver, URL);
    }
}
