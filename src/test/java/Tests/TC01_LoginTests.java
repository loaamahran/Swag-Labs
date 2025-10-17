package Tests;

import Listeners.ITestResultListener;
import Listeners.InvokeMethodListener;
import Pages.P01_LoginPage;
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

import static DriverFactory.DriverFactory.getDriver;
import static DriverFactory.DriverFactory.setupDriver;

@Listeners({InvokeMethodListener.class, ITestResultListener.class})
public class TC01_LoginTests {

    String username = DataUtils.getJsonData("LoginData", "username");
    String password = DataUtils.getJsonData("LoginData", "password");//bdl m kol mra aktbo tht abady 3la til
    String HomeURL = DataUtils.getPropertyValue("environments", "HomeURL");

    public TC01_LoginTests() throws IOException {
    }

    @BeforeMethod
    public void setup() throws IOException {
        setupDriver(DataUtils.getPropertyValue("environments", "Browser"));
        LogsUtils.info("Chrome browser is opened");
        getDriver().get(DataUtils.getPropertyValue("environments", "URL"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void validLoginTest() throws FileNotFoundException {
        new P01_LoginPage(getDriver()).enterUsername(username).
                enterPassword(password).
                clickLogin();
        Assert.assertTrue(new P01_LoginPage(getDriver()).assertLogin(HomeURL));

    }

    @AfterMethod
    public void tearDown() {
        getDriver().quit();
    }
}

