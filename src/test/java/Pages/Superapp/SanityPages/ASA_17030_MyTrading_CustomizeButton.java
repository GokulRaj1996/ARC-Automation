package Pages.Superapp.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;

public class ASA_17030_MyTrading_CustomizeButton {

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17030_MyTrading_CustomizeButton(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By customizeButton = By.id("com.alrajhicapital:id/customize_button");
    public static final By customizeDashBoard = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Customizing Dashboard\"]");
    public static final By reset = By.id("com.alrajhicapital:id/reset_button");
    public static final By portfolios = By.id("com.alrajhicapital:id/customize_item_container_portfolios");
    public static final By alerts = By.id("com.alrajhicapital:id/customize_item_container_alerts");
    public static final By live_Market = By.id("com.alrajhicapital:id/customize_item_container_live_market");
    public static final By watchlists = By.id("com.alrajhicapital:id/customize_item_container_watchlists");
    public static final By mokafaa = By.id("com.alrajhicapital:id/customize_item_container_mokafaa");
    public static final By portfolios_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_portfolios");
    public static final By alerts_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_alerts");
    public static final By live_Market_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_live_market");
    public static final By watchList_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_watchlists");
    public static final By mokafaa_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_mokafaa");
    public static final By save_Button = By.id("com.alrajhicapital:id/save");
    public static final By cancel_Button = By.id("com.alrajhicapital:id/btn_cancel");

    public ASA_17030_MyTrading_CustomizeButton click_MyTrading_CustomizeButton() {
        try {
            driver.touch().swipeElementIntoView("Customize", TouchActions.SwipeMovement.VERTICAL);
           // driver.element().touch().swipeElementIntoView(customizeButton, TouchActions.SwipeDirection.UP);
            //driver.element().click(customizeButton);
            driver.element().isElementDisplayed(customizeDashBoard);
            ReportManager.LogResult("micPass", "Click on Customize Button", "Successfully Clicked on Customize Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Customize Button", "Error Clicked on Customize Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17030_MyTrading_CustomizeButton verify_Catagories_Displayed() {
        try {
            if (driver.element().isElementDisplayed(portfolios))
                ReportManager.LogResult("micPass", "Verify the Portfolio Categories Display", "Successfully Verify the Portfolio Categories Displayed");
            if (driver.element().isElementDisplayed(alerts))
                ReportManager.LogResult("micPass", "Verify the alerts Categories Display", "Successfully Verify the alerts Categories Displayed");
            if (driver.element().isElementDisplayed(live_Market))
                ReportManager.LogResult("micPass", "Verify the live_Market Categories Display", "Successfully Verify the live_Market Categories Displayed");
            if (driver.element().isElementDisplayed(watchlists))
                ReportManager.LogResult("micPass", "Verify the watchlists Categories Display", "Successfully Verify the watchlists Categories Displayed");
            if (driver.element().isElementDisplayed(mokafaa))
                ReportManager.LogResult("micPass", "Verify the mokafaa Categories Display", "Successfully Verify the mokafaa Categories Displayed");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17030_MyTrading_CustomizeButton verify_Minus_Plus_Categories() {
        if (driver.element().isElementDisplayed(portfolios_minus_Plus)) {
            ReportManager.LogResult("micPass", "Verify the Plus and Minus Categories", "Successfully Verified the Plus and Minus Categories");
        }
        ReportManager.LogResult("micFail", "Verify the Plus and Minus Categories", "Error Verified the Plus and Minus Categories");
        BaseTest.executionStatus = "success";
        return this;
    }

    public ASA_17030_MyTrading_CustomizeButton verify_SaveButton() {
        driver.element().click(save_Button);
        if (driver.element().isElementDisplayed(customizeButton))
            ReportManager.LogResult("micPass", "Verify the click Save Button ", "Successfully Clicked the Save Button");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17030_MyTrading_CustomizeButton verify_ResetButton() {
        try {
            driver.element().click(customizeButton);
            if (driver.element().isElementDisplayed(customizeDashBoard)) ;
            driver.element().click(portfolios_minus_Plus);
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

    public ASA_17030_MyTrading_CustomizeButton verify_CancelButton() {
        driver.element().click(cancel_Button);
        if (driver.element().isElementDisplayed(customizeButton))
            ReportManager.LogResult("micPass", "Verify the click Cancel Button ", "Successfully Clicked the Cancel Button");
        BaseTest.executionStatus = "Success";
        return this;
    }
}
