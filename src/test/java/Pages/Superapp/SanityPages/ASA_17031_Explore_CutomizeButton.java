package Pages.Superapp.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;

public class ASA_17031_Explore_CutomizeButton {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17031_Explore_CutomizeButton(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By exploreTab = By.id("com.alrajhicapital:id/home_tab_1");
    public static final By popularStocks = By.id("com.alrajhicapital:id/customize_item_label_popular_stocks");
    public static final By saudiTopStocks = By.id("com.alrajhicapital:id/customize_item_label_saudi_top_stocks");
    public static final By saudiSector = By.id("com.alrajhicapital:id/customize_item_label_saudi_sectors");
    public static final By donation = By.id("com.alrajhicapital:id/customize_item_label_ehsan_donation");
    public static final By reports = By.id("com.alrajhicapital:id/customize_item_label_reports");
    public static final By minus_plus_popular_stocks = By.id("com.alrajhicapital:id/customize_item_minus_plus_popular_stocks");
    public static final By minus_plus_saudi_top_stocks = By.id("com.alrajhicapital:id/customize_item_minus_plus_saudi_top_stocks");
    public static final By minus_plus_saudi_sectors = By.id("com.alrajhicapital:id/customize_item_minus_plus_saudi_sectors");
    public static final By minus_plus_ehsan_donation = By.id("com.alrajhicapital:id/customize_item_minus_plus_ehsan_donation");
    public static final By minus_plus_reports = By.id("com.alrajhicapital:id/customize_item_minus_plus_reports");
    public static final By customizeButton = By.id("com.alrajhicapital:id/customize_button");
    public static final By customizeDashBoard = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Customizing Dashboard\"]");
    public static final By reset = By.id("com.alrajhicapital:id/reset_button");
    public ASA_17031_Explore_CutomizeButton click_MyTrading_CustomizeButton() {
        try {
            driver.element().touch().swipeElementIntoView(customizeButton, TouchActions.SwipeDirection.UP);
            driver.element().click(customizeButton);
            driver.element().isElementDisplayed(customizeDashBoard);
            ReportManager.LogResult("micPass", "Click on Customize Button", "Successfully Clicked on Customize Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Customize Button", "Error Clicked on Customize Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17031_Explore_CutomizeButton verify_Catagories_Displayed() {
        try {
            if (driver.element().isElementDisplayed(popularStocks))
                ReportManager.LogResult("micPass", "Verify the popularStocks Categories Display", "Successfully Verify the popularStocks Categories Displayed");
            if (driver.element().isElementDisplayed(saudiTopStocks))
                ReportManager.LogResult("micPass", "Verify the saudiTopStocks Categories Display", "Successfully Verify the saudiTopStocks Categories Displayed");
            if (driver.element().isElementDisplayed(saudiSector))
                ReportManager.LogResult("micPass", "Verify the saudiSector Categories Display", "Successfully Verify the saudiSector Categories Displayed");
            if (driver.element().isElementDisplayed(donation))
                ReportManager.LogResult("micPass", "Verify the donation Categories Display", "Successfully Verify the watchlists Categories Displayed");
            if (driver.element().isElementDisplayed(reports))
                ReportManager.LogResult("micPass", "Verify the reports Categories Display", "Successfully Verify the reports Categories Displayed");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17031_Explore_CutomizeButton verify_Minus_Plus_Categories() {
        if (driver.element().isElementDisplayed(minus_plus_popular_stocks)) {
            ReportManager.LogResult("micPass", "Verify the minus_plus_popular_stocks Categories", "Successfully Verified the minus_plus_popular_stocks Categories");
        }
        ReportManager.LogResult("micFail", "Verify the Plus and Minus Categories", "Error Verified the Plus and Minus Categories");
        BaseTest.executionStatus = "success";
        return this;
    }


    public ASA_17031_Explore_CutomizeButton verify_ResetButton() {
        try {
            driver.element().click(customizeButton);
            if (driver.element().isElementDisplayed(customizeDashBoard)) ;
            driver.element().click(minus_plus_popular_stocks);
            driver.element().click(reset);
            driver.element().click(customizeButton);
            verify_Catagories_Displayed();
            ReportManager.LogResult("micPass", "Verify Reset Categories Tab", "Successfully Verified Reset Categories Tab");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Reset Categories Tab", "Error Verified Reset Categories Tab");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }



}
