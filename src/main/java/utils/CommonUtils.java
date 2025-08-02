package utils;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class CommonUtils {
	private static AppiumDriver driver;
	private static WebDriverWait wait;
	
	
	public CommonUtils(AppiumDriver driver) {
		super();
		this.driver = driver;
	}
	


	public static WebElement waitForElement(By locator) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        
    }
	
	
    
	 public static WebElement waitForClickability(By locator) {
		    wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        return wait.until(ExpectedConditions.elementToBeClickable(locator));
	    }

	    // Wait for element to be invisible
	    public boolean waitForInvisibility(By locator) {
	    	wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	    }

	    // Wait for presence in DOM (not necessarily visible)
	    public static WebElement waitForPresence(By locator) {
	    	wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	    }

	    // Wait for text to be present in element
	    public static boolean waitForTextToBePresent(By locator, String text) {
	    	wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
	    }

	    // Wait for alert to be present
	    public static void waitForAlert() {
	    	wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        wait.until(ExpectedConditions.alertIsPresent());
	    }
	    public static void tapByCoordinates(int x, int y) {
	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	        Sequence tap = new Sequence(finger, 1);
	        tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), x, y));
	        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
	        driver.perform(Arrays.asList(tap));
	    }
	    

		public static void iTapWithCoordinates(WebElement element, String elementName) throws InterruptedException {
			int leftX = element.getLocation().getX();
			int rightX = leftX + element.getSize().getWidth();
			int X = (leftX + rightX) / 2;
			int upperY = element.getLocation().getY();
			int lowerY = upperY + element.getSize().getHeight();
			int Y = (upperY + lowerY) / 2;
			tapByCoordinates(X, Y);
		}
		
		 public static void scrollDown() {
		        Dimension size = driver.manage().window().getSize();
		        int startX = size.getWidth() / 2;
		        int startY = (int) (size.getHeight() * 0.6);
		        int endY = (int) (size.getHeight() * 0.2);

		        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		        Sequence swipe = new Sequence(finger, 1);

		        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
		        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
		        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		        driver.perform(Arrays.asList(swipe));

		        System.out.println("I scrolled down");
		    }
		
		public static void iSwipeDownToElement(By elementlocator, String elementName) throws InterruptedException {
			boolean flag = true;
			int count = 0;

			while (flag) {
				System.out.println(flag);
				try {
					WebElement element = waitForElement(elementlocator);
					if (element.isDisplayed()) {
						System.out.println("element is displayed");
						flag = false;
					}
					else {
						System.out.println("scrollng down else");
						scrollDown();
					}
				} catch (Exception e) {
					if (count == 9) {
					} else {
						count += 1;
						Thread.sleep(1000);
						scrollDown();
						System.out.println("scrollng down catch");

					}
				}
			}

		}

    
    
}
