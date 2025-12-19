package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    private By signupLogin = By.xpath("//a[i[@class='fa fa-lock']]");
    private By products = By.xpath("//a[contains(text(),'Products')]");
    private By cart = By.xpath("//a[contains(text(),'Cart')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://www.automationexercise.com/");
    }

    public LoginPage clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLogin)).click();
        return new LoginPage(driver);
    }

    public ProductsPage clickProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(products)).click();
        return new ProductsPage(driver);
    }

    public CartPage clickCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cart)).click();
        return new CartPage(driver);
    }

    public boolean isHomeVisible() {
        return driver.getTitle().contains("Automation Exercise");
    }
}