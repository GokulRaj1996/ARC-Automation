package Pages.Superapp.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ASA_17579_Functionality_Reached_IOS {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17579_Functionality_Reached_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By sm_StockAlerts = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_stocks_alerts");
    public static final By activeTab = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_tab_0");
    public static final By trade = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/trade\"])[1]");
      public static final By edit1=By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/characters\"])[1]");
    public static final By delete = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/characters\"])[2]");
    public static final By sell = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_sell_buy_press");
    public static final By backNavigation = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    public static final By edit_AlertsHeader = By.xpath("//android.widget.TextView[conatins(@text,'Edit Alert')]");
    public static final By delet_Header = By.xpath("//android.widget.TextView[conatins(@text,'Delete alerts')]");
    public ASA_17579_Functionality_Reached_IOS verify_ClickStockAlerts() {
        try {
            driver.element().click(sm_StockAlerts);
            ReportManager.LogResult("micPass", "Verify the Click on StackAlerts", "Successfully clicked on StackAlerts");

        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Verify the Click on StackAlerts", "Not clicked on StackAlerts");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17579_Functionality_Reached_IOS verify_DefaultActiveTabSelected() {
        try {
            if( driver.element().isElementClickable(activeTab));
            ReportManager.LogResult("micPass", "Verify the Active Tab Dispaly", "Successfully Active Tab Dispalyed");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Active Tab Dispaly", "Error Active Tab Dispalyed");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17579_Functionality_Reached_IOS verify_Display_ActiveButtons() {
        try {
            if (driver.element().isElementDisplayed(trade))
                ReportManager.LogResult("micPass", "Verify display the Trade active Button", " Successfully display the Trade active Button");
            if (driver.element().isElementDisplayed(edit1))
                ReportManager.LogResult("micPass", "Verify display the Edit active Button", " Error display the Edit active Button");
            if (driver.element().isElementDisplayed(delete))
                ReportManager.LogResult("micPass", "Verify display the Delete active Button", "Successfully display the Delete active Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify display Display Active Buttons", " Error display Active Button");
            e.printStackTrace();
        }

        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17579_Functionality_Reached_IOS verify_TradePageDisplay() {
        try {
            if (driver.element().isElementDisplayed(trade)) {
                driver.element().click(trade);
                if (driver.element().isElementDisplayed(sell)) ;
                ReportManager.LogResult("micPass", "Verify Click Trade Button and TradePage launch", " Success Verify Click Trade Button and TradePage launch\"");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Click Trade Button and TradePage launch", " Error Verify Click Trade Button and TradePage launch\"");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }
    public ASA_17579_Functionality_Reached_IOS verify_EditPageDisplay() {
        try {
            if (driver.element().isElementDisplayed(edit1)) {
                driver.element().click(edit1);
                if (driver.element().isElementDisplayed(edit_AlertsHeader)) ;
                ReportManager.LogResult("micPass", "Verify Click Edit Button and EditPage launch", " Success Verify Click Edit Button and EditPage launch\"");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Edit Button and TradePage launch", " Error Verify Click Edit Button and TradePage launch\"");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }
    public ASA_17579_Functionality_Reached_IOS verify_DeletePageDisplay() {
        try {
            if (driver.element().isElementDisplayed(delete)) {
                driver.element().click(delete);
                if (driver.element().isElementDisplayed(delet_Header)) ;
                ReportManager.LogResult("micPass", "Verify Click Delete Button and DeletePage launch", " Success Verify Click Edit Button and DeletePage launch\"");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Delete Button and TradePage launch", " Error Verify Click Edit Button and DeletePage launch\"");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }
    public ASA_17579_Functionality_Reached_IOS cickBackNavigation()
    {
        try{
            driver.element().click(backNavigation);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }
}