package Pages.Superapp.IOS;

import Helper.OtpReader;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import javax.mail.MessagingException;

import static Helper.OtpReader.otpReader;


public class TradeInvestmentFundsPage {
    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public TradeInvestmentFundsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// Locators ///
    private final By referenceNumber = AppiumBy.accessibilityId("com.alrajhicapital:id/reference_number_text");
    private final By monthlyInvestToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/if_invest_toggle_monthly");
    private final By paymentDate = AppiumBy.accessibilityId("com.alrajhicapital:id/payment_date_press");
    private final By durationList = AppiumBy.accessibilityId("com.alrajhicapital:id/duration_press");
    private final By sellTab = AppiumBy.accessibilityId("com.alrajhicapital:id/swiper_right_actions_0");
    private final By viewMore = AppiumBy.accessibilityId("com.alrajhicapital:id/top_companies");
    private final By invest = AppiumBy.accessibilityId("com.alrajhicapital:id/invest_button");
    private final By searchIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By topPerformance = AppiumBy.accessibilityId("Top Performance");
    private final By newest = AppiumBy.accessibilityId("Newest");
    private final By investTab = AppiumBy.accessibilityId("com.alrajhicapital:id/swiper_right_actions_1");
    private final By amountInvestInput = AppiumBy.accessibilityId("com.alrajhicapital:id/if_invest_amount_input");
    private final By amountSellInput = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sell_amount_input");
    private final By topFunds = AppiumBy.accessibilityId("com.alrajhicapital:id/topfunds");
    private final By topPerform = AppiumBy.accessibilityId("Top Performance");
    private final By highRisk = AppiumBy.xpath("//XCUIElementTypeStaticText[@label='High Risk']");
    private final By lowRisk = AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Low Risk']");
    //private final By amountSellInput = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sell_amount_input");
    private final By maxInvestBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_max_button");
    private final By totalUnits = AppiumBy.accessibilityId("com.alrajhicapital:id/if_max_button");
    private final By placeOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_place_order_button");
    private final By termsInvestCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_test_check_box");
    private final By termsSellCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/BouncyCheckbox_pressable");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button");
    // private final By sellReasonList = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sell_sell_reason_dropdown");
    private final By sellReasonList = AppiumBy.xpath("(//XCUIElementTypeOther[@label='Sell Reason Sell Reason "+'\uE928'+"])[3]");
    private final By sellReasonList0_WalletPerformance = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By sellReasonListIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sell_sell_reason_dropdown");
    private final By walletPerfReason = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By scrollView = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sell_scroll_view");
    private final By scrollViewInvest = AppiumBy.accessibilityId("com.alrajhicapital:id/if_invest_scroll_view");
    private final By acknowledgeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button");
    private final By TraderacknowledgeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_test_check_box");
    private final By backToProductsPageBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By redeemSucesstxt = AppiumBy.accessibilityId("com.alrajhicapital:id/subtitle_text");
    private final By feedbackTitleTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By plusBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/plus_icon");
    private final By monthlyPlusBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/monthly_invest_plus");
    private final By otherSellReason = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/list_item_4\"])[1]");
    private final By otherSellReasonTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/if_sell_other_sell_reason_input");
    private final By doneBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By reinvestToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/if_invest_toggle_reinvest");
    private final By sourceOfCash = AppiumBy.accessibilityId("com.alrajhicapital:id/change_source_of_cash_button");
    private final By walletSource = AppiumBy.accessibilityId("com.alrajhicapital:id/arc_wallet0");
    private final By continueBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_continue_smart_investment");
    private final By proceedSheetBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_smart_invest_sheet_proceed");
