package Utilities;

import com.assertthat.selenium_shutterbug.core.Capture;
import com.assertthat.selenium_shutterbug.core.Shutterbug;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Utility {
    private static final String SCREENSHOTS_PATH = "test-outputs/Screenshots/";

    //Clickable function btakhod click 3ady bta3 selenium zyada 3liha an adelo wait lhd m element yb2a clickable
    public static void clickElement(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.elementToBeClickable(locator));
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(locator));

        driver.findElement(locator).click();
    }

    //Nfs elfkra fe send key 3yzah y3ml wait
    public static void sendKeys(WebDriver driver, By locator, String text) {
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).sendKeys(text);
    }

    public static WebDriverWait generalWait(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public static WebElement findWebElement(WebDriver driver, By locator) {
        return driver.findElement(locator);
    }

    public static void scrolling(WebDriver driver, By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", findWebElement(driver, locator));
    }

    public static String getTimeStamp() {
        return new SimpleDateFormat("YYYY-MM-dd-h-m-ssa").format(new Date());
    }

    public static void takeScreenShot(WebDriver driver, String screenShotName) throws IOException {
        //Capture Screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        //Save Screenshot to file
        File dest = new File(SCREENSHOTS_PATH + screenShotName + "-" + getTimeStamp() + ".png");
        FileUtils.copyFile(src, dest);
    }

    //Attach Screenshot to allure
//Allure.addAttachment(screenShotName, Files.newInputStream(Path.of(dest.getPath())));
    public static void selectingFromDropdown(WebDriver driver, By locator, String option) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementSelectionStateToBe(locator, true));
        new Select(findWebElement(driver, locator)).selectByVisibleText(option);
    }

    public static String getText(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElement(locator).getText();

    }

    //Msh mhtag a3ml screenshot name howa elibtary btsmy b time stamp
    public static void takeFullScreenShot(WebDriver driver, By locator) {
        Shutterbug.shootPage(driver, Capture.FULL_SCROLL).highlight(findWebElement(driver, locator)).save(SCREENSHOTS_PATH);
    }

    public static int generateRandomNumber(int upperBound) {
        //+1 to make upperbound included
        //Momken y3ml generate l nfs elrkm mrten f y3ml remove b3d eladd
        return new Random().nextInt(upperBound) + 1;
    }

    public static Set<Integer> generateUniqueNumbers(int numberOfNeeded, int totalNumberOfProducts) {
        Set<Integer> generatedNumbers = new HashSet<>();
        while (generatedNumbers.size() < numberOfNeeded) {
            int randomNumber = generateRandomNumber(totalNumberOfProducts);
            generatedNumbers.add(randomNumber);
        }
        return generatedNumbers;

    }

    public static boolean VerifyURL(WebDriver driver, String expectedURL) {
        try {
            generalWait(driver).until(ExpectedConditions.urlToBe(expectedURL));
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public static Set<Cookie> getAllCookies(WebDriver driver) {
        return driver.manage().getCookies();
    }

    public static void restoreSession(WebDriver driver, Set<Cookie> cookies) {
        for (Cookie cookie : cookies) {
            driver.manage().addCookie(cookie);

        }
    }
}

//Set >>Unique Numbers
//Call generate and add into set