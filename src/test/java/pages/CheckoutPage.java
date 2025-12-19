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