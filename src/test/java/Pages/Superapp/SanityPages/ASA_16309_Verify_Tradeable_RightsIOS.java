package Pages.Superapp.SanityPages;

import Helper.utils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;

public class ASA_16309_Verify_Tradeable_RightsIOS {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16309_Verify_Tradeable_RightsIOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discoverBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    public static final By tradeableRights = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_tradable_rights");

    public By selectPortfolio(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/tradable_rights_main_screen_portfolio_name_" + String.valueOf(index));
    }

    ;
    public static final By subscribBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/tradable_rights_subscription_screen_subscribe_button");

    public By selectStock(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/swiper_swipeable_item_" + String.valueOf(index));
    }


    public static final By qty = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/tradable_rights_quantity_input\"]");
    public static final By confitmBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    public static final By viewTradeableRightsBTN = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_tradabale_rights\"]");
    public static final By backLink = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/app_bar_back_button\"]");
    public static final By HomeBtn = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");
    public static final By gotitBTN = By.id("com.alrajhicapital:id/Got_it");
    public static final By maxBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/tradable_rights_max_button");

    public void VerifyTradeableRights() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discoverBtn);
            Report.ReportManager.clickGotit();
            Report.ReportManager.LogResult("micPass", "Click on Discover", "Discover Clicked Sucessfully");
            driver.element().click(tradeableRights);
            Report.ReportManager.LogResult("micPass", "Click on Tradeable Rights", "Tradeable Rights Clicked Sucessfully");
            driver.element().click(selectPortfolio(0));
            Report.ReportManager.LogResult("micPass", "Select Tradeable Portfolio", "Tradeable Portfolio Selected Sucessfully");
            Thread.sleep(2000);
            driver.element().click(selectStock(0));
            driver.element().click(qty);
            driver.element().typeAppend(qty, "1");
            //driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            driver.element().click(maxBtn);
            Report.ReportManager.LogResult("micPass", "Enter the Subscription Quantity", "Subscription Quantity  Entered as 1");
            driver.element().click(subscribBTN);
            Report.ReportManager.LogResult("micPass", "Click on Subscribe Button", "Subscribe Button Clicked Sucessfully");
            driver.element().assertThat(confitmBTN).exists().perform();
            driver.element().click(confitmBTN);
            Report.ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
            utils.waitForElementToPresent(driver,viewTradeableRightsBTN,5);
            driver.element().verifyThat(viewTradeableRightsBTN).exists().perform();
            boolean elementStatus = driver.element().isElementDisplayed(viewTradeableRightsBTN);
            if (elementStatus) {
                Report.ReportManager.LogResult("micPass", "Check if Success Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "Check if Success Message is Displayed or Not", "Error on Rename the Portfolio");
            }
            driver.element().click(viewTradeableRightsBTN);
            Report.ReportManager.LogResult("micPass", "Click on View Tradable Rights Button", "View Tradeable Rights Button Clicked Successfully");
            driver.element().click(backLink);
            Thread.sleep(2000);
            driver.element().click(HomeBtn);
            Report.ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify Verify Tradeable Rights", "Error on Verify Verify Tradeable Rights: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
