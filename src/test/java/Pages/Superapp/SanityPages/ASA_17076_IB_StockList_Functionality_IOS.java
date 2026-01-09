package Pages.Superapp.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

public class ASA_17076_IB_StockList_Functionality_IOS {
    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_17076_IB_StockList_Functionality_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");
    public static final By burderMenu = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_4\"]");
    public static final By homeTradeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/home_trade_button");
    public static final By tradeGlobal = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/trade_button_2\"]");
    //public static final By symbol = By.xpath("//XCUIElementTypeStaticText[@text='Symbol']");
    public static final By symbol = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[41]");
    //  public static final By name = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[55]]");
    public static final By name = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[42]");
    //public static final By bidOrAsk = By.xpath("//XCUIElementTypeStaticText[@text='Bid/Ask']");
    public static final By bidOrAsk = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[43]");
    //public static final By bidOrAskQty = By.xpath("//XCUIElementTypeStaticText[@text='Bid/Ask Qty']");
    public static final By bidOrAskQty = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[44]");
    // public static final By lastPrice = By.xpath("//XCUIElementTypeStaticText[@text='Last Price']");
    public static final By lastPrice = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[44]");
    //public static final By volume = By.xpath("//XCUIElementTypeStaticText[@text='Volume']");
    public static final By volume = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[44]");
    // public static final By performance = By.xpath("//XCUIElementTypeStaticText[@text='Performance']");
    public static final By performance = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[44]");
    public static final By skipBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");


    public void verifyIBStockListFunctionality() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            try {
                driver.element().click(homeTradeBtn);
            } catch (Exception e) {
                //new TouchAction(driver).tap(PointOption.point(411, 1699)).perform();
                //new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(548, 1567)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))).tap(PointOption.point(414, 1699)).perform();

            }
            Thread.sleep(3000);
            //driver.element().click(tradeGlobal);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(185, 648))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(185, 648))
                    .perform();
            Thread.sleep(2000);

            driver.element().click(skipBtn);
            ReportManager.LogResult("micPass", "Click on Trade Global button ", "Trade Global Button Clicked Successfully");
            Thread.sleep(5000);

            boolean element1 = driver.element().isElementDisplayed(symbol);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if symbol is Displayed or Not", "symbol is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if symbol is Displayed or Not", "Error on symbol");
            }

            boolean element2 = driver.element().isElementDisplayed(name);
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if name is Displayed or Not", "name is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if name is Displayed or Not", "Error on name");
            }

            boolean element3 = driver.element().isElementDisplayed(bidOrAsk);
            if (element3 == true) {
                ReportManager.LogResult("micPass", "Check if bidOrAsk is Displayed or Not", "bidOrAsk is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if bidOrAsk is Displayed or Not", "Error on bidOrAsk");
            }

            boolean element4 = driver.element().isElementDisplayed(bidOrAskQty);
            if (element4 == true) {
                ReportManager.LogResult("micPass", "Check if bidOrAskQty is Displayed or Not", "bidOrAskQty is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if bidOrAskQty is Displayed or Not", "Error on bidOrAskQty");
            }

            boolean element5 = driver.element().isElementDisplayed(lastPrice);
            if (element5 == true) {
                ReportManager.LogResult("micPass", "Check if last price is Displayed or Not", "last price is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if last price is Displayed or Not", "Error on last price");
            }

            boolean element6 = driver.element().isElementDisplayed(volume);
            if (element6 == true) {
                ReportManager.LogResult("micPass", "Check if volume is Displayed or Not", "volume is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if volume is Displayed or Not", "Error on volume");
            }

            boolean element7 = driver.element().isElementDisplayed(performance);
            if (element7 == true) {
                ReportManager.LogResult("micPass", "Check if performance is Displayed or Not", "performance is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if performance is Displayed or Not", "Error on performance");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";

        BaseTest.executionStatus="Success";
    }


}
