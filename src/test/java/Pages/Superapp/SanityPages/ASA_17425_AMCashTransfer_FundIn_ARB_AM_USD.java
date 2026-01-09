package Pages.Superapp.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;

import java.util.Random;

public class ASA_17425_AMCashTransfer_FundIn_ARB_AM_USD {

    private static SHAFT.GUI.WebDriver driver;

    public ASA_17425_AMCashTransfer_FundIn_ARB_AM_USD(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ReportManager ReportManager;

    public static final By saudiSectors = By.xpath("//android.widget.TextView[@text='Saudi Sectors']");

    public static final By energyStock = By.xpath("//android.widget.TextView[@text='Energy']");

    public static final By materialsStocks = By.xpath("//android.widget.TextView[@text='Materials']");

    public static final By viewMoreBtn = By.xpath("//android.widget.TextView[@text='View More']");

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element

    public static final By got_it = By.id("com.alrajhicapital:id/Got_it");
    public static final By scrollView = By.id("com.alrajhicapital:id/if_invest_scroll_view");

    public static final By reinvesttoggleButton = By.id("(//android.view.ViewGroup[@content-desc=\"view_item\"])[1]/android.widget.ScrollView/android.view.ViewGroup");

    public void verifyExploreSectorFunctionality() {
        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);

            driver.element().click(discover_icon);
            ReportManager.LogResult("micpass", "discover_icon", "discover_icon is clicked");
            Report.ReportManager.clickGotit();
            ReportManager.LogResult("micpass", "gotit", "got it  is clicked");

            Thread.sleep(2000);

            driver.touch().swipeElementIntoView(scrollView, reinvesttoggleButton, TouchActions.SwipeDirection.DOWN);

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

        BaseTest.executionStatus = "Success";


    }
}
