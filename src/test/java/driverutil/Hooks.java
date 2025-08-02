package driverutil;



import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import io.appium.java_client.AppiumDriver;

public class Hooks {
	
	  protected AppiumDriver driver;

	    @BeforeMethod
		@Parameters("platform")
	    public void setUp(String platform) {
	        driver = DriverManager.getDriver(platform);
	    }

	    @AfterMethod
	    public void tearDown() {
	        DriverManager.quitDriver();
	    }

}
