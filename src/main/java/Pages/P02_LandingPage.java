package Pages;

import Utilities.LogsUtils;
import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Set;

public class P02_LandingPage {
    static float totalPrice = 0;
    private static List<WebElement> allProducts;
    private static List<WebElement> selectedProducts;
    // private final By addToCartButtonForAllProducts = By.xpath("//button[contains(text(),'ADD')]");
    private final By addToCartButtonForAllProducts = By.xpath("//button[@class]");
    private final By numberOfProductsOnCartIcon = RelativeLocator.with(By.tagName("span")).near(By.id("shopping_cart_container"));
    private final By numberOfSelectedProducts = By.xpath("//button[contains(text(),'Remove')]");
    private final By cartIcon = By.xpath("//a[@href='./cart.html']");
    private final By pricesOfSelectedProductsLocator = By.xpath("//button[text()='REMOVE']//preceding-sibling::div[@class='inventory_item_price']");
    WebDriver driver;

    public P02_LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    public By getNumberOfSeleceted() {
        return numberOfProductsOnCartIcon;
    }

    public P02_LandingPage addAllProductsToCart() {
        allProducts = driver.findElements(addToCartButtonForAllProducts);//6 products
//To click all
//Wrong approach hydeny stale exception: for(WebElement product:allProducts) {
//Agebo k locator msh web element locator kolo sabet w feh haga whada bttgyr dh kda dynamix locator

        for (int i = 1; i <= allProducts.size(); i++) {
            By addToCartButtonForAllProducts = By.xpath("(//button[@class])[" + i + "]");//Dynamic Locator
            Utility.clickElement(driver, addToCartButtonForAllProducts);
        }
        return this;
    }

    /// if no products and  all this function will give me error

    public String getNumberOfProductsOnCartIcon() {
        try {
            return Utility.getText(driver, numberOfProductsOnCartIcon);
        } catch (Exception e) {
            LogsUtils.error("Error: " + e.getMessage());
            return "0";
        }
    }

    public String getNumberOfSelectedProducts() {
        try {
            selectedProducts = driver.findElements(numberOfSelectedProducts);
            return String.valueOf(selectedProducts.size());
        } catch (Exception e) {
            LogsUtils.error("Error: " + e.getMessage());
            return "0";
        }
    }

    public P02_LandingPage addRandomProducts(int numberOfProducts, int totalNumberOfProducts) {
        Set<Integer> randomNumbers = Utility.generateUniqueNumbers(numberOfProducts, totalNumberOfProducts);
        for (int random : randomNumbers) {
            LogsUtils.info("randomNumber" + random);
            By addToCartButtonForAllProducts = By.xpath("(//button[@class])[" + random + "]");//Dynamic Locator
            Utility.clickElement(driver, addToCartButtonForAllProducts);
        }
        return this;
    }

    public boolean comparingNumberOfSelectedProducts() {
        return getNumberOfProductsOnCartIcon().equals(getNumberOfSelectedProducts());
    }

    public P03_CartPage clickOnCartIcon() {
        Utility.clickElement(driver, cartIcon);
        return new P03_CartPage(driver);
    }

    public boolean verifyCartyURL(String expectedURL) {
        try {
            Utility.generalWait(driver).until(ExpectedConditions.urlToBe(expectedURL));

        } catch (Exception e) {
            return false;
        }

        return true;
    }

    public String getTotalPriceOfProducts() {
        try {
            List<WebElement> priceOfSelectedProducts = driver.findElements(pricesOfSelectedProductsLocator);
            for (int i = 1; i <= priceOfSelectedProducts.size(); i++) {
                By elements = By.xpath(("//button[text()='REMOVE']//preceding-sibling::div[@class='inventory_item_price'])[" + i + "]"));
                String priceText = Utility.getText(driver, elements);
                //a3ml replace l kol $ k2ny bmsha
                totalPrice += Float.parseFloat(priceText.replace("$", ""));
            }
            return String.valueOf(totalPrice);
        } catch (Exception e) {
            return "0";
        }
    }

}
