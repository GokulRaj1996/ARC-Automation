package Pages.Superapp.SanityPages;

import Helper.utils;
import com.shaft.driver.SHAFT;
import Report.ReportManager;

import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

public class ASA_16383_IB_BuySell_LimitOrder {

    public ASA_16383_IB_BuySell_LimitOrder(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static SHAFT.GUI.WebDriver driver;

    ReportManager ReportManager;

    public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");

    public static final By tradeGlobal = By.id("(//android.view.ViewGroup[@content-desc='view_item'])[26]");

    public static final By skipBtn = By.xpath("//android.widget.TextView[@text='Skip']");

    public static final By appleStocks = By.xpath("//android.widget.TextView[@text='AAPL']");

    public static final By buyBtn = By.xpath("//android.widget.TextView[@text='Buy']");

    public static final By quantityBtn = By.xpath("//android.widget.TextView[@text='Quantity']");

    public static final By limit = By.xpath("//android.widget.TextView[@text='Limit']");

    public static final By amount = By.xpath("//android.widget.TextView[@text='Amount']");

    public static final By marketPrice = By.xpath("//android.widget.TextView[@text='Market price']");

    public static final By placeOrder = By.xpath("//android.widget.TextView[@text='Buy Order']");

    public static final By orderValidity = By.xpath("//android.widget.TextView[@text='Today']");


    public void verifyIBBuySellLimitOrder() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            try {
                driver.element().click(tradeBtn);
            } catch (Exception e) {
                //new TouchAction(driver).tap(PointOption.point(411, 1699)).perform();
                new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(548, 1567)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))).tap(PointOption.point(414, 1699)).perform();
            }
            Thread.sleep(3000);

            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(540, 2079)).perform();

            ReportManager.LogResult("micPass", "Click on Trade Global ", "Trade Global Clicked Successfully");
            Thread.sleep(3000);
            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(102, 832)).perform();
            Thread.sleep(3000);
            Report.ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Click on skip Button ", "skip button Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, appleStocks, 5);
            driver.element().click(appleStocks);
            ReportManager.LogResult("micPass", "Click on apple stocks ", "apple stocks Clicked Successfully");
            //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver, buyBtn, 5);
            driver.element().click(buyBtn);
            ReportManager.LogResult("micPass", "Click on Buy button ", "Buy button Clicked Successfully");
            // Thread.sleep(5000);

            utils.waitForElementToPresent(driver, orderValidity, 5);
            driver.element().click(orderValidity);
            ReportManager.LogResult("micPass", "Click on Order validity Button ", " Order validity button Clicked Successfully");
            //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver, placeOrder, 5);
            driver.element().click(placeOrder);
            ReportManager.LogResult("micPass", "Click on Place Order Button ", "Place Order button Clicked Successfully");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
