package Pages.Superapp.IOS;

import Helper.utils;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import Report.ReportManager;

public class InternalTransferpage {

    private SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public InternalTransferpage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators //////////////
    private final By internalTransferBtn = By.xpath("//android.widget.TextView[@text=\"Internal Transfer\"]");
    private final By select_source = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_source");
    private final By ARC_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
    private final By Select_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_button");
    private final By Select_destination = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_destination");
    private final By amount_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/ucm_amount_input");
    private final By IBMarket_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_international_market");
    private final By SARPortfolio_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_2");
    private final By USDPortfolio_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_international_market_0");
    private final By TransferCash_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_cash_button");
    private final By Confirm_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
    private final By done_btn = AppiumBy.accessibilityId("Done");


    //////////// Actions //////////////
    @Step("validate on internal transfer page")
    public InternalTransferpage validateOnInternalTransfer() {

        ReportManager = new ReportManager(driver);
        driver.verifyThat().element(internalTransferBtn).exists().perform();
        ReportManager.LogResult("micPass", "Verify  on internal Transfer Btn", "Select the internal Transfer Btn");

        return this;
    }

    @Step("Select sources")
    public InternalTransferpage clickOnSource() {
        driver.verifyThat().element(select_source).exists().perform();
        driver.element().click(select_source);
        ReportManager.LogResult("micPass", "Click on ARC Account", "ARC account clicked");
        return this;
    }
    @Step("Click on ARC Account")
    public InternalTransferpage clickOnARCAccount() {
        driver.verifyThat().element(ARC_Option).exists().perform();
        driver.element().click(ARC_Option);
        ReportManager.LogResult("micPass", "Click on ARC Account", "ARC account clicked");
        return this;
    }
    @Step("Hide the Keyboard")
    public InternalTransferpage HideKeyboard() throws InterruptedException {
        utils.tapOnElement(driver,done_btn,2);
        ReportManager.LogResult("micPass", "Hide the Keyboard", "Keyboard hidden");
        return this;
    }

    @Step("Select destination")
    public InternalTransferpage clickOnDestination() {
        driver.verifyThat().element(Select_destination).exists().perform();
        driver.element().click(Select_destination);
        ReportManager.LogResult("micPass", "Click on ARC Account", "ARC account clicked");
        return this;
    }

    @Step("Click On Select Button")
    public InternalTransferpage clickOnSelect_Btn() {
        driver.verifyThat().element(Select_Btn).exists().perform();
        driver.element().click(Select_Btn);
        ReportManager.LogResult("micPass", "Click on ARC Account", "ARC account clicked");
        return this;
    }

    @Step("Click on ARC Account")
    public InternalTransferpage enterTransAmount(String Amount) {
        driver.verifyThat().element(amount_IN).exists().perform();
        driver.element().click(amount_IN).typeAppend(amount_IN, Amount);
        ReportManager.LogResult("micPass", "Enter the amount", "Amount entered successfully");
        return this;
    }

    @Step("Select IB Market")
    public InternalTransferpage selectIBMarketOption() {
        driver.element().click(IBMarket_Option);
        ReportManager.LogResult("micPass", "Select IB Market", "IB selected successfully");
        return this;
    }

    @Step("Select USD portfolio")
    public InternalTransferpage selectUSdPortfolioOption() {
        driver.element().click(USDPortfolio_Option);
        ReportManager.LogResult("micPass", "Select USD portfolio", "USD selected successfully");
        return this;
    }

    @Step("Click Transfer btn")
    public InternalTransferpage clickTransferBTN() {
        driver.element().click(TransferCash_BTN);
        ReportManager.LogResult("micPass", "Click Transfer btn", "Transfer btn clicked successfully");
        return this;
    }
    @Step("Click Confirm btn")
    public InternalTransferpage clickConfirmBTN() {
        driver.element().click(Confirm_BTN);
        ReportManager.LogResult("micPass", "Click Transfer btn", "Transfer btn clicked successfully");
        return this;
    }
    @Step("Click back to dashboard btn")
    public InternalTransferpage clickBackToDashboardBTN() throws InterruptedException {
        Thread.sleep(8000);
        utils.tapByLocation(driver,212,856);
        utils.tapByLocation(driver,212,856);
        ReportManager.LogResult("micPass", "Click Transfer btn", "Transfer btn clicked successfully");
        return this;
    }


}
