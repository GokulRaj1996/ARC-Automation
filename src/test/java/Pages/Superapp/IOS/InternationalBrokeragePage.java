package Pages.Superapp.IOS;

import Helper.OtpReader;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import javax.mail.MessagingException;

public class InternationalBrokeragePage extends BaseTest {

    private final SHAFT.GUI.WebDriver driver;

    public InternationalBrokeragePage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ReportManager reportManager;

    /////////// Locators ///////////
    private final By arb_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account");
    private final By arbAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account_0");
    private final By arcAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
    private final By arcAccountlist1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account_0");
    private final By LBPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
    private final By LBPortfolio_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_0");
    private final By IBPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_international_market");
    private final By IBPortfolio_FOption = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_0");
    private final By cashAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/ucm_amount_input");
    private final By doneKey = AppiumBy.accessibilityId("Done");
    private final By transferCash_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_cash_button");
    private final By confirm_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
    private final By successMSG = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By done_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By switchTransferMark = AppiumBy.accessibilityId("com.alrajhicapital:id/switch_press");
    private final By transferBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_transfer_cash_button");
    private final By port_transferBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_button");
    private final By addCashBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_add_cash_button");
    private final By port_addCashBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_button");
    private final By Int_addCash = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_button");
    private final By Int_withdraw = AppiumBy.accessibilityId("com.alrajhicapital:id/withdraw_button");
    private final By Int_arcAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
    private final By withdrawBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_withdraw_cash_button");
    private final By allproductdsDropdown = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_withdraw_cash_button");
    private final By selectsaudi = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_scr");
    private final By ibHolding = AppiumBy.accessibilityId("Holdings");
    public final By keyBoardDoneBtn = By.xpath("//XCUIElementTypeButton[@name=\"Done\"]");
    public final By AddCash = AppiumBy.accessibilityId("com.alrajhicapital:id/button_0");
    private final By Select_destination = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_destination");
    private By tradingMarket(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/trade_button_" + String.valueOf(index));
    }
    // Crowd Fund Details
    private final By endDate = AppiumBy.accessibilityId("cf_date");
    private final By productTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_product_title");
    private final By productDescription = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_product_description");
    private final By dealSize = AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_subtitle");
    private final By expected_ROI = AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_expected_roi_value");
    private final By fundDuration = AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_fund_duration_subtitle");
    private final By dividendPolicy = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_dividend_policy_subtitle");
    private final By unitPrice = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_unit_price_subtitle");
    private final By startDate = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_fund_start_date_subtitle");
    // real estate details
    private final By about = AppiumBy.accessibilityId("com.alrajhicapital:id/real_estate_pill_ 0");
    private final By attachment = AppiumBy.accessibilityId("com.alrajhicapital:id/real_estate_pill_ 1");
    private final By team = AppiumBy.accessibilityId("com.alrajhicapital:id/real_estate_pill_ 2");
    // calculate investment
    private final By returnOfInvestment = AppiumBy.accessibilityId("com.alrajhicapital:id/total_value_sar");
    private final By increaseExpAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_increase_expected_amount_button");
    private final By decreaseExpAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_decrease_expected_amount_button");
    private final By expectedAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_amount_expected_amount_button");
    private final By increaseInvestAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_increase_investing_amount_button");
    private final By decreaseInvestAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_decrease_investing_amount_button");
    private final By investingAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_amount_investing_amount_button");
    private final By buyBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_invest_details_button");
    private final By payAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/invest_amount");
    private final By investBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_place_order_button");
    private final By sm_portFolio = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_0");
    private final By termsCheckBox = AppiumBy.accessibilityId("cf_confirm_invest_accept_terms_&_conditions_radio_button");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_confirm_invest_confirm_button");
    private final By feedbackTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By viewOrdersBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By source1 = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_source");
    private final By selectBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_button");
    private final By saudiPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_0\n");
    private final By livemarket = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Live Market\"]\n");
    private final By nomuc = AppiumBy.accessibilityId("NOMUC");





