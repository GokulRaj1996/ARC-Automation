package Pages.Superapp.SanityPages;
import Helper.utils;
import com.shaft.driver.SHAFT;
import Report.ReportManager;

import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.util.Random;


public class ASA_16413_SaudiMarket_OrderPlacement {

    private static SHAFT.GUI.WebDriver driver;

    public ASA_16413_SaudiMarket_OrderPlacement(SHAFT.GUI.WebDriver driver) {this.driver = driver;}

    ReportManager ReportManager;

    public static final By riblStocks = By.xpath("//android.widget.TextView[@text='RIBL']");
    public static final By buyBtn = By.xpath("//android.widget.TextView[@text='Buy']");

    public static final By sellBtn = By.xpath("//android.widget.TextView[@text='Sell']");



    public void verifySaudiMarketOrderPlacement() throws InterruptedException {


            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);


            Thread.sleep(5000);

            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(552, 1250)).perform();

            ReportManager.LogResult("micPass", "Click on Trade local ", "Trade local Clicked Successfully");
           // Thread.sleep(5000);
        utils.waitForElementToPresent(driver,riblStocks,5);
            driver.element().click(riblStocks);
            ReportManager.LogResult("micPass", "Click on ribl stocks ", "ribl stocks Clicked Successfully");
            Thread.sleep(5000);



            driver.element().click(buyBtn);
            ReportManager.LogResult("micPass", "Click on buy button", "buy button Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(sellBtn);
            ReportManager.LogResult("micPass", "Click on sell button", "sell button Clicked Successfully");
            Thread.sleep(5000);




        }

    }
