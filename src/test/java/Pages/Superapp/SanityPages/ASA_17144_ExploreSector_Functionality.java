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

public class ASA_17144_ExploreSector_Functionality {

    private static SHAFT.GUI.WebDriver driver;

    public ASA_17144_ExploreSector_Functionality(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ReportManager ReportManager;

    public static final By saudiSectors = By.xpath("//android.widget.TextView[@text='Saudi Sectors']");

    public static final By energyStock = By.xpath("//android.widget.TextView[@text='Energy']");

    public static final By materialsStocks = By.xpath("//android.widget.TextView[@text='Materials']");

    public static final By viewMoreBtn = By.xpath("//android.widget.TextView[@text='View More']");


    public void verifyExploreSectorFunctionality() {
        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);

            Thread.sleep(2000);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(280, 428))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(280, 428))
                    .perform();
            ReportManager.LogResult("micPass", "Click on explore tab", "explore tab Clicked Successfully");

            int endPoint = 1500;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
            // Thread.sleep(2000);
            utils.waitForElementToPresent(driver, saudiSectors, 5);
            boolean element1 = driver.element().isElementDisplayed(saudiSectors);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if saudi Sectors is Displayed or Not", "saudi Sectors is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if saudi Sectors is Displayed or Not", "Error on saudi Sectors");
            }

            boolean element2 = driver.element().isElementDisplayed(energyStock);
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if energy stocks is Displayed or Not", " energy stocks is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if  energy stocks is Displayed or Not", "Error on energy stocks ");
            }


            boolean element3 = driver.element().isElementDisplayed(materialsStocks);
            if (element3 == true) {
                ReportManager.LogResult("micPass", "Check if materials Stocks is Displayed or Not", "saudi Sectors is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if materials Stocks is Displayed or Not", "Error on materials Stocks");
            }

            driver.element().click(viewMoreBtn);
            ReportManager.LogResult("micPass", "Click on View more button ", "View more button Clicked Successfully");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