//    private final By saudiOrdersTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_basket_item_0");
    ////////// Actions //////////

    @Step("verify on calculations")
    public InternationalBrokeragePage verifyOnCalculations(){
//        DecimalFormat df = new DecimalFormat("#.00");
        driver.element().click(increaseExpAmount);
        String expected_roi = driver.element().getText(expected_ROI).split("%")[0];
        String unitPrice_Txt = driver.element().getText(unitPrice).split(" ")[0];
        Double expected_amount_double = Double.parseDouble(unitPrice_Txt)*(Double.parseDouble(expected_roi)/100);
        String expected_amount = String.format("%.2f",expected_amount_double);
        Double expectedReturnOfInvest_double  =Double.parseDouble(expected_amount)+Double.parseDouble(unitPrice_Txt);
        String expectedReturnOfInvest = String.format("%.2f",expectedReturnOfInvest_double);
        String actualReturnOfInvest = driver.element().getText(returnOfInvestment).split(" ")[0];
        driver.element().verifyThat(investingAmount).text().equalsIgnoringCaseSensitivity(unitPrice_Txt);
        driver.element().verifyThat(expectedAmount).text().equalsIgnoringCaseSensitivity(expected_amount);
        Assert.assertEquals(actualReturnOfInvest,expectedReturnOfInvest);
        ReportManager.LogResult("micPass", "verify on calculations", "verified Successfully");
        return this;
    }
    @Step("verify on fund details")
    public InternationalBrokeragePage verifyOnFundDetails(){
        driver.element().verifyThat(endDate).exists().perform();
        driver.element().verifyThat(productTitle).exists().perform();
        driver.element().verifyThat(productDescription).exists().perform();
        driver.element().verifyThat(dealSize).exists().perform();
        driver.element().verifyThat(expected_ROI).exists().perform();
        driver.element().verifyThat(fundDuration).exists().perform();
        driver.element().verifyThat(dividendPolicy).exists().perform();
        driver.element().verifyThat(unitPrice).exists().perform();
        driver.element().verifyThat(startDate).exists().perform();
        driver.element().verifyThat(about).exists().perform();
        driver.element().verifyThat(attachment).exists().perform();
        driver.element().verifyThat(team).exists().perform();
        ReportManager.LogResult("micPass", "click on view order btn", "clicked Successfully");
        return this;
    }
    @Step("click on view order btn")
    public InternationalBrokeragePage clickOnViewOrdersBtn() throws InterruptedException {
        driver.element().click(viewOrdersBtn);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on view order btn", "clicked Successfully");
        return this;
    }
    @Step("Hide the Keyboard")
    public InternationalBrokeragePage HideKeyboard() {
        driver.element().click(doneKey);
        ReportManager.LogResult("micPass", "Hide the Keyboard", "Keyboard hidden");
        return this;
    }
    @Step("Verify increase expected amount")
    public InternationalBrokeragePage verifyIncreaseExpectedAmount(){
        String currentAmount = driver.element().getText(expectedAmount);
        driver.element().click(increaseExpAmount);
        if(Double.parseDouble(driver.element().getText(expectedAmount))<=Double.parseDouble(currentAmount)){
            Assert.fail("plus btn for expected amount is not working ");
        }
        ReportManager.LogResult("micPass", "Verify increase expected amount", "verified Successfully");
        return this;
    }
    @Step("Verify total pay amount")
    public InternationalBrokeragePage verifyPayAmount(){
        driver.element().click(increaseInvestAmount);
        String investAmount = driver.element().getText(investingAmount);
        driver.element().verifyThat(payAmount).text().isEqualTo(investAmount);
        ReportManager.LogResult("micPass", "Verify total pay amount", "verified Successfully");
        return this;
    }
    @Step("Verify decrease expected amount")
    public InternationalBrokeragePage verifyDecreaseExpectedAmount(){
        String currentAmount = driver.element().getText(expectedAmount);
        driver.element().click(decreaseExpAmount);
        if(Double.parseDouble(driver.element().getText(expectedAmount))>=Double.parseDouble(currentAmount)){
            Assert.fail("minus btn for expected amount is not working ");
        }
        ReportManager.LogResult("micPass", "Verify decrease expected amount", "verified Successfully");
        return this;
    }
    @Step("Verify decrease investing amount")
    public InternationalBrokeragePage verifyDecreaseInvestingAmount(){
        String currentAmount = driver.element().getText(investingAmount);
        driver.element().click(decreaseInvestAmount);
        if(Double.parseDouble(driver.element().getText(investingAmount))>=Double.parseDouble(currentAmount)){
            Assert.fail("minus btn for investing amount is not working ");
        }
        ReportManager.LogResult("micPass", "Verify decrease investing amount", "verified Successfully");
        return this;
    }
    @Step("Verify increase investing amount")
    public InternationalBrokeragePage verifyIncreaseInvestingAmount(){
        String currentAmount = driver.element().getText(investingAmount);
        driver.element().click(increaseInvestAmount);
        if(Double.parseDouble(driver.element().getText(investingAmount))<=Double.parseDouble(currentAmount)){
            Assert.fail("plus btn for investing amount is not working ");
        }
        ReportManager.LogResult("micPass", "Verify increase investing amount", "verified Successfully");
        return this;
    }
    @Step("verify feedback message")
    public InternationalBrokeragePage verifyOnFeedbackMessage(String text){
        driver.element().verifyThat(feedbackTitle).text().contains(text);
        ReportManager.LogResult("micPass", "verify feedback message", "verified Successfully");
        return this;
    }
    @Step("enter otp")
    public InternationalBrokeragePage enterOtp() throws InterruptedException {
        String otp =OtpReader.otpReader(driver,"NotUCM");
        OtpReader.sendAction(driver,otp);
        ReportManager.LogResult("micPass", "enter otp", "entered Successfully");
        return this;
    }

    @Step("Enter Otp")
    public InternationalBrokeragePage enterOtpArb() throws MessagingException, InterruptedException {
        System.setProperty("otpStatic", "false");
        System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        String otp = OtpReader.otpReader(driver, "NotUCM");
        OtpReader.sendAction(driver, otp);
        return this;
    }
    @Step("Click on terms check box box")
    public InternationalBrokeragePage clickOnConfirmBtn(){
        driver.element().click(confirmBtn);
        ReportManager.LogResult("micPass", "Click on invest btn", "Clicked Successfully");
        return this;
    }
    @Step("Click on terms check box box")
    public InternationalBrokeragePage clickOnTerms(){
        driver.element().click(termsCheckBox);
        ReportManager.LogResult("micPass", "Click on invest btn", "Clicked Successfully");
        return this;
    }
    @Step("Click on invest btn")
    public InternationalBrokeragePage clickOnInvestBtn(){
        driver.element().click(investBtn);
        ReportManager.LogResult("micPass", "Click on invest btn", "Clicked Successfully");
        return this;
    }
    @Step("Select destination")
    public InternationalBrokeragePage clickOnDestination() {
        driver.verifyThat().element(Select_destination).exists().perform();
        driver.element().click(Select_destination);
        ReportManager.LogResult("micPass", "Click on ARC Account", "ARC account clicked");
        return this;
    }
    @Step("Click on increase expected amount")
    public InternationalBrokeragePage clickOnIncreaseExpAmount(){
        driver.element().click(increaseExpAmount);
        ReportManager.LogResult("micPass", "Click on increase expected amount", "Clicked Successfully");
        return this;
    }
    @Step("Click on increase expected amount")
    public InternationalBrokeragePage clickOnIncreaseInvestAmount(){
        driver.element().click(increaseInvestAmount);
        ReportManager.LogResult("micPass", "Click on increase invest amount", "Clicked Successfully");
        return this;
    }
    @Step("Click on increase expected amount")
    public InternationalBrokeragePage clickOnBuyBtn(){
        driver.element().click(buyBtn);
        ReportManager.LogResult("micPass", "Click on increase invest amount", "Clicked Successfully");
        return this;
    }
    @Step("Click on Add Cash")
    public InternationalBrokeragePage sm_clickOnAddCash() throws InterruptedException {
        driver.element().verifyThat(port_addCashBtn).exists().perform();
        driver.touch().tap(port_addCashBtn);
        ReportManager.LogResult("micPass", "Click on Add Cash", "Clicked Successfully");
        return this;
    }

    @Step("Click on PortFolio")
    public InternationalBrokeragePage clickOnSm_Portfolio() throws InterruptedException {
        driver.element().verifyThat(sm_portFolio).exists().perform();
        driver.touch().tap(sm_portFolio);
        ReportManager.LogResult("micPass", "Click on PortFolio", "Clicked Successfully");
        return this;
    }

    @Step("Click on Add Cash")
    public InternationalBrokeragePage clickOnAddCashInt() throws InterruptedException {
        driver.element().verifyThat(Int_addCash).exists().perform();
        driver.touch().tap(Int_addCash);
        ReportManager.LogResult("micPass", "Click on Add Cash", "Clicked Successfully");
        return this;
    }
    @Step("Select source account")
    public InternationalBrokeragePage clickOnSource() {
        driver.element().verifyThat(source1).exists().perform();
        driver.element().click(source1);
        ReportManager.LogResult("micPass", "Select source account", "source account Successfully");
        return this;
    }

    @Step("Select source account")
    public InternationalBrokeragePage selectBtn() {
        driver.element().verifyThat(selectBtn).exists().perform();
        driver.element().click(selectBtn);
        ReportManager.LogResult("micPass", "Select source account", "source account Successfully");
        return this;
    }
    @Step("Click on Add Cash")
    public InternationalBrokeragePage clickOnwithdrawInt() throws InterruptedException {
        driver.element().verifyThat(Int_withdraw).exists().perform();
        driver.touch().tap(Int_withdraw);
        ReportManager.LogResult("micPass", "Click on Add Cash", "Clicked Successfully");
        return this;
    }
    @Step("Click on Add Cash")
    public InternationalBrokeragePage tapOnAddCash() throws InterruptedException {
        //utils.tapByLocation(driver, 86, 488);
        driver.element().click(AddCash);
        ReportManager.LogResult("micPass", "Click on Add Cash", "Clicked Successfully");
        return this;
    }

    @Step("Click on Withdraw")
    public InternationalBrokeragePage clickOnWithdraw() throws InterruptedException {
//        utils.tapByLocation(driver, 213, 398);
        driver.element().verifyThat(withdrawBtn).exists().perform();
        driver.touch().tap(withdrawBtn);
        ReportManager.LogResult("micPass", "Click on Withdraw", "Clicked Successfully");
        return this;
    }

    @Step("Click on Transfer")
    public InternationalBrokeragePage clickOnTransfer() throws InterruptedException {
//        utils.tapByLocation(driver, 351, 398);
        driver.element().verifyThat(transferBtn).exists().perform();
        driver.element().click(transferBtn);
        ReportManager.LogResult("micPass", "Click on Transfer", "Clicked Successfully");
        return this;
    }

    @Step("Click on Transfer")
    public InternationalBrokeragePage port_clickOnTransfer() throws InterruptedException {
//        utils.tapByLocation(driver, 351, 398);
        driver.element().verifyThat(port_transferBtn).exists().perform();
        driver.element().click(port_transferBtn);
        ReportManager.LogResult("micPass", "Click on Transfer", "Clicked Successfully");
        return this;
    }


    @Step("Select ARB Accounts")
    public InternationalBrokeragePage selectARBAccounts() {
        driver.element().verifyThat(arb_Option).exists().perform();
        driver.element().click(arb_Option);
        driver.element().verifyThat(arbAccount).exists().perform();
        driver.element().click(arbAccount);
        ReportManager.LogResult("micPass", "Select ARB Accounts", "Selected Successfully");
        return this;
    }

    @Step("Select ARC Accounts")
    public InternationalBrokeragePage selectARCAccounts() {
        driver.element().verifyThat(arcAccount).exists().perform();
        driver.element().click(arcAccount);
        ReportManager.LogResult("micPass", "Select ARB Accounts", "Selected Successfully");
        return this;
    }

    @Step("Select Saudi Market Portfolios")
    public InternationalBrokeragePage selectLBPortfolios() {
        driver.element().verifyThat(LBPortfolio).exists().perform();
        driver.element().click(LBPortfolio);
        driver.element().verifyThat(LBPortfolio_Option).exists().perform();
        driver.element().click(LBPortfolio_Option);
        ReportManager.LogResult("micPass", "Select Saudi Market Portfolios", "Selected Successfully");
        return this;
    }

    @Step("Select ARC Accounts")
    public InternationalBrokeragePage selectARCAccount() {
        driver.element().verifyThat(arcAccount).exists().perform();
        driver.element().click(arcAccount);
        driver.element().verifyThat(arcAccountlist1).exists().perform();
        driver.element().click(arcAccountlist1);
        ReportManager.LogResult("micPass", "Select ARB Accounts", "Selected Successfully");
        return this;
    }

    @Step("Select Saudi Market Portfolios")
    public InternationalBrokeragePage selectIBPortfolios() {
        driver.element().verifyThat(IBPortfolio).exists().perform();
        driver.element().click(IBPortfolio);
        driver.element().verifyThat(IBPortfolio_FOption).exists().perform();
        driver.element().click(IBPortfolio_FOption);
        ReportManager.LogResult("micPass", "Select Saudi Market Portfolios", "Selected Successfully");
        return this;
    }

    @Step("Select Saudi Market Portfolios")
    public InternationalBrokeragePage selectIB_Int() {
        driver.element().verifyThat(Int_arcAccount).exists().perform();
        driver.element().click(Int_arcAccount);
        ReportManager.LogResult("micPass", "Select Arc Account", "Arc Account Selected Successfully");
        return this;
    }

    @Step("Select ARB Accounts")
    public InternationalBrokeragePage selectARBAccount() {
        driver.element().verifyThat(arb_Option).exists().perform();
        driver.element().click(arb_Option);
        driver.element().verifyThat(arbAccount).exists().perform();
        driver.element().click(arbAccount);
        ReportManager.LogResult("micPass", "Select ARB Accounts", "Selected Successfully");
        return this;
    }

    @Step("Select Saudi Market Portfolios")
    public InternationalBrokeragePage selectARB_Sm() {
        driver.element().verifyThat(Int_arcAccount).exists().perform();
        driver.element().click(Int_arcAccount);
        ReportManager.LogResult("micPass", "Select Arc Account", "Arc Account Selected Successfully");
        return this;
    }



    @Step("Enter the Amount")
    public InternationalBrokeragePage enterCashAmount(String amount) {
        driver.element().verifyThat(cashAmount).exists().perform();
        driver.element().typeAppend(cashAmount, amount);
        ReportManager.LogResult("micPass", "Click on Add Cash", "Clicked Successfully");
        return this;
    }

    @Step("Close Native Keyboard")
    public InternationalBrokeragePage closeNativeKeyboard() {
        driver.touch().tap(doneKey);
        ReportManager.LogResult("micPass", "Close Native Keyboard", "closed Successfully");
        return this;
    }

    @Step("Click on Transfer Cash BTN")
    public InternationalBrokeragePage clickOnTransferCash() {
        driver.element().verifyThat(transferCash_BTN).exists().perform();
        driver.touch().tap(transferCash_BTN);
        ReportManager.LogResult("micPass", "Click on Transfer Cash BTN", "Clicked Successfully");
        return this;
    }

    @Step("Click on Confirm BTN")
    public InternationalBrokeragePage clickOnConfirm() {
        driver.element().verifyThat(confirm_BTN).exists().perform();
        driver.touch().tap(confirm_BTN);
        ReportManager.LogResult("micPass", "Click on Confirm BTN", "Clicked Successfully");
        return this;
    }

    @Step("Validate Success Message")
    public InternationalBrokeragePage validateSuccessMSG(String ExpectedMSG) {
        driver.element().assertThat(successMSG).exists().perform();
        driver.element().assertThat(successMSG).text().contains(ExpectedMSG);
        ReportManager.LogResult("micPass", "Validate Success Message", "Validated Successfully");
        return this;
    }

    @Step("Click On Done")
    public InternationalBrokeragePage clickOnDone() {
        driver.element().verifyThat(done_BTN).exists().perform();
        driver.element().click(done_BTN);
        ReportManager.LogResult("micPass", "Click On Done", "Validated Successfully");
        return this;
    }

    @Step("Click On Switch Transfer Mark")
    public InternationalBrokeragePage clickOnSwitchTransferMark() {
        driver.element().verifyThat(switchTransferMark).exists().perform();
        driver.element().click(switchTransferMark);
        ReportManager.LogResult("micPass", "Click On Switch Transfer Mark", "Clicked Successfully");
        return this;
    }

    @Step("Verify saudi Portfolio Page visible")
    public InternationalBrokeragePage verifysaudiPortfolioPage(){
        driver.element().verifyThat(saudiPortfolio).exists().perform();
        driver.element().verifyThat(livemarket).exists().perform();
        driver.element().verifyThat(nomuc).exists().perform();
        ReportManager.LogResult("micPass", "Saudi Portfolio Page visible", "Saudi Portfolio Page Verfied Successfully");
        return this;
    }


}
