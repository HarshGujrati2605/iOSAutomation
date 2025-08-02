package tests;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import driverutil.DriverManager;
import driverutil.Hooks;
import pages.LoginPage;

public class LoginTest extends Hooks {

    @BeforeSuite
	@Parameters("platform")
    public void setUp(@Optional("ios") String platform) {
        driver = DriverManager.getDriver(platform);
        LoginPage page = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }


    @Test
    public void testValidLogin() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        
    }
}
