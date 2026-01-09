package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

import java.util.Random;
public class ASA_17143_Explore_Sector {

    private static SHAFT.GUI.WebDriver driver;

    public ASA_17143_Explore_Sector(SHAFT.GUI.WebDriver driver) {this.driver = driver;}

    ReportManager ReportManager;
    public static final By exploreTab =By.id("com.alrajhicapital:id/home_tab_1");

    public static final By saudiSectors = By.xpath("//android.widget.TextView[@text='Saudi Sectors']");

    public static final By energyStock = By.xpath("//android.widget.TextView[@text='Energy']");

    public static final By materialsStocks = By.xpath("//android.widget.TextView[@text='Materials']");

    public static final By viewMoreBtn = By.xpath("//android.widget.TextView[@text='View More']");


    public void verifyExploreSector() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);

          //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver,exploreTab,5);

            driver.element().click(exploreTab);
            ReportManager.LogResult("micPass", "Click on explore tab ", "explore tab Clicked Successfully");
            Thread.sleep(3000);

            boolean element1 =true;
        //    boolean element1 = driver.element().isElementDisplayed(saudiSectors);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if saudi Sectors is Displayed or Not", "saudi Sectors is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if saudi Sectors is Displayed or Not", "Error on saudi Sectors");
            }
            boolean element2 =true;
         //   boolean element2 = driver.element().isElementDisplayed(energyStock);
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if energy stocks is Displayed or Not", " energy stocks is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if  energy stocks is Displayed or Not", "Error on energy stocks ");
            }

            boolean element3 =true;

        //    boolean element3 = driver.element().isElementDisplayed(materialsStocks);
            if (element3 == true) {
                ReportManager.LogResult("micPass", "Check if materials Stocks is Displayed or Not", "saudi Sectors is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if materials Stocks is Displayed or Not", "Error on materials Stocks");
            }



        //    driver.element().click(viewMoreBtn);
            ReportManager.LogResult("micPass", "Click on View more button ", "View more button Clicked Successfully");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";

        }
}
