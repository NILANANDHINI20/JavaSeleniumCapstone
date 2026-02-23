package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;
import utils.ConfigReader;
import utils.WebDriverFactory;

public class CheckoutTest {

	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = WebDriverFactory.getDriver("chrome");
		driver.manage().window().maximize();
		driver.get(ConfigReader.getUrl());
	}

	@Test
	public void loginToCheckoutFlow() throws InterruptedException {

		LoginPage lp = new LoginPage(driver);
		ProductPage pp = new ProductPage(driver);
		CartPage cp = new CartPage(driver);		
		CheckoutPage chk = new CheckoutPage(driver);

		// 1️.Login
		lp.login();

		// 2️. Add product
		pp.addProductToCart();

		// 3️. Cart → Checkout
		cp.proceedToCheckout();

		// 4️.Fill address & place order
		chk.placeOrder();
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}
}
