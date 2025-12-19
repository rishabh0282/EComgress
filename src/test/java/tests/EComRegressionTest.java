package tests;

import org.testng.annotations.*;
import org.testng.Assert;
import pages.*;
import utils.DriverManager;

public class EComRegressionTest {
    private HomePage homePage;

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(DriverManager.getDriver());
        homePage.open();
    }

    @AfterMethod
    public void teardown() {
        DriverManager.quitDriver();
    }

    @Test(priority = 1)
    public void testHomePageLoad() {
        Assert.assertTrue(homePage.isHomeVisible(), "Home page not loaded");
    }

    @Test(priority = 2)
    public void testSearchAndAddToCart() {
        ProductsPage productsPage = homePage.clickProducts();
        productsPage.searchProduct("Tshirt");
        productsPage.addFirstProductToCart();
        CartPage cartPage = homePage.clickCart();
        Assert.assertTrue(cartPage.isProductInCart(), "Product not added to cart");
    }

    @Test(priority = 3)
    public void testFullCheckoutFlow() {
        // Requires logged-in user — add login if needed
        ProductsPage productsPage = homePage.clickProducts();
        productsPage.addFirstProductToCart();
        CartPage cartPage = homePage.clickCart();
        CheckoutPage checkout = cartPage.proceedToCheckout();
        checkout.placeOrder();
        // Verify order confirmation
        Assert.assertTrue(DriverManager.getDriver().getPageSource().contains("Order Placed!"));
    }

}