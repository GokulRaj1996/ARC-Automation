package Pages.Superapp.SanityPages;

import Helper.utils;
import com.shaft.driver.SHAFT;
import Report.ReportManager;

import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.util.Random;


public class ASA_16380_IB_CashTransfer_Discover {


    public ASA_16380_IB_CashTransfer_Discover(SHAFT.GUI.WebDriver driver) {this.driver = driver;}
    public static SHAFT.GUI.WebDriver driver;

    ReportManager ReportManager;


    public static final By discoverTab = By.xpath("//android.widget.TextView[@text='Discover']");

    public static final By gotIt = By.xpath("//android.widget.TextView[@text='Got it!']");

    public static final By cashTransfer = By.xpath("//android.widget.TextView[@text='Cash Transfer']");

    public static final By internalTransfer = By.xpath("//android.widget.TextView[@text='Internal Transfer']");

    public static final By transfer  = By.xpath("//android.widget.TextView[@text='Transfer']");

    public static final By cashOut = By.xpath("//android.widget.TextView[@text='Cash Out']");

    public static final By addCash = By.xpath("//android.widget.TextView[@text='Add Cash']");

    public void verifyIBCashTransferDiscover() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);


            driver.element().click(discoverTab);
            ReportManager.LogResult("micPass", "Click on Discover tab ", "Discover tab Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,gotIt,5);
            driver.element().click(gotIt);
            ReportManager.LogResult("micPass", "Click on got it button ", "got it button Clicked Successfully");
            Thread.sleep(5000);
            int endPoint = 1500;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
            Report.ReportManager.clickGotit();
            driver.element().click(gotIt);
            ReportManager.LogResult("micPass", "Click on got it button ", "got it button Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(cashTransfer);
            ReportManager.LogResult("micPass", "Click on cash transfer", "cash transfer Clicked Successfully");
            Thread.sleep(5000);
            boolean element1 = driver.element().isElementDisplayed(cashTransfer);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if cash transfer is Displayed or Not", "cash transfer is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if cash transfer is Displayed or Not", "Error on cash transfer");
            }



            driver.element().click(internalTransfer);
            ReportManager.LogResult("micPass", "Click on internal transfer button ", "internal transfer button Clicked Successfully");
            Thread.sleep(5000);




            driver.element().click(transfer);
            ReportManager.LogResult("micPass", "Click on transfer ", " transfer Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(cashOut);
            ReportManager.LogResult("micPass", "Click on cash out ", " cash out Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(transfer);
            ReportManager.LogResult("micPass", "Click on transfer ", " transfer Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(addCash);
            ReportManager.LogResult("micPass", "Click on add cash ", " add cash Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(transfer);
            ReportManager.LogResult("micPass", "Click on transfer ", " transfer Clicked Successfully");
            Thread.sleep(5000);







        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }



    }
}
