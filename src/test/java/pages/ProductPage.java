package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage extends BasePage {
    private By searchBox = By.id("search_product");
    private By searchBtn = By.id("submit_search");
    private By firstProductAddToCart = By.xpath("(//a[@data-product-id='1'])[1]");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBtn).click();
    }

    public void addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProductAddToCart)).click();
        // Handle modal if appears
        By continueShopping = By.xpath("//button[contains(text(),'Continue Shopping')]");
        if (isElementPresent(continueShopping)) {
            driver.findElement(continueShopping).click();
        }
    }

    private boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }
}