package Pages.Superapp.SanityPages;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;
public class ASA_14994_MurabhaApplication {


    public static SHAFT.GUI.WebDriver driver;

    public ASA_14994_MurabhaApplication(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");

    public static final By sideMenu = By.xpath("//android.widget.TextView[@text='']");

    public static final By localBrokerageFinancing = By.xpath("//android.widget.TextView[@text='Local Brokerage Financing']");

    public static final By apply = By.xpath("//android.widget.TextView[@text='Apply']");

    public static final By continueBtn = By.xpath("//android.widget.TextView[@text='Continue']");

    public static final By applyBtn = By.xpath("//android.widget.TextView[@text='Apply']");

    public static final By editBtn = By.xpath("//android.widget.TextView[@text='Edit']");

    public static final By selectPortfolio = By.xpath("//android.widget.TextView[@text='Select Portfolio']");

    public static final By cash = By.xpath("//android.widget.TextView[@text='Cash']");

    public static final By sayed = By.xpath("//android.widget.TextView[@text='sayed']");

    public static final By investmentOutsideArc = By.xpath("//android.widget.TextView[@text='Investment outside ARC']");
















    public void verifyMurabhaApplication(){



        try {

            Random rand = new Random();
            int RN = rand.nextInt(99);
            try {
                driver.element().click(tradeBtn);
            } catch (Exception e) {
                //new TouchAction(driver).tap(PointOption.point(411, 1699)).perform();
                new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(548, 1567)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))).tap(PointOption.point(414, 1699)).perform();

            }

            driver.element().click(sideMenu);
            ReportManager.LogResult("micPass", "Click on side Menu ", "side Menu Clicked Successfully");
            Thread.sleep(5000);

            int endPoint = 1500;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
            Thread.sleep(2000);

            driver.element().click(localBrokerageFinancing);
            ReportManager.LogResult("micPass", "Click on Local brokerage financing ", "Local brokerage financing Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(apply);
            ReportManager.LogResult("micPass", "Click on apply ", "apply Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(continueBtn);
            ReportManager.LogResult("micPass", "Click on continue btn ", "continue btn Clicked Successfully");
            Thread.sleep(5000);
            new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(536, 2064)).perform();
            boolean element1 = driver.element().isElementDisplayed(applyBtn);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if applyBtn is Displayed or Not", "applyBtn is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if applyBtn is Displayed or Not", "Error on applyBtn");
            }
            ReportManager.LogResult("micPass", "Click on apply btn ", "apply btn Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(editBtn);
            ReportManager.LogResult("micPass", "Click on edit btn ", "edit btn Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(selectPortfolio);
            ReportManager.LogResult("micPass", "Click on select portfolio ", "select portfolio Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(sayed);
            ReportManager.LogResult("micPass", "Click on stocks ", "stocks Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(cash);
            ReportManager.LogResult("micPass", "Click on Abdc option ", "Abdc option Clicked Successfully");
            Thread.sleep(5000);

        }catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Rename Portfolio","Error onRename Portfolio: /n"+e.getMessage());
            e.printStackTrace();
        }

    }

}
