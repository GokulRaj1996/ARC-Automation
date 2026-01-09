package Pages.Superapp.SanityPages;


import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

public class ASA_16856_SaudiMarket_LoyaltyPoints_Redeem {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16856_SaudiMarket_LoyaltyPoints_Redeem(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By saudiMarket = By.xpath("//android.widget.TextView[@text='Saudi Market']");

    public static final By loyaltyPoints = By.xpath("//android.widget.TextView[@text='Mokafaa Points']");

    public static final By redeem = By.xpath("//android.widget.TextView[@text='Redeem']");

    public static final By saudiMarketPortfolio = By.xpath("//android.widget.TextView[@text='Saudi Market Portfolios']");

    public static final By portfolio5 = By.xpath("//android.widget.TextView[@text='portfolio 5']");

    public static final By transferCash = By.xpath("//android.widget.TextView[@text='Transfer Cash']");
    public void verifySaudiMarketLoyaltyPointsRedeem() {



        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);



            driver.element().click(saudiMarket);
            ReportManager.LogResult("micPass", "Click on saudi market tab ", "saudi market tab Clicked Successfully");
            Thread.sleep(3000);


            int endPoint = 1500;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
         //   Thread.sleep(2000);
            utils.waitForElementToPresent(driver,loyaltyPoints,5);
            boolean element1 = driver.element().isElementDisplayed(loyaltyPoints);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if loyalty/mofaka points is Displayed or Not", "loyalty/mofaka points is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if loyalty/mofaka points is Displayed or Not", "Error on loyalty/mofaka points");
            }


            driver.element().click(redeem);
            ReportManager.LogResult("micPass", "Click on redeem ", "redeem Clicked Successfully");
        //    Thread.sleep(5000);
            utils.waitForElementToPresent(driver,saudiMarketPortfolio,5);
            driver.element().click(saudiMarketPortfolio);
            ReportManager.LogResult("micPass", "Click on saudi market portfolio ", "saudi market portfolio Clicked Successfully");
           // Thread.sleep(5000);
            utils.waitForElementToPresent(driver,portfolio5,5);
            driver.element().click(portfolio5);
            ReportManager.LogResult("micPass", "Click on portfolio 5 ", "portfolio 5 Clicked Successfully");
            Thread.sleep(2000);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(673, 684))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(673, 684))
                    .perform();
            Thread.sleep(2000);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(175, 2226))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(175, 2226))
                    .perform();
            Thread.sleep(2000);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(1162, 2761))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(1162, 2761))
                    .perform();
           // Thread.sleep(2000);
            utils.waitForElementToPresent(driver,transferCash,5);
            driver.element().click(transferCash);
            ReportManager.LogResult("micPass", "Click on transfer cash ", "transfer cash Clicked Successfully");
           // Thread.sleep(3000);

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
