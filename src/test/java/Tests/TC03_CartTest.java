package Tests;

import Listeners.ITestResultListener;
import Listeners.InvokeMethodListener;
import Pages.P01_LoginPage;
import Pages.P02_LandingPage;
import Pages.P03_CartPage;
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

public class TC03_CartTest {
    String username = DataUtils.getJsonData("LoginData", "username");
    String password = DataUtils.getJsonData("LoginData", "password");//bdl m kol mra aktbo tht abady 3la til

    public TC03_CartTest() throws FileNotFoundException {
    }

    @BeforeMethod
    public void setup() throws IOException {
        setupDriver(DataUtils.getPropertyValue("environments", "Browser"));
        LogsUtils.info("Chrome browser is opened");
        getDriver().get(DataUtils.getPropertyValue("environments", "URL"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void addingRandomProductsToCartTc() {
        String totalPrice = new P01_LoginPage(getDriver()).enterUsername(username).
                enterPassword(password).
                clickLogin().
                addRandomProducts(3, 6).
                getTotalPriceOfProducts();
        new P02_LandingPage(getDriver()).clickOnCartIcon();

        Assert.assertTrue(new P03_CartPage(getDriver()).checkPrices(totalPrice));
    }

    @AfterMethod
    public void tearDown() {
        quitDriver();
    }
}

