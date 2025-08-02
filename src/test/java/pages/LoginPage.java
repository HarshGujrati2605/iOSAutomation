package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.CommonUtils;

public class LoginPage {
    private AppiumDriver driver;
    
    By username = By.xpath("//XCUIElementTypeTextField[@name='test-Username']");
    By password = By.xpath("//XCUIElementTypeSecureTextField[@name='test-Password']");
    By loginbtn = By.xpath("//XCUIElementTypeOther[@name='test-LOGIN']");
    By product = By.xpath("//XCUIElementTypeStaticText[@name=\"test-Item title\" and @label=\"Sauce Labs Onesie\"]");

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        CommonUtils util = new CommonUtils(driver);
    }

 

    public void login(String user, String pass) throws InterruptedException {
    	WebElement usernameField = CommonUtils.waitForElement(username);
        usernameField.sendKeys(user);
    	WebElement passwordField = CommonUtils.waitForElement(password);
    	passwordField.sendKeys(pass);
    	WebElement login = CommonUtils.waitForClickability(loginbtn);
    	login.click();
    	try {
    		Thread.sleep(4000);
		} catch (Exception e) {
			// TODO: handle exception
		}
    	CommonUtils.iSwipeDownToElement(product, "product");
    	
    	
       
    }
}
