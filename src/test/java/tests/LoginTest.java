package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import pages.LoginPage;
import utils.ConfigReader;
import utils.WebDriverFactory;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
    	driver = WebDriverFactory.getDriver("chrome");
        driver.manage().window().maximize();
        driver.get(ConfigReader.getUrl());
    }

    @Test
    public void loginTest() {
        LoginPage lp = new LoginPage(driver);
        lp.login();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
