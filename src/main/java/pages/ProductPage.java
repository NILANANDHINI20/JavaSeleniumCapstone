package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class ProductPage {

	WebDriver driver;

	By firstProductAddBtn = By.xpath("(//div[@class='shelf-item__buy-btn'])[1]");
	By secondProductAddBtn = By.xpath("(//div[@class='shelf-item__buy-btn'])[2]");

	public ProductPage(WebDriver driver) {
		this.driver = driver;
	}

	public void addProductToCart() {
		WaitUtils.waitForClickable(driver, firstProductAddBtn).click();
		WaitUtils.waitForClickable(driver, secondProductAddBtn).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void openCart() {
	    driver.findElement(By.className("bag")).click();
	}

}
