package Pages.Superapp.SanityPages;

import Helper.utils;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

import java.time.Duration;

public class ASA_16841_Verify_Internal_TransferIOS {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16841_Verify_Internal_TransferIOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discoverMenu = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_4\"]");
    public static final By saudiMarketLink = By.xpath("(//android.widget.TextView[@text='Saudi Market'])[2]");
    public static final By holdingTransfer = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_holdings_transfer");
    public static final By portfolioDropdown = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_transfer_select_from_portfolio_dropdown");
    public static final By selectPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/options_sheet_item_1");
    public static final By selectStock = AppiumBy.id("com.alrajhicapital:id/stock_transfer_select_holding_card_2");
    public static final By nextBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_transfer_next_button_step_one");
    public static final By noofStock = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\" and @label=\"Quantity\"]");
    public static final By nextStep2BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_transfer_next_button_step_two");
    public static final By selectTransferPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_transfer_select_to_portfolio_0");
    public static final By transferBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_transfer_transfer_button_step_three");
    public static final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    public static final By successMessage = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    public static final By HomeBtn = By.name("com.alrajhicapital:id/homepage_tab_0");
    public static final By OKBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By gotitBTN = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/Got_it\"]");
    public static final By HomeLink = By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Home\"]");
    public static final By backLink = By.xpath("//android.widget.TextView[@text='']");
    public static final By blankPage = By.xpath("(//XCUIElementTypeScrollView)[1]");

    public void VerifyInternalStockTransfer() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discoverMenu);
            ReportManager.clickGotit();
            Report.ReportManager.LogResult("micPass", "Click on Discover Menu", "Discover Menu Clicked Sucessfully");
           new DiscoverPage(driver).clickOnSaudiMarketTab();
            driver.element().click(holdingTransfer);
            Report.ReportManager.LogResult("micPass", "Click on Holdings Transfer", "Holdings Transfer Clicked Sucessfully");
            utils.tapByLocation(driver, portfolioDropdown);
            Report.ReportManager.LogResult("micPass", "Click Portfolio Drop Down", "Portfolio Drop Down Clicked Sucessfully");
            driver.element().click(selectPortfolio);
            Report.ReportManager.LogResult("micPass", "Select Portfolio", "Portfolio Selected Sucessfully");
            driver.element().click(selectStock);
            Report.ReportManager.LogResult("micPass", "Select Stock", "Stock Selected Sucessfully");
            driver.element().click(nextBTN);
            Report.ReportManager.LogResult("micPass", "Click on Next Button", "Next Button Clicked Sucessfully");
            driver.element().typeAppend(noofStock, "1");
            driver.element().click(blankPage);
            //driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            Report.ReportManager.LogResult("micPass", "Enter the No of Stocks to Transfer", "5 Stocks Entered as No of Stocks to Transfer");
            driver.element().click(nextStep2BTN);
            Report.ReportManager.LogResult("micPass", "Click on Next Button", "Next Button Clicked Sucessfully");
            driver.element().click(selectTransferPortfolio);
            Report.ReportManager.LogResult("micPass", "Select Transfer Portfolio", "Transfer Portfolio Selected Successfully");
            driver.element().click(transferBTN);
            Report.ReportManager.LogResult("micPass", "Click on Transfer Button", "Transfer Button Clicked Successfully");
            driver.element().click(confirmBtn);
            Report.ReportManager.LogResult("micPass", "Click on Transfer Stocks to Portfolio Button", "Transfer Stocks to Portfolio Button Clicked Successfully");
            utils.waitForElementToPresent(driver, successMessage, 5);
            driver.element().verifyThat(successMessage).text().isEqualTo("Successfully Transferred");
            driver.element().click(OKBtn);
            Report.ReportManager.LogResult("micPass", "Click on OK Button", "OK Clicked Successfully");
            new Footer(driver).clickOnHome();
            Report.ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify Verify Internal Transfer", "Error on Verify Internal Transfer: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
