package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.WaitUtils;

public class CartPage {

	WebDriver driver;

	By cartIcon = By.className("bag");
	By checkoutBtn = By.className("buy-btn");

	public CartPage(WebDriver driver) {
		this.driver = driver;
	}

	public void proceedToCheckout() {
		WaitUtils.waitForClickable(driver, cartIcon).click();
		WaitUtils.waitForClickable(driver, checkoutBtn).click();
	}

	public void removeItemFromCart() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// ❌ Close icon = remove item
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".float-cart__close-btn"))).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		System.out.println("Item removed from cart");

	}

	public boolean isCartEmpty() {
		// TODO Auto-generated method stub
		return driver.getPageSource().contains("No Items");
	}

}
