package DriverFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static void setupDriver(String browser) {
/*3lshan y3ml switch 3la elbrowser ely hydholy
 akhliha to lowwer case 3lshan lw adany elesm small aw captial mydesh error
  */
        switch (browser.toLowerCase()) {
            case ("chrome"):
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                driverThreadLocal.set(new ChromeDriver());

                break;
            case ("firefox"):
                driverThreadLocal.set(new FirefoxDriver());
                break;
            case ("safari"):
                driverThreadLocal.set(new SafariDriver());
                break;
            default:
                driverThreadLocal.set(new EdgeDriver());
        }

    }

    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static void quitDriver() {
        getDriver().quit();
        driverThreadLocal.remove();
    }
}
