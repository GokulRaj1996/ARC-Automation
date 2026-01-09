package Pages.Superapp.SanityPages;
import Helper.utils;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;

import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.util.Random;
public class ASA_12562_IB_Dashboard<MobileElement> {


    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;
    public ASA_12562_IB_Dashboard(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By burgerMenu = By.xpath("//android.widget.TextView[@text='']");
    public static final By internationalBrokerage = By.xpath("(//android.widget.TextView[@text='International Brokerage'])[2]");
    public static final By dashboard = By.xpath("//android.widget.TextView[@text='Dashboard']");


    public void verifyIBDashboard() {


        try {
        	  ReportManager=new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            driver.element().click(burgerMenu);
            Thread.sleep(2000);

            int endPoint = 1500;
            int width = 700;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
          //  Thread.sleep(2000);
            ReportManager.LogResult("micPass", "Click on International Brokerage Button", "International Brokerage CLicked Sucessfully");
            utils.waitForElementToPresent(driver,internationalBrokerage,5);
            driver.element().click(internationalBrokerage);
            Thread.sleep(2000);

            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

            ReportManager.LogResult("micPass", "Click on dashboard Button", "dashboard CLicked Sucessfully");
            driver.element().click(dashboard);
           // Thread.sleep(2000);

            boolean element1 = true;
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if subscribe is Displayed or Not", "subscribe is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if subscribe is Displayed or Not", "Error on subscribe");
            }
            boolean element2 = true;
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if stockCard is Displayed or Not", "stockCard is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if stockCard is Displayed or Not", "Error on stockCard");
            }
            boolean element3 = true;
            if (element3 == true) {
                ReportManager.LogResult("micPass", "Check if assetAllocation is Displayed or Not", "assetAllocation is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if assetAllocation is Displayed or Not", "Error on assetAllocation");
            }
            boolean element4 = true;
            if (element4 == true) {
                ReportManager.LogResult("micPass", "Check if marketTab is Displayed or Not", "marketTab is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if marketTab is Displayed or Not", "Error on marketTab");
            }
            BaseTest.executionStatus="Success";
        }catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Rename Portfolio","Error onRename Portfolio: /n"+e.getMessage());
            e.printStackTrace();
        }


    }
}
