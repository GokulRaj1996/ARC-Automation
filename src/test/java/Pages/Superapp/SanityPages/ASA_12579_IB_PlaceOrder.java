package Pages.Superapp.SanityPages;

import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;

import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

public class ASA_12579_IB_PlaceOrder {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/t\"])[2]");

    public static final By buyBtn = By.xpath("//android.widget.TextView[@text='Buy']");

    public ASA_12579_IB_PlaceOrder(SHAFT.GUI.WebDriver driver)
        {
            this.driver = driver;
        }



    public void verifyIBPlaceOrder() {

        try {
        	ReportManager=new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            try {
                driver.element().click(tradeBtn);
            } catch (Exception e) {
                //new TouchAction(driver).tap(PointOption.point(411, 1699)).perform();
                new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(548, 1567)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))).tap(PointOption.point(414, 1699)).perform();
            }            Thread.sleep(5000);

            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(540, 2079)).perform();

            ReportManager.LogResult("micPass", "Click on Trade Global ", "Trade Global Clicked Successfully");
            Thread.sleep(3000);
            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(102, 832)).perform();
            ReportManager.LogResult("micPass", "Click on Apple Stocks ", "Apple Stocks Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(buyBtn);
            ReportManager.LogResult("micPass", "Click on Buy button ", "Buy Button Clicked Successfully");
            Thread.sleep(5000);
            BaseTest.executionStatus="Success";
        }catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Rename Portfolio","Error onRename Portfolio: /n"+e.getMessage());
            e.printStackTrace();
        }
        }
    }