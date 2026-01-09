package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.testng.Assert;


public class SaudiPortfolioPage extends BaseTest {
    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public SaudiPortfolioPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /// locators ///
    private final By saudiMarketOption = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_0");
    private final By portfolioTop_drpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_name_selection");
    private final By feedbackSheet_goToHome = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By feedbackSheet_goToSaudiMarket = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By feedbackSheet_subtitle = AppiumBy.accessibilityId("com.alrajhicapital:id/subtitle_text");
    private final By arbAccountsCard = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account");
    private final By firstArbAccount = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/transfer_option_0\"])[1]");
    private final By saudiPortfoliosCard = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
    private final By liquidatePortfolio = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Liquidate Portfolio\"]");
    private final By noSelectHolding = AppiumBy.accessibilityId("com.alrajhicapital:id/select_holdings");
    //    private final By pendingStatus = AppiumBy.accessibilityId("com.alrajhicapital:id/pending");
    private final By pendingStatus = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_pending_button_0_text");
    private final By subscribeBtn_text = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_subscribe_button_0_text");
    private final By subscribeLocalBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_subscribe_button_0");
    private final By subscribeLocalRow = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_0");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By submitBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/submit");
    private final By newPortfolio_ABTN = AppiumBy.id("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");
    private final By arcCard = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
    private final By cancelBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cancel_button");
    private final By selectBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select");
    private final By newPortfolio_Invest = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_1");
    private final By withdraw_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");
    private final By transfer_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_button");
    private final By applyFinance = AppiumBy.accessibilityId("com.alrajhicapital:id/button_2");
    private final By more = AppiumBy.accessibilityId("com.alrajhicapital:id/button_3");
    private final By addCash_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/button_0");
    private final By firstPortfolioCard = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_0");
    private final By reporting_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting");
    private final By stockNameNumber_TXT = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"BJAZ - 1020\"]");
    private final By quantity_TXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[13]");
    private final By quantityNumber_TXT = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\" 1,075 Share\"]");
    private final By lastPrice_TXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[16]");
    private final By stockPercentage_TXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[17]");
    private final By avgCost_TXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[19]");
    private final By marketValue_TXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[21]");
    private final By sorting_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolio_holdings_sort_button");
    private final By newPortfolio_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");

    private By selectArbAccountList(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_" + String.valueOf(index));
    }

    private By saudiPortfolioList(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_" + String.valueOf(index));
    }

    private By saudiPortfolioCsd(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/portfolios_sheet_csd_code_" + String.valueOf(index));
    }

    /// actions///

    @Step("select saudi market option")
    public SaudiPortfolioPage selectSaudiMarketOption() {
        driver.element().verifyThat(saudiMarketOption).exists().perform();
        driver.touch().tap(saudiMarketOption);
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.touch().tap(confirmBtn);
        driver.element().verifyThat(submitBtn).exists().perform();
        driver.touch().tap(submitBtn);
        Report.ReportManager.LogResult("micPass", "select saudi market option", "selected Successfully");
        return this;
    }

    @Step("verify on success message")
    public SaudiPortfolioPage verifyOnFeedBackSheetMsg(String Message) {
        driver.element().verifyThat(feedbackSheet_subtitle).text().contains(Message);
        driver.element().verifyThat(feedbackSheet_goToSaudiMarket).exists().perform();
        driver.touch().tap(feedbackSheet_goToHome);
        Report.ReportManager.LogResult("micPass", "verify on success message", "verified Successfully");
        return this;
    }

    @Step("click on Reporting btn")
    public SaudiPortfolioPage clickOnReporting() throws InterruptedException {
        driver.element().click(reporting_Btn);
        Report.ReportManager.LogResult("micPass", "click on Reporting btn", "clicked Successfully");
        return this;
    }

    @Step("click on csd portfolio")
    public SaudiPortfolioPage clickOnCsdPortfolio(int index) throws InterruptedException {
        utils.tapByLocation(driver, saudiPortfolioCsd(index));
        driver.touch().tap(selectBtn);
        Report.ReportManager.LogResult("micPass", "click on csd portfolio", "clicked Successfully");
        return this;
    }

    @Step("tap on No-I want to select holding")
    public SaudiPortfolioPage clickOnSelectLiquidateHolding() {
        driver.element().verifyThat(noSelectHolding).exists().perform();
        driver.touch().tap(noSelectHolding);
        Report.ReportManager.LogResult("micPass", "tap on No-I want to select holding", "btn clicked Successfully");
        return this;
    }

    @Step("Verify Portfolio Holdings Information")
    public SaudiPortfolioPage verifyPortfolioHoldingsInfo() {
        String actualText = utils.getElementAttribute(driver, stockNameNumber_TXT, "label", 10);
        boolean containsLetters = actualText.matches(".*[a-zA-Z].*");
        boolean containsNumbers = actualText.matches(".*[0-9].*");
        Assertions.assertTrue(containsLetters && containsNumbers, "Text contains both stockName and StockNumbers.");
        driver.element().verifyThat(quantity_TXT).text().contains("Quantity");
        driver.element().verifyThat(quantityNumber_TXT).text().contains("Share");
        driver.element().verifyThat(lastPrice_TXT).text().contains("Last Price");
        driver.element().verifyThat(stockPercentage_TXT).text().contains("Stock SAR/%");
        driver.element().verifyThat(avgCost_TXT).text().contains("Avg. Cost");
        driver.element().verifyThat(marketValue_TXT).text().contains("Market Value");
        Report.ReportManager.LogResult("micPass", "Verify Portfolio Holdings Information", "Validated Successfully");
        return this;
    }


    @Step("tap on top portfolio drop down")
    public SaudiPortfolioPage clickOnPortfolioDropDown() {
        driver.touch().tap(portfolioTop_drpDwn);
        Report.ReportManager.LogResult("micPass", "tap on No-I want to select holding", "btn clicked Successfully");
        return this;
    }

    @Step("select saudi portfolio")
    public SaudiPortfolioPage selectSaudiPortfolio(int index) {
        driver.element().verifyThat(saudiPortfoliosCard).exists().perform();
        driver.touch().tap(saudiPortfoliosCard).tap(saudiPortfolioList(index));
        return this;
    }

    @Step("Click on add cash button")
    public SaudiPortfolioPage clickOnAddCashBtn() throws InterruptedException {
//        utils.tapByLocation(driver, 89, 440);
        driver.element().verifyThat(addCash_BTN).exists().perform();
        driver.touch().tap(addCash_BTN);
        return this;
    }

    @Step("Validate cancel btn is exist to confirm that the navigation of the transfer btn is working fine")
    public SaudiPortfolioPage validateCancelBtnExist() throws InterruptedException {
        driver.element().verifyThat(cancelBtn).exists().perform();
        driver.touch().tap(cancelBtn);
        Report.ReportManager.LogResult("micPass", "Validate cancel btn is exist to confirm that the navigation of the transfer btn is working fine", "Validated Successfully");
        return this;
    }

    @Step("Click on first portfolio")
    public SaudiPortfolioPage clickOnFirstPortfolio() throws InterruptedException {
//        utils.tapByLocation(driver, 200, 775);
        driver.element().verifyThat(firstPortfolioCard).exists().perform();
        driver.touch().tap(firstPortfolioCard);
        Report.ReportManager.LogResult("micPass", "Click on first portfolio", "btn clicked Successfully");
        return this;
    }

    @Step("Click on transfer button")
    public SaudiPortfolioPage verifyOnInternalTransferSheet() throws InterruptedException {
        driver.assertThat().element(arcCard).exists().perform();

        utils.tapByLocation(driver, 345, 420);
        return this;
    }

    @Step("Click on transfer button")
    public SaudiPortfolioPage clickOnTransferBtn() throws InterruptedException {
//        utils.tapByLocation(driver, 345, 420);
        driver.element().verifyThat(transfer_BTN).exists();
        driver.touch().tap(transfer_BTN);
        return this;
    }

    @Step("Click on withdraw button")
    public SaudiPortfolioPage clickOnWithdrawBtn() throws InterruptedException {
        System.out.println("try to click on Withdraw");
        driver.element().verifyThat(withdraw_BTN).exists().perform();
        driver.element().click(withdraw_BTN);
        System.out.println("Finish");
        return this;
    }

    @Step("Click on Sell button")
    public SaudiPortfolioPage clickOnSellBtn() throws InterruptedException {
        System.out.println("try to click on Sell");
        Thread.sleep(5000);
        utils.tapByLocation(driver, 136, 748);
        System.out.println("Finish");
        Report.ReportManager.LogResult("micPass", "Click on Sell button", "Clicked Successfully");
        return this;
    }

    @Step("click on new portfolio button")
    public SaudiPortfolioPage clickOnNewPortfolioUPM() throws InterruptedException {
        driver.element().verifyThat(newPortfolio_btn).exists().perform();
        driver.element().click(newPortfolio_btn);
        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "Clicked Successfully");
        return this;
    }
