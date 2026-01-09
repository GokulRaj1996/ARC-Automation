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
public class ASA_10381_IB_Place_MarketOrder {

    public static SHAFT.GUI.WebDriver driver;

    public ASA_10381_IB_Place_MarketOrder(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");
    public static final By aapl = By.xpath("//android.widget.TextView[@text=\"AAPL\"]");
    public static final By sell = By.xpath("//android.widget.TextView[@text=\"Sell\"]");
    public static final By buy = By.xpath("//android.widget.TextView[@text=\"Buy\"]");
    public static final By decreasing = By.xpath("//android.widget.TextView[@text=\"-\"]");
    public static final By increasing = By.xpath("//android.widget.TextView[@text=\"+\"]");
    public static final By orderPad =   By.xpath("//android.widget.TextView[@text=\"\uE966\"]");
    public static final By portfolio = By.xpath("//android.widget.TextView[@text=\"Portfolio\"]");
    public static final By placeOrder  = By.xpath("//android.widget.TextView[@text=\"Place Order\"]");
    public static final By tradeGlobal = By.xpath("");

public void verifyIBPlaceMarketOrder() {


        try {

            Random rand = new Random();
            int RN = rand.nextInt(99);
            try {
                driver.element().click(tradeBtn);
            } catch (Exception e) {
                //new TouchAction(driver).tap(PointOption.point(411, 1699)).perform();
                new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(548, 1567)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))).tap(PointOption.point(414, 1699)).perform();

            }

            driver.element().click(tradeGlobal);
            ReportManager.LogResult("micPass", "Click on Trade Global ", "Trade Global Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,aapl,4);
            driver.element().click(aapl);
            ReportManager.LogResult("micPass", "Click on apple stocks ", "Apple stocks Clicked Successfully");
           // Thread.sleep(5000);
            utils.waitForElementToPresent(driver,buy,4);
            driver.element().click(buy);
            ReportManager.LogResult("micPass", "Click on buy button ", "buy button Clicked Successfully");
            Thread.sleep(3000);

            /*boolean element1 = driver.element().isElementDisplayed(symbol);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if symbol is Displayed or Not", "symbol is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if symbol is Displayed or Not", "Error on symbol");
            }*/

            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(540, 1563)).perform();


        }catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Rename Portfolio","Error onRename Portfolio: /n"+e.getMessage());
            e.printStackTrace();
        }

        }
    }