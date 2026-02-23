package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutPage {

	WebDriver driver;

	By firstName = By.id("firstNameInput");
	By lastName = By.id("lastNameInput");
	By address = By.id("addressLine1Input");
	By state = By.id("provinceInput");
	By pincode = By.id("postCodeInput");
	By submitBtn = By.id("checkout-shipping-continue");

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
	}

	public void placeOrder() throws InterruptedException {

		WaitUtils.waitForVisible(driver, firstName).sendKeys("Nilanandhini");
		driver.findElement(lastName).sendKeys("Raj");
		driver.findElement(address).sendKeys("Chennai");
		driver.findElement(state).sendKeys("Tamilnadu");
		driver.findElement(pincode).sendKeys("600126");
		Thread.sleep(3000);

		WaitUtils.waitForClickable(driver, submitBtn).click();
	}
}
