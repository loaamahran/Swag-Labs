package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class P03_CartPage {
    private final By pricesOfSelectedProductsLocator = By.xpath("//button[text()='REMOVE']//preceding-sibling::div[@class='inventory_item_price']");
    float totalPrice;
    private WebDriver driver;
    private By chekoutButton = By.linkText("CHECKOUT");

    public P03_CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTotalPriceOfSelectedProducts() {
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

    public boolean checkPrices(String price) {
        return getTotalPriceOfSelectedProducts().equals(price);
    }

    public P04_CheckoutPage clickOnCheckout() {
        Utility.clickElement(driver, chekoutButton);
        return new P04_CheckoutPage(driver);

    }
}
