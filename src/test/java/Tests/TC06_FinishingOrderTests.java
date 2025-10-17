package Tests;

import Pages.P01_LoginPage;
import Pages.P02_LandingPage;
import Pages.P05_OverviewPage;
import Pages.P06_FinishingOrder;
import Utilities.DataUtils;
import Utilities.LogsUtils;
import com.github.javafaker.Faker;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import static DriverFactory.DriverFactory.*;

public class TC06_FinishingOrderTests {
    String username = DataUtils.getJsonData("LoginData", "username");
    String password = DataUtils.getJsonData("LoginData", "password");//bdl m kol mra aktbo tht abady 3la til
    Faker faker = new Faker();
    String firstName = "x";
    String lastName = "y";
    String postalCode = String.valueOf(faker.number().digits(5));

    public TC06_FinishingOrderTests() throws FileNotFoundException {
    }

    @BeforeMethod
    public void setup() throws IOException {
        setupDriver(DataUtils.getPropertyValue("environments", "Browser"));
        LogsUtils.info("Chrome browser is opened");
        getDriver().get(DataUtils.getPropertyValue("environments", "URL"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void finishOrderTc() throws IOException {
        //TODO:Login Steps
        new P01_LoginPage(getDriver()).enterUsername(username).
                enterPassword(password).
                clickLogin();
        //TODO:Cart Steps
        //b2sm bs elsteps

        new P02_LandingPage(getDriver()).addRandomProducts(3, 6).
                clickOnCartIcon().
                clickOnCheckout().
                addFirstName(firstName).
                addLastName(lastName).
                addPostalCode(postalCode).
                clickOnContinueButton();
        new P05_OverviewPage(getDriver()).clickOnFinishingOrder();
        Assert.assertTrue(new P06_FinishingOrder(getDriver()).displayMessage());
    }

    @AfterMethod
    public void tearDown() {
        quitDriver();
    }
}
