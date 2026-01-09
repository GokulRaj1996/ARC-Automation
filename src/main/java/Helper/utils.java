package Helper;

//import io.appium.java_client.MobileElement;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

import io.appium.java_client.*;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.*;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.lang.model.element.Element;

public class utils {
    public static boolean appState;

    public static void doubleTap(SHAFT.GUI.WebDriver driver, By locator) throws InterruptedException {
        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();
        utils.waitForElementToPresent(driver,locator,9);
        WebElement element = driver.getDriver().findElement(locator);
        org.openqa.selenium.Point point = element.getLocation();
        int x = point.getX() + (element.getSize().getWidth() / 2);
        int y = point.getY() + (element.getSize().getHeight() / 2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence doubleTap = new Sequence(finger, 1);

        // First tap
        doubleTap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), x, y));
        doubleTap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        doubleTap.addAction(new Pause(finger, Duration.ofMillis(100)));
        doubleTap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Pause between taps
        doubleTap.addAction(new Pause(finger, Duration.ofMillis(100)));

        // Second tap
        doubleTap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        doubleTap.addAction(new Pause(finger, Duration.ofMillis(100)));
        doubleTap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        appiumDriver.perform(Collections.singletonList(doubleTap));
    }

    public static void tapOnNativeDelete(SHAFT.GUI.WebDriver driver, int numberOfTaps, String PageName) {
        final By deleteOnMarket = AppiumBy.accessibilityId("delete");
        final By deleteOnTrade = AppiumBy.accessibilityId("Delete");
        if (PageName.equalsIgnoreCase("Market")) {
            for (int i = 0; i < numberOfTaps; i++) {
                driver.touch().tap(deleteOnMarket);
            }
            driver.touch().tap(AppiumBy.accessibilityId("Return"));
        } else if (PageName.equalsIgnoreCase("Trade")) {
            for (int i = 0; i < numberOfTaps; i++) {
                driver.touch().tap(deleteOnTrade);
            }
        }

    }
    public static void selectCalenderNextDay_ios(SHAFT.GUI.WebDriver driver) {
        // Get all picker wheels (day, month, year)
        By wheelsLocator = By.className("XCUIElementTypePickerWheel") ;
        waitForElementToPresent(driver,wheelsLocator,5);
        List<WebElement> wheels = driver.getDriver().findElements(wheelsLocator);

// Assuming: wheels.get(0) = Day, wheels.get(1) = Month, wheels.get(2) = Year
        ;  // Set the day to 6
        WebElement picker = wheels.get(0);

        HashMap<String, Object> params = new HashMap<>();
        params.put("element", ((RemoteWebElement) picker).getId());
        params.put("order", "next");     // "next" for down (e.g., 5 → 6), "previous" for up
        params.put("offset", 0.15);      // how far to swipe, try 0.10–0.25

        JavascriptExecutor js = (JavascriptExecutor) driver.getDriver();
        js.executeScript("mobile: selectPickerWheelValue", params);

    }

    public static void longPress(SHAFT.GUI.WebDriver driver, By locator) {

        WebElement element = driver.getDriver().findElement(locator);
        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();

        // Get the center of the element (optional for better precision)
        int centerX = element.getRect().getX() + (element.getRect().getWidth() / 2);
        int centerY = element.getRect().getY() + (element.getRect().getHeight() / 2);

        // Define the PointerInput (touch interaction)
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        // Create the sequence for long press
        Sequence longPress = new Sequence(finger, 0)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY)) // Move to element
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg())) // Press down
                .addAction(new Pause(finger, Duration.ofSeconds(1))) // Hold for 1 second
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg())); // Release

        // Perform the action
        appiumDriver.perform(Collections.singletonList(longPress));
    }


    public static void killAndLaunchApp(SHAFT.GUI.WebDriver driver) {
        Instant start = Instant.now();
        /// App State
        String capitalPackage = "com.alrajhicapital.capital";
        String nonCapitalPackage = "com.alrajhicapital";
//		String activityCapital = ((InteractsWithApps) driver.getDriver()).queryAppState(capitalPackage).toString();
//		String activity = ((InteractsWithApps) driver.getDriver()).queryAppState(nonCapitalPackage).toString();
//		System.out.println("activity of capital: "+activityCapital);
//		System.out.println("activity of non capital: "+activity);
        /// Is App Installed
        boolean isAppInstalledCapital = ((InteractsWithApps) driver.getDriver()).isAppInstalled(capitalPackage);
        boolean isAppInstalled = ((InteractsWithApps) driver.getDriver()).isAppInstalled(nonCapitalPackage);
        System.out.println("Is capital installed: : " + isAppInstalledCapital);
        System.out.println("Is non capital installed: : " + isAppInstalled);
        try {
            if (isAppInstalledCapital) {
                ((InteractsWithApps) driver.getDriver()).terminateApp(capitalPackage);
                ((InteractsWithApps) driver.getDriver()).activateApp(capitalPackage);
            } else if (isAppInstalled) {
                ((InteractsWithApps) driver.getDriver()).terminateApp(nonCapitalPackage);
                ((InteractsWithApps) driver.getDriver()).activateApp(nonCapitalPackage);
            }
            appState = true;
        } catch (Exception e) {
            e.printStackTrace();
            appState = false;
        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }

    public static void tapByLocation(SHAFT.GUI.WebDriver driver, By locator) throws InterruptedException {
        utils.waitForElementToPresent(driver,locator,4);
        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();

        WebElement element = driver.getDriver().findElement(locator);
        int leftX = element.getLocation().getX();
        int rightX = element.getSize().getWidth();
        int middleX = leftX + (rightX / 2);
        int upperY = element.getLocation().getY();
        int lowerY = element.getSize().getHeight();
        int middleY = upperY + (lowerY / 2);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), middleX, middleY));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        appiumDriver.perform(List.of(tap));

        System.out.println("clicked on x - y: " + middleX + " - " + middleY+" || of the locator: "+locator);
    }


    public static void MoveToByCoordinates(SHAFT.GUI.WebDriver driver, int startX, int startY, int endX, int endY) throws InterruptedException {
        Thread.sleep(4000);
        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();

        // Create a pointer input for touch interactions
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        // Define the touch sequence
        Sequence swipe = new Sequence(finger, 0);

        // Add a "long press" action at the starting point
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // Add a "move" action to the ending point
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, endY));

        // Release the touch
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Perform the sequence
        appiumDriver.perform(Arrays.asList(swipe));


    }

    public static void clickOnReturnKey(SHAFT.GUI.WebDriver driver) throws InterruptedException {
        final By returnBTn = AppiumBy.accessibilityId("Return");
        utils.tapOnElement(driver,returnBTn,2);
    }

    public static void clickOnReturnKeyUpm(SHAFT.GUI.WebDriver driver) throws InterruptedException {
        final By returnBTn = AppiumBy.accessibilityId("Return");
//		driver.touch().tap(returnBTn);
        driver.getDriver().findElement(returnBTn).click();
    }

    public static void getStockPrice(SHAFT.GUI.WebDriver driver) throws InterruptedException {
        final By stockLimitPrice = AppiumBy.xpath("(//android.widget.TextView[contains(@text,'Range')])[1]");
        final By limitPriceInput = AppiumBy.id("com.alrajhicapital:id/trade_pad_price_input");
        String StockPrice = driver.element().getText(stockLimitPrice);
        System.out.println(StockPrice);
        String price[] = StockPrice.split("-");
        System.out.println(price.length);
        System.out.println(price[1].trim());
        StockPrice = Double.toString(Math.round(Double.parseDouble(price[1].trim()) - (Double.parseDouble(price[1].trim()) * 0.1)));
        System.out.println(StockPrice);
        driver.element().click(limitPriceInput);
        Thread.sleep(5000);
        driver.element().type(limitPriceInput, StockPrice);
        driver.element().touch().hideNativeKeyboard();
    }


    public static void tapByLocation(SHAFT.GUI.WebDriver driver, int x, int y) throws InterruptedException {
        Thread.sleep(5000);
        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();
        try {
            int referenceWidth = 430;
            int referenceHeight = 932;

            // Get device's screen dimensions
            Dimension screenSize = appiumDriver.manage().window().getSize();
            System.out.println("dimension: " + screenSize);

            int deviceWidth = screenSize.getWidth();
            int deviceHeight = screenSize.getHeight();

            // Scale coordinates
            int adjustedX = (x * deviceWidth) / referenceWidth;
            int adjustedY = (y * deviceHeight) / referenceHeight;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), adjustedX, adjustedY));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            appiumDriver.perform(List.of(tap));
            System.out.println("tap on location: " + adjustedX + " , " + adjustedY);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static String generateUniqueFiveDigit() {
        Random random = new Random();
        ArrayList<Integer> digits = new ArrayList<>();

        // Add digits 0-9 to the list
        for (int i = 0; i < 10; i++) {
            digits.add(i);
        }

        // Shuffle to get randomness
        Collections.shuffle(digits, random);

        StringBuilder result = new StringBuilder();

        for (int i = 0; result.length() < 5; i++) {
            int digit = digits.get(i);

            // Ensure the digit is not consecutive to the previous one
            if (result.length() == 0 || Math.abs(Character.getNumericValue(result.charAt(result.length() - 1)) - digit) > 1) {
                result.append(digit);
            }
        }

        return result.toString();
    }

    public static void swipeIOS(SHAFT.GUI.WebDriver driver, String Direction) throws InterruptedException {
        final int ANIMATION_TIME = 200; // ms
        final HashMap<String, String> scrollObject = new HashMap<String, String>();

        switch (Direction) {
            case "DOWN": // from up to down (! differs from mobile:scroll)
                scrollObject.put("direction", "down");
                break;
            case "UP": // from down to up  (! differs from mobile:scroll)
                scrollObject.put("direction", "up");
                break;
            case "LEFT": // from right to left  (! differs from mobile:scroll)
                scrollObject.put("direction", "left");
                break;
            case "RIGHT": // from left to right  (! differs from mobile:scroll)
                scrollObject.put("direction", "right");
                break;
            default:
                throw new IllegalArgumentException("mobileSwipeScreenIOS(): dir: '" + Direction + "' NOT supported");
        }
        try {
            driver.element().executeNativeMobileCommand("mobile:swipe", scrollObject);
            Thread.sleep(ANIMATION_TIME); // always allow swipe action to complete
        } catch (Exception e) {
            System.err.println("mobileSwipeScreenIOS(): FAILED\n" + e.getMessage());
        }
    }

    public static String generatingRandomStringBounded(int length) {

        int Length = length;
        boolean useLetters = false;
        boolean useNumbers = true;
        String generatedString = RandomStringUtils.random(Length, useLetters, useNumbers);
        return generatedString;
    }

    public static String captureScreenShotMobAndriod(SHAFT.GUI.WebDriver driver, String screenshotName) {
        try {
            Thread.sleep(1500);
            String imagesDirectory = System.getProperty("user.dir") + "/screenShots" + "/";
            Calendar calander = Calendar.getInstance();
            SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yy_hh_mm_ss");
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String dest = imagesDirectory + screenshotName + "-" + formater.format(calander.getTime()) + ".png";
            File destination = new File(dest);
            FileUtils.copyFile(src, destination);
            return dest;
        } catch (Exception e) {

            return e.toString();
        }

    }

    public static void tapOnElement(SHAFT.GUI.WebDriver driver, By locator, int timeout) throws InterruptedException {
        boolean element = utils.waitForElementToPresentBoolean(driver, locator, timeout);
        if (element) {
            utils.tapByLocation(driver, locator);
        } else {
            System.out.println("ELEMENT NOT PRESENT: " + locator);
        }
    }

    public static void tapAtOffset(SHAFT.GUI.WebDriver driver,By locator, int offsetX, int offsetY) {

        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();

        WebElement element = driver.getDriver().findElement(locator);

        int elementX = element.getLocation().getX();
        int elementY = element.getLocation().getY();

        int tapX = elementX + offsetX;
        int tapY = elementY + offsetY;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapX, tapY));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        appiumDriver.perform(Collections.singletonList(tap));
        System.out.println("tap on X , Y coordinates : " + tapX +", "+tapY);
    }

    public static WebElement waitForElementToPresent(SHAFT.GUI.WebDriver driver, By locator, int timeoutInSeconds) {
        try {
            // WebDriverWait to wait for the element to be present/visible
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            // Element was not found within the timeout, return null to avoid exception
            System.out.println(locator + ": Element not found within timeout");
            return null;
        }
    }

    public static String getElementText(SHAFT.GUI.WebDriver driver, By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            if (element.isDisplayed()) {
                return element.getText();
            }
            else return null;
        } catch (Exception e) {
            System.out.println("Element not found within timeout: " + e.getMessage());
            return null;
        }
    }

    public static String getElementAttribute(SHAFT.GUI.WebDriver driver, By locator, String attribute, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            if (element.isDisplayed()) {
                if (attribute.equalsIgnoreCase("name") || attribute.equalsIgnoreCase("content-desc")) {
                    return element.getAccessibleName(); // For content-desc or name attributes
                } else {
                    return element.getDomAttribute(attribute); // For other attributes like class, text, etc.
                }
            }
            else return null;

        } catch (Exception e) {
            System.out.println("Element not found or attribute not available within timeout: " + e.getMessage());
            return null;
        }
    }

    public static boolean waitForElementToPresentBoolean(SHAFT.GUI.WebDriver driver, By locator, int timeoutInSeconds) {
        try {
            // WebDriverWait to wait for the element to be present/visible
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            if (element != null) {
                return true;
            } else {
                return false;
            }
        } catch (TimeoutException e) {
            // Element was not found within the timeout, return null to avoid exception
            System.out.println(locator + ": Element not found within timeout");
        }
        return false;
    }

    public static boolean waitForElementToDisappear(SHAFT.GUI.WebDriver driver, By locator, int timeoutInSeconds) {
        try {
            // WebDriverWait to wait for the element to be present/visible
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            System.out.println("waiting for element to disappear: "+locator);
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            // Element was not found within the timeout, return null to avoid exception
            System.out.println("Element not found within timeout");
            return false;
        }
    }

    public static void navigateBack(SHAFT.GUI.WebDriver driver) {
        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();

        try {
            System.out.println("inside try navigateBack");
            appiumDriver.executeScript("mobile: navigateBack");

        } catch (Exception e) {
            System.out.println("inside catch navigateBack");
            // Get the screen dimensions
            Dimension size = driver.getDriver().manage().window().getSize();
            int startX = 10;
            int startY = size.height / 2;
            int endX = (int) (size.width * 0.9);

            // Create a pointer input for touch actions
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

            // Define the start and end points
            Point start = new Point(startX, startY);
            Point end = new Point(endX, startY);

            // Create the swipe gesture
            Sequence swipe = new Sequence(finger, 1)
                    .addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), start.x, start.y))
                    .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), end.x, end.y))
                    .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            // Perform the swipe
            appiumDriver.perform(Arrays.asList(swipe));
        }
    }

}
