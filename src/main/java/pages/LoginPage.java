package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

	WebDriver driver;

	By signInBtn = By.id("signin");
	By username = By.id("react-select-2-input");
	By password = By.id("react-select-3-input");
	By loginBtn = By.id("login-btn");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	// ✅ NO parameters
	public void login() {

		WaitUtils.waitForClickable(driver, signInBtn).click();

		WaitUtils.waitForVisible(driver, username).clear();
		WaitUtils.waitForVisible(driver, username).sendKeys("Demouser");
		driver.findElement(username).sendKeys(Keys.ENTER);
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WaitUtils.waitForVisible(driver, password).clear();
		WaitUtils.waitForVisible(driver, password).sendKeys("testingisfun99");
		driver.findElement(password).sendKeys(Keys.ENTER);
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WaitUtils.waitForClickable(driver, loginBtn).click();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}
}