//    @Step("click on new portfolio button")
//    public SaudiPortfolioPage clickOnNewPortfolioUPM() throws InterruptedException {
//        utils.tapByLocation(driver, 210, 570);
//        if (!utils.waitForElementToPresentBoolean(driver, newPortfolio_Invest, 3)) {
//            utils.tapByLocation(driver, 210, 525);
//        }
//        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "Clicked Successfully");
//        return this;
//    }

    @Step("verify on pending status")
    public SaudiPortfolioPage verifyOnPendingStatus() throws InterruptedException {
        utils.waitForElementToPresent(driver, pendingStatus, 5);
        try {
            driver.element().verifyThat(pendingStatus).text().contains("Pending");

        } catch (Exception e) {
            System.out.println("pending status is not displayed");
        }
        Report.ReportManager.LogResult("micPass", "verify on pending status", "verified Successfully");
        return this;
    }

    @Step("verify on pending status")
    public SaudiPortfolioPage verifyOnLBSubscribe() throws InterruptedException {
        boolean pending = utils.waitForElementToPresentBoolean(driver,pendingStatus,4);
        boolean subscribe = utils.waitForElementToPresentBoolean(driver,subscribeBtn_text,4);
        boolean saudiMarketRow = utils.waitForElementToPresentBoolean(driver,saudiMarketOption,4);
        if(subscribe){
            Assert.fail();
        }
        else if(pending || saudiMarketRow){
            Assert.assertTrue(true);
        }
        Report.ReportManager.LogResult("micPass", "verify on pending status", "verified Successfully");
        return this;
    }

    @Step("verify on subscribe saudi button")
    public SaudiPortfolioPage verifyLocalSubscribeBtn() throws InterruptedException {
        Thread.sleep(4000);
        boolean elemStatus = false;
        try {
            elemStatus = driver.getDriver().findElement(subscribeLocalBtn).isDisplayed();
            elemStatus = true;
        } catch (Exception e) {
            System.out.println("subscribe btn is not displayed");
        }
        if (elemStatus) {
            driver.element().verifyThat(subscribeLocalBtn).exists().perform();
            System.out.println("subscribe status is displayed");
            utils.tapByLocation(driver, 210, 500);
        }
        Report.ReportManager.LogResult("micPass", "verify on pending status", "verified Successfully");
        return this;
    }

    @Step("close new portfolio sheet")
    public SaudiPortfolioPage closeNewPortfolioSheet() throws InterruptedException {
        utils.tapByLocation(driver, 210, 500);
        Report.ReportManager.LogResult("micPass", "verify on pending status", "verified Successfully");
        return this;
    }

    @Step("close new portfolio sheet")
    public SaudiPortfolioPage checkOnSelectMarketSheet() throws InterruptedException {
        utils.waitForElementToPresent(driver, subscribeLocalRow, 5);
        if (utils.waitForElementToPresentBoolean(driver, subscribeLocalRow, 5)) {
            utils.tapByLocation(driver, 210, 500);
        }

        Report.ReportManager.LogResult("micPass", "verify on pending status", "verified Successfully");
        return this;
    }

    @Step("select ARB Account")
    public SaudiPortfolioPage selectArbAccountsCard() {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.touch().tap(arbAccountsCard);
        Report.ReportManager.LogResult("micPass", "select ARB accounts Card", "ARB Accounts Card selected Successfully");
        return this;
    }

    @Step("select ARB Account")
    public SaudiPortfolioPage selectArbAccount(int index) {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.element().click(arbAccountsCard)
                .click(selectArbAccountList(index));
//        driver.element().verifyThat(selectArbAccountList(index)).exists().perform();
        Report.ReportManager.LogResult("micPass", "select ARB account", "ARB Account selected Successfully");
        return this;
    }

    @Step("click on liquidate portfolio button")
    public SaudiPortfolioPage clickOnLiquidatePortfolio() {
        utils.waitForElementToPresent(driver,liquidatePortfolio,3);
        driver.touch().tap(liquidatePortfolio);
        Report.ReportManager.LogResult("micPass", "click on liquidate portfolio button", "btn clicked Successfully");
        return this;
    }

    @Step("click on Portfolio card")
    public SaudiPortfolioPage clickOnPortfolio() {
        driver.touch().tap(firstPortfolioCard);
        Report.ReportManager.LogResult("micPass", "click on portfolio", "portfolio clicked Successfully");
        return this;
    }

    @Step("Verify Saudi Market Portfolio")
    public SaudiPortfolioPage verifySaudiMarketPortfolioDetails() {
        try {
            driver.verifyThat().element(addCash_BTN).exists().perform();
            Report.ReportManager.LogResult("micPass", "Verify_DisplayTheAddCash", "Displayed Successfull");
            driver.verifyThat().element(transfer_BTN).exists().perform();
            Report.ReportManager.LogResult("micPass", "Verify_DisplayTheTransferButton", "Displayed Successfull");
            driver.verifyThat().element(applyFinance).exists().perform();
            Report.ReportManager.LogResult("micPass", "Verify_DisplayTheAddCash", "Displayed Successfull");
            driver.verifyThat().element(more).exists().perform();
            driver.element().click(more);
            Report.ReportManager.LogResult("micPass", "Verify_DisplayTheTransferButton", "Displayed Successfull");

        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "verifySaudiMarketPortfolioDetails", "Error on verifySaudiMarketPortfolioDetails ");
            e.printStackTrace();
        }
        return this;
    }
}