//    private final By proceedBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_proceed_smart_investment");
    private final By proceedBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/proceed");
    private final By nextBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/next");
    private final By smartAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/if_amount_input_press");
    private final By changeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_change_investment_strategy");
    private final By doneNumPadBtn = AppiumBy.accessibilityId("Done");
    private final By growthOption_RB = AppiumBy.accessibilityId("com.alrajhicapital:id/if_investment_plan_screen_strategy_radio_0");
    private final By riskLevel = AppiumBy.xpath("//XCUIElementTypeStaticText[@label=\"Risk Level\"]");
    private final By fundID = AppiumBy.id("com.alrajhicapital:id/if_fund_detail_product_fund");
    private By smartStrategy(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_smart_invest_strategy_sheet_radio_" + String.valueOf(index));
    }

    private By monthlyPick(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/monthly_pick_" + String.valueOf(index));
    }

    private By selectInvest(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_" + String.valueOf(index));
    }
    private By fund(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_funds_product_fund_" + (index));
    }


    /// Actions ///

    @Step("click on monthly investment")
    public TradeInvestmentFundsPage clickOnMonthlyInvestment() {
        driver.element().verifyThat(monthlyInvestToggle).exists().perform();
        driver.touch().tap(monthlyInvestToggle);
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "click on monthly investment", "btn clicked Successfully");
        return this;
    }

    @Step("click on acknowledge investment")
    public TradeInvestmentFundsPage clickOnAcknowledgw() {
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "click on monthly investment", "btn clicked Successfully");
        return this;
    }

    @Step("verify on reference number")
    public TradeInvestmentFundsPage verifyOnReferenceNumber() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(referenceNumber).text().matchesRegex(".*\\d.*");
        ReportManager.LogResult("micPass", "click on continue btn", "btn clicked Successfully");
        return this;
    }
    @Step("click on continue btn")
    public TradeInvestmentFundsPage clickOnContinueBtn() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(continueBtn).exists().perform();
        driver.touch().tap(continueBtn);
        ReportManager.LogResult("micPass", "click on continue btn", "btn clicked Successfully");
        return this;
    }

    @Step("click on continue btn")
    public TradeInvestmentFundsPage validateInvestFundPagedetails() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(topFunds).exists().perform();
        ReportManager.LogResult("micPass", "To verify topFunds are display", "topFunds are displayed Successfully");
        driver.element().verifyThat(topPerform).exists().perform();
        ReportManager.LogResult("micPass", "To verify topPerformance tab is display", "topPerformance tab is displayed Successfully");
        driver.element().verifyThat(highRisk).exists().perform();
        ReportManager.LogResult("micPass", "To verify highRisk tab is display", "highRisk tab is displayed Successfully");
        driver.element().verifyThat(lowRisk).exists().perform();
        ReportManager.LogResult("micPass", "To verify lowRisk tab is display", "lowRisk tab is displayed Successfully");
        return this;
    }

    @Step("click on continue btn")
    public TradeInvestmentFundsPage validateInvestFundPage() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(searchIcon).exists().perform();
        ReportManager.LogResult("micPass", "To verify SearchIcon are display", "SearchIcon are displayed Successfully");
        driver.element().verifyThat(topPerformance).exists().perform();
        ReportManager.LogResult("micPass", "To verify topPerformance tab is display", "topPerformance tab is displayed Successfully");
        driver.element().verifyThat(newest).exists().perform();
        ReportManager.LogResult("micPass", "To verify Newest tab is display", "Newest tab is displayed Successfully");
        return this;
    }

    @Step("click on fund")
    public TradeInvestmentFundsPage clickOnInvestFund(int index) {
        driver.element().verifyThat(fund(index)).exists().perform();
        driver.element().click(fund(index));
        Report.ReportManager.LogResult("micPass", "click on fund", "clicked Successfully");
        return this;
    }
    @Step("click on continue btn")
    public TradeInvestmentFundsPage selectInvestFund() {
        driver.element().click(selectInvest(0));
        driver.element().verifyThat(riskLevel).exists().perform();
        ReportManager.LogResult("micPass", "To verify riskLevel is display", "riskLevel are displayed Successfully");
        driver.element().verifyThat(fundID).exists().perform();
        ReportManager.LogResult("micPass", "To verify FundName tab is display", "FundName tab is displayed Successfully");
        return this;
    }

    @Step("setup monthly invest plan")
    public TradeInvestmentFundsPage enterMonthlyInvestmentPlan() {
        driver.element().verifyThat(monthlyPlusBtn).exists().perform();
        driver.touch().tap(monthlyPlusBtn);
        driver.element().verifyThat(paymentDate).exists().perform();
        driver.touch().tap(paymentDate)
                .tap(monthlyPick(0))
                .tap(durationList)
                .tap(monthlyPick(0));
//        driver.element().verifyThat(proceedBtn).exists().perform();
//        driver.touch().tap(proceedBtn);
        ReportManager.LogResult("micPass", "click on proceed btn", "btn clicked Successfully");
        return this;
    }

    @Step("click on proceed btn")
    public TradeInvestmentFundsPage clickOnTotalUnits() {
        driver.element().verifyThat(totalUnits).exists().perform();
        driver.touch().tap(totalUnits);
        Report.ReportManager.LogResult("micPass", "click on proceed btn", "btn clicked Successfully");
        return this;
    }
    @Step("click on proceed btn")
    public TradeInvestmentFundsPage clickOnProceedBtn() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(proceedBtn).exists().perform();
        driver.touch().tap(proceedBtn);
        ReportManager.LogResult("micPass", "click on proceed btn", "btn clicked Successfully");
        return this;
    }
 @Step("click on Next btn")
    public TradeInvestmentFundsPage clickOnNextBtn() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(nextBtn).exists().perform();
        driver.touch().tap(nextBtn);
        ReportManager.LogResult("micPass", "click on Next btn", "btn clicked Successfully");
        return this;
    }


    @Step("enter smart amount")
    public TradeInvestmentFundsPage enterSmartAmount(int amount) throws InterruptedException {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(smartAmount).exists().perform();
        driver.element().typeAppend(smartAmount, String.valueOf(amount));
        utils.tapByLocation(driver,274,240);
//                .click(doneNumPadBtn);
        ReportManager.LogResult("micPass", "Select smart strategy", "value selected Successfully");
        return this;
    }

    @Step("select smart strategy")
    public TradeInvestmentFundsPage clickOnSmartStrategy(int index) {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(smartStrategy(index)).exists().perform();
        driver.touch().tap(smartStrategy(index));
        ReportManager.LogResult("micPass", "Select smart strategy", "value selected Successfully");
        return this;
    }

    @Step("change smart strategy")
    public TradeInvestmentFundsPage changeSmartStrategy(int index) {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(changeBtn).exists().perform();
        driver.touch().tap(changeBtn);
        driver.element().verifyThat(smartStrategy(index)).exists().perform();
        driver.touch().tap(smartStrategy(index)).tap(proceedSheetBtn);
        ReportManager.LogResult("micPass", "change smart strategy", "value selected Successfully");
        return this;
    }

    @Step("Click on done btn")
    public TradeInvestmentFundsPage clickOnDoneBtn() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(doneBtn).exists().perform();
        driver.touch().tap(doneBtn);
        ReportManager.LogResult("micPass", "Click on done btn", "done btn Clicked Sucessfully");
        return this;
    }   @Step("Click on Growth Option")
    public TradeInvestmentFundsPage clickOnGrowthOption() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(growthOption_RB).exists().perform();
        driver.touch().tap(growthOption_RB);
        ReportManager.LogResult("micPass", "Click on Growth Option", "Growth Option Clicked Sucessfully");
        return this;
    }


    @Step("select wallet source of cash")
    public TradeInvestmentFundsPage selectWalletSourceOfCash() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(sourceOfCash).exists().perform();
        driver.touch().tap(sourceOfCash).tap(walletSource);
        ReportManager.LogResult("micPass", "Click on done btn", "done btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on re-invest toggle")
    public TradeInvestmentFundsPage clickOnReinvestToggle() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(reinvestToggle).exists().perform();
        driver.touch().tap(reinvestToggle);
        ReportManager.LogResult("micPass", "Click on re-invest toggle", "toggle Clicked Successfully");
        return this;
    }


    @Step("click on Anywhere")
    public TradeInvestmentFundsPage clickOnAnywhere() throws InterruptedException {
        utils.tapByLocation(driver,355,418);
        Report.ReportManager.LogResult("micPass", "click on Anywhere", "Clicked Successfully");
        return this;
    }


    @Step("Click on sell tab")
    public TradeInvestmentFundsPage clickOnSellTab() {
        ReportManager = new ReportManager(driver);

        driver.touch().tap(sellTab);
        ReportManager.LogResult("micPass", "Click on sell tab", "sell tab Clicked Sucessfully");

        return this;
    }

    @Step("Click on back to products button")
    public TradeInvestmentFundsPage clickOnBackToProductsButton() {
        driver.element().verifyThat(backToProductsPageBtn).exists().perform();
        driver.touch().tap(backToProductsPageBtn);
        ReportManager.LogResult("micPass", "Click on back To Products Page Btn", "back To Products Page Btn Clicked Sucessfully");
        return this;
    }

    public TradeInvestmentFundsPage clickSelectSellReason() throws InterruptedException {
        utils.swipeIOS(driver,"UP");
        utils.swipeIOS(driver,"UP");
        driver.touch().tap(sellReasonList);
        return this;
    }

    @Step("Click on Sell Reason list")
    public TradeInvestmentFundsPage clickOnSellReasonList() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            /*utils.swipeIOS(driver,"UP");
            utils.swipeIOS(driver,"UP");
            utils.swipeIOS(driver,"UP");*/
            //utils.tapByLocation(driver, sellReasonList);
            utils.tapByLocation(driver,200,720);
        } else {
            driver.touch().tap(sellReasonList);
            driver.element().click(sellReasonList0_WalletPerformance);
        }
        ReportManager.LogResult("micPass", "swipe on sell Reason List", "sell Reason List swiped  Sucessfully");
        return this;
    }

    @Step("select other Sell Reason")
    public TradeInvestmentFundsPage selectOtherOption() {
        driver.touch().tap(otherSellReason)
                .element().typeAppend(otherSellReasonTxt, "text")
                .click(maxInvestBtn).verifyThat(otherSellReasonTxt).exists().perform();
        ReportManager.LogResult("micPass", "click on other sell Reason", "other sell Reason clicked  Sucessfully");
        return this;
    }

    @Step("Select Wallet performance sell reason")
    public TradeInvestmentFundsPage clickOnWalletPerformance() {
        driver.touch().tap(walletPerfReason);
        ReportManager.LogResult("micPass", "Click on wallet Perf Reason", "wallet Perf Reason Clicked Sucessfully");


        return this;
    }

    @Step("Enter amount")
    public TradeInvestmentFundsPage enterAmount(String type, String amount) {
        if (type.equalsIgnoreCase("invest")) {
            driver.element().verifyThat(amountInvestInput).exists().perform();
            driver.element().typeAppend(amountInvestInput, amount);
            ReportManager.LogResult("micPass", "verify amount invest input", "amount invest input verified Sucessfully");

        } else if (type.equalsIgnoreCase("sell")) {
            driver.element().verifyThat(amountSellInput).exists().perform();
            driver.element().typeAppend(amountSellInput, amount);
            ReportManager.LogResult("micPass", "verify amount sell input", "amount sell input verified Sucessfully");

        }
        driver.touch().tap(maxInvestBtn);
        ReportManager.LogResult("micPass", "hide native keyboard", "Native keyboard hided Sucessfully");

        return this;
    }

    @Step("Click on Max button")
    public TradeInvestmentFundsPage clickOnMaxBtn(String type) {
        if (type.equalsIgnoreCase("invest")) {
            driver.element().verifyThat(maxInvestBtn).exists().perform();
            driver.touch().tap(maxInvestBtn);
            ReportManager.LogResult("micPass", "Tap on max invest Btn", "max invest Btn Clicked Sucessfully");

        } else if (type.equalsIgnoreCase("sell")) {
            driver.touch().tap(totalUnits);
            ReportManager.LogResult("micPass", "Tap on max sell Btn", "max sell Btn Clicked Sucessfully");
        }
        return this;
    }

    @Step("Click on place order button")
    public TradeInvestmentFundsPage clickOnPlaceOrderBtn() {
        driver.element().verifyThat(placeOrderBtn).exists().perform();
        driver.touch().tap(placeOrderBtn);
        ReportManager.LogResult("micPass", "Tap on place Order Btn", "place Order Btn Clicked Sucessfully");
        return this;
    }
       @Step("Validate Place Order Btn is exist")
    public TradeInvestmentFundsPage validatePlaceOrderBtnExist() {
        driver.element().verifyThat(placeOrderBtn).exists().perform();
        ReportManager.LogResult("micPass", "Validate Place Order Btn is exist", "place Order Btn exist");
        return this;
    }

    @Step("Click terms check box")
    public TradeInvestmentFundsPage clickOntermsCheckBox(String type) {
        if (type.equalsIgnoreCase("invest")) {
            driver.element().verifyThat(termsInvestCheckBox).exists().perform();
            driver.touch().tap(termsInvestCheckBox);
            ReportManager.LogResult("micPass", "Tap on terms Invest CheckBox", "terms Invest CheckBox Clicked Sucessfully");

        } else if (type.equalsIgnoreCase("sell")) {
            driver.element().verifyThat(termsSellCheckBox).exists().perform();
            driver.touch().tap(termsSellCheckBox);
            ReportManager.LogResult("micPass", "Tap on terms sell CheckBox", "terms sell CheckBox Clicked Sucessfully");
        }
        return this;
    }

    @Step("Click on confirm button")
    public TradeInvestmentFundsPage clickOnConfirmBtn() {
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "Tap on confirm Btn", "confirm Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on confirm button")
    public TradeInvestmentFundsPage clickOnAcknowledgeBtn() {
        driver.element().verifyThat(acknowledgeBtn).exists().perform();
        driver.touch().tap(acknowledgeBtn);
        ReportManager.LogResult("micPass", "Tap on acknowledge Btn", "acknowledge Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on confirm button")
    public TradeInvestmentFundsPage TraderclickOnAcknowledgeBtn() {
        driver.element().verifyThat(TraderacknowledgeBtn).exists().perform();
        driver.touch().tap(TraderacknowledgeBtn);
        ReportManager.LogResult("micPass", "Tap on acknowledge Btn", "acknowledge Btn Clicked Sucessfully");

        return this;
    }

    @Step("validate on redeem success txt")
    public TradeInvestmentFundsPage validateOnRedeemSuccessTxt() {

        driver.verifyThat().element(feedbackTitleTxt).exists().perform();
        driver.element().verifyThat(feedbackTitleTxt).text().contains("Your redemption has been successfully");
        Report.ReportManager.LogResult("micPass", "Verify redeem Sucess txt", "redeem Sucess txt is verified Sucessfully");
        return this;
    }

    @Step("validate on invest success txt")
    public TradeInvestmentFundsPage validateOnInvestSuccessTxt() {
        driver.verifyThat().element(feedbackTitleTxt).exists();
        ReportManager.LogResult("micPass", "Verify invest Success txt", "invest Sucess txt is verified Sucessfully");

        return this;
    }
    @Step("validate on feedback success txt")
    public TradeInvestmentFundsPage validateOnFeedbackSuccessTxt(String text) {
        driver.element().verifyThat(feedbackTitleTxt).text().contains(text);
        driver.touch().tap(doneBtn);
        Report.ReportManager.LogResult("micPass", "validate on feedback success txt", "Success txt is verified Successfully");

        return this;
    }

    @Step("validate on feedback success txt")
    public TradeInvestmentFundsPage validateInvestFund() {

        driver.element().verifyThat(viewMore).exists();
        driver.touch().tap(viewMore);
        Report.ReportManager.LogResult("micPass", "click on viewMore", "viewMore button is verified Successfully");
        return this;
    }

    @Step("click on Invest button")
    public TradeInvestmentFundsPage clickInvestFund() {
        driver.element().verifyThat(invest).exists();
        driver.touch().tap(invest);
        Report.ReportManager.LogResult("micPass", "click on invest button", "Invest button is clicked Successfully");
        return this;
    }

    @Step("enter amount on Invest")
    public TradeInvestmentFundsPage enterInvestAmount() {

        driver.element().verifyThat(invest).exists();
        driver.touch().tap(invest);
        Report.ReportManager.LogResult("micPass", "click on invest button", "Invest button is clicked Successfully");
        return this;
    }

    @Step("Enter Otp")
    public TradeInvestmentFundsPage enterOtp() throws MessagingException, InterruptedException {
//        Thread.sleep(Duration.ofSeconds(30));
        String otp = otpReader(driver,"NotUCM");
        OtpReader.sendAction(driver,otp);
        return this;
    }

    public TradeInvestmentFundsPage enterStockCount(String amount){
        driver.element().typeAppend(amountSellInput, amount);
        ReportManager.LogResult("micPass", "verify amount sell input", "amount sell input verified Sucessfully");
        return this;
    }
}
