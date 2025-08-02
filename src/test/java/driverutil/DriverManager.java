package driverutil;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.URL;

public class DriverManager {
    private static AppiumDriver driver;

    private DriverManager() {}

    public static AppiumDriver getDriver(String platform) {
        if (driver == null) {
            try {
                DesiredCapabilities caps = new DesiredCapabilities();
                

                if (platform.equalsIgnoreCase("android")) {
                	caps.setCapability("automationName", "UiAutomator2");
                    caps.setCapability("platformName", "Android");
                    caps.setCapability("platformVersion", "13.0");
                    caps.setCapability("deviceName", "Android Emulator");
                    caps.setCapability("app", System.getProperty("user.dir") + "/apps/AndroidApp.apk");
                    driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

                } else if (platform.equalsIgnoreCase("ios")) {
                    caps.setCapability("platformName", "iOS");
                    caps.setCapability("appium:platformVersion", "18.1");
                    caps.setCapability("appium:deviceName", "iPhone 16 Pro Max");
                    caps.setCapability("appium:automationName", "XCUITest");
                    caps.setCapability("appium:udid", "E6CEAA8D-4A53-4E65-B813-D67D979D13B1");
                    caps.setCapability("appium:app", "/Users/harshgujrati/eclipse-workspace/SaucedemoAutomation/src/test/resources/apps/App.zip");

                    driver = new IOSDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
    

}
