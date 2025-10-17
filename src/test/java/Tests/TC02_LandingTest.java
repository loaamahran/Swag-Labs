package Tests;

import Listeners.ITestResultListener;
import Listeners.InvokeMethodListener;
import Pages.P01_LoginPage;
import Pages.P02_LandingPage;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import static DriverFactory.DriverFactory.*;

@Listeners({InvokeMethodListener.class, ITestResultListener.class})

public class TC02_LandingTest {
    String username = DataUtils.getJsonData("LoginData", "username");
    String password = DataUtils.getJsonData("LoginData", "password");//bdl m kol mra aktbo tht abady 3la til

    public TC02_LandingTest() throws FileNotFoundException {
    }

    @BeforeMethod
    public void setup() throws IOException {
        setupDriver(DataUtils.getPropertyValue("environments", "Browser"));
        LogsUtils.info("Chrome browser is opened");
        getDriver().get(DataUtils.getPropertyValue("environments", "URL"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void checkingNumberOfSelectedProductsTc() throws FileNotFoundException {
        new P01_LoginPage(getDriver()).enterUsername(username).
                enterPassword(password).
                clickLogin().
                addAllProductsToCart();
        LogsUtils.info("Number of added products");
        Assert.assertTrue(new P02_LandingPage(getDriver()).comparingNumberOfSelectedProducts());
    }

    @Test
    public void addingRandomProductsToCartTc() {
        new P01_LoginPage(getDriver()).enterUsername(username).
                enterPassword(password).
                clickLogin().
                addRandomProducts(3, 6);
    }

    @Test
    public void clickOnCartIconTc() throws IOException {
        new P01_LoginPage(getDriver()).enterUsername(username).
                enterPassword(password).
                clickLogin().
                addRandomProducts(3, 6).
                clickOnCartIcon();
        new P02_LandingPage(getDriver()).verifyCartyURL(DataUtils.getPropertyValue("environments", "CART_URL"));
    }

    @AfterMethod
    public void tearDown() {
        quitDriver();
    }
}
