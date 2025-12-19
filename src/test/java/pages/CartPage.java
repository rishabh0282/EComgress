// CartPage.java
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private By proceedCheckout = By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage proceedToCheckout() {
        driver.findElement(proceedCheckout).click();
        return new CheckoutPage(driver);
    }

    public boolean isProductInCart() {
        return !driver.findElements(By.xpath("//td[@class='cart_description']")).isEmpty();
    }
}

// CheckoutPage.java
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private By placeOrder = By.xpath("//a[contains(text(),'Place Order')]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void placeOrder() {
        driver.findElement(placeOrder).click();
        // Add payment steps if needed
    }
}