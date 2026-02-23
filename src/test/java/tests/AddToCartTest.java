package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;   
import utils.ConfigReader;
import utils.WebDriverFactory;

public class AddToCartTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverFactory.getDriver("chrome");
        driver.manage().window().maximize();
        driver.get(ConfigReader.getUrl());
    }

    @Test
    public void addToCart() {

        new LoginPage(driver).login();

        ProductPage product = new ProductPage(driver);
        product.addProductToCart();

       
        product.openCart();

        
        CartPage cart = new CartPage(driver);
        cart.removeItemFromCart();

        
        if(cart.isCartEmpty()) {
            System.out.println("Cart is empty - Remove success");
        } else {
            System.out.println("Item still present");
        }

    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
