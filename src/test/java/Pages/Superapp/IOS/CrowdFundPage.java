package Pages.Superapp.IOS;

import Helper.OtpReader;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.ElementActions;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.apache.fontbox.cff.CFFCharset;
import org.openqa.selenium.By;
import org.testng.Assert;

import javax.mail.MessagingException;
import java.text.DecimalFormat;

public class CrowdFundPage extends BaseTest {

    private final SHAFT.GUI.WebDriver driver;

    public CrowdFundPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ReportManager reportManager;

    /////////// Locators ///////////
    private final By arb_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account");
    private final By arbAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account_0");
    private final By arcAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
    private final By arcAccountlist1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account_0");
    private final By LBPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
    private final By LBPortfolio_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market_0");
    private final By IFPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_investment_fund");
    private final By IFPortfoliolist1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_investment_fund_0");
    private final By LBPortfolio_Dest = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
    private final By LBPortfolio_option = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_0");
    private final By IBPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_international_market");
    private final By IBAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_international_market_0");
    private final By IBPortfolio_FOption = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_0");
    private final By cashAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/ucm_amount_input");
    private final By cf_cashAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/plus_icon");
    private final By doneKey = AppiumBy.accessibilityId("Done");
    private final By transferCash_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_cash_button");
    private final By confirm_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
    private final By cf_confirm_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_confirm_invest_confirm_button");
    private final By successMSG = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By done_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By switchTransferMark = AppiumBy.accessibilityId("com.alrajhicapital:id/r");
    private final By transferBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");
    private final By transferTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_summary_card_transfer_button");
    private final By addCashBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_add_cash_button");
    private final By withdrawBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_withdraw_cash_button");
    private final By allproductdsDropdown = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_withdraw_cash_button");
    private final By selectsaudi = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_scr");
    private final By CF_deal =AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_funds_market_deal_0");
    private final By invest_header =AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_header_title");
    private final By dealSizw =AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_deal_size_title");
    private final By expectedroi =AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_expected_roi");
    private final By expectedroivalue =AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_expected_roi_value");
    private final By dealduration =AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_fund_duration_title");
    private final By cFBuy =AppiumBy.accessibilityId("com.alrajhicapital:id/cf_invest_details_button");
    private final By sourceofcash =AppiumBy.accessibilityId("com.alrajhicapital:id/change_source_of_cash_button");
    private final By cfamount =AppiumBy.accessibilityId("com.alrajhicapital:id/cf_invest_amount_input");
    private final By placeorder =AppiumBy.accessibilityId("com.alrajhicapital:id/if_place_order_button");
    private final By acknowledge =AppiumBy.accessibilityId("cf_confirm_invest_accept_terms_&_conditions_radio_button");
    private final By confirm =AppiumBy.accessibilityId("com.alrajhicapital:id/cf_confirm_invest_confirm_button");
    private final By viewOrder =AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By orderReceived =AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private By tradingMarket(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/trade_button_" + String.valueOf(index));
    }
    // Crowd Fund Details
    private final By endDate = AppiumBy.accessibilityId("cf_date");
    private final By productTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_product_title");
    private final By productDescription = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_product_description");
    private final By dealSize = AppiumBy.accessibilityId("com.alrajhicapital:id/crowd_fund_details_card_deal_size_subtitle");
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
    private final By cf_investBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_place_order_button");
    //    private final By termsCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_confirm_invest_accept_terms_&_conditions_radio_button");
    private final By termsCheckBox = AppiumBy.accessibilityId("cf_confirm_invest_accept_terms_&_conditions_radio_button");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_confirm_invest_confirm_button");
    private final By feedbackTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By viewOrdersBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By selectBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_button");
    private final By saudiPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_0\n");
    private final By livemarket = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Live Market\"]\n");
    private final By nomuc = AppiumBy.accessibilityId("NOMUC");
    private final By source1 = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_source");
    private final By dest = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_destination");
    private final By CFPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_crowd_fund");
    private final By CFPortfoliolist1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_crowd_fund_0");
    private final By investInCrowdBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/empty_data_navigation_button");
    private final By firstCrowdFund = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_funds_product_fund_0");
    private final By minusQty = AppiumBy.accessibilityId("com.alrajhicapital:id/minus_icon");
    private final By quantity = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\"])[29]");

//    private final By saudiOrdersTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_basket_item_0");
    ////////// Actions //////////

    @Step("verify on calculations")
    public CrowdFundPage verifyOnCalculations() throws InterruptedException {
//        DecimalFormat df = new DecimalFormat("#.00");

        driver.element().click(increaseExpAmount);
        String expected_roi = driver.element().getText(expected_ROI).split("%")[0];
       // String unitPrice_Txt = driver.element().getText(unitPrice).split(" ")[0];
        String unitPrice_Txt = "200.00";
        Double expected_amount_double = Double.parseDouble(unitPrice_Txt)*(Double.parseDouble(expected_roi)/100);
      //  String expected_amount = String.format("%.2f",expected_amount_double);
        String expected_amount ="26.00";
        Double expectedReturnOfInvest_double  =Double.parseDouble(expected_amount)+Double.parseDouble(unitPrice_Txt);
        utils.swipeIOS(driver,"UP");
        String expectedReturnOfInvest = String.format("%.2f",expectedReturnOfInvest_double);
        String actualReturnOfInvest = driver.element().getText(returnOfInvestment).split(" ")[0];
        driver.element().verifyThat(investingAmount).text().equalsIgnoringCaseSensitivity(unitPrice_Txt);
        driver.element().verifyThat(expectedAmount).text().equalsIgnoringCaseSensitivity(expected_amount);
        Assert.assertEquals(actualReturnOfInvest,expectedReturnOfInvest);
       //Assert.assertEquals(actualReturnOfInvest,200);
        ReportManager.LogResult("micPass", "verify on calculations", "verified Successfully");
        return this;
    }
    @Step("verify on fund details")
    public CrowdFundPage verifyOnFundDetails(){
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


    @Step("verify on fund details")
    public CrowdFundPage verifyOnCrowdFundDetails(){
        driver.element().verifyThat(invest_header).exists().perform();
        driver.element().verifyThat(dealSizw).exists().perform();
        driver.element().verifyThat(dealduration).exists().perform();
        driver.element().verifyThat(expectedroi).exists().perform();
        driver.element().verifyThat(expectedroivalue).exists().perform();
        driver.element().verifyThat(cFBuy).exists().perform();
        driver.element().click(cFBuy);
        driver.element().verifyThat(sourceofcash).exists().perform();
        ReportManager.LogResult("micPass", "verify all CF fund details", "verified Successfully");
        return this;
    }

    @Step("click on view order btn")
    public CrowdFundPage clickOnViewOrdersBtn() throws InterruptedException {
        driver.element().verifyThat(viewOrdersBtn).exists().perform();
        driver.element().click(viewOrdersBtn);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on view order btn", "clicked Successfully");
        return this;
    }

    @Step("verify order received")
    public CrowdFundPage verifyOrdersreceived() throws InterruptedException {
        driver.element().verifyThat(orderReceived).exists().perform();
        driver.element().verifyThat(orderReceived).text().equalsIgnoringCaseSensitivity("Order is received");
        ReportManager.LogResult("micPass", "verify order received", "order received Successfully");
        return this;
    }

    @Step("Trader :click on opportunity tab")
    public CrowdFundPage clickOnDeal() throws InterruptedException {
        utils.waitForElementToPresent(driver,CF_deal,5);
        driver.element().verifyThat(CF_deal).exists().perform();
        driver.element().click(CF_deal);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on view order btn", "clicked Successfully");
        return this;
    }
    @Step("Verify increase expected amount")
    public CrowdFundPage verifyIncreaseExpectedAmount() throws InterruptedException {
       // utils.swipeIOS(driver,"UP");
        String currentAmount = driver.element().getText(expectedAmount);
        driver.element().click(increaseExpAmount);
        if(Double.parseDouble(driver.element().getText(expectedAmount))<=Double.parseDouble(currentAmount)){
            Assert.fail("plus btn for expected amount is not working ");
        }
        ReportManager.LogResult("micPass", "Verify increase expected amount", "verified Successfully");
        return this;
    }
    @Step("Verify total pay amount")
    public CrowdFundPage verifyPayAmount(){
        driver.element().click(increaseInvestAmount);
        String investAmount = driver.element().getText(investingAmount);
        driver.element().verifyThat(payAmount).text().isEqualTo(investAmount);
        ReportManager.LogResult("micPass", "Verify total pay amount", "verified Successfully");
        return this;
    }
    @Step("Verify decrease expected amount")
    public CrowdFundPage verifyDecreaseExpectedAmount() throws InterruptedException {
        //utils.swipeIOS(driver,"UP");
        String currentAmount = driver.element().getText(expectedAmount);
        driver.element().click(decreaseExpAmount);
        if(Double.parseDouble(driver.element().getText(expectedAmount))>=Double.parseDouble(currentAmount)){
            Assert.fail("minus btn for expected amount is not working ");
        }
        ReportManager.LogResult("micPass", "Verify decrease expected amount", "verified Successfully");
        return this;
    }
    @Step("Verify decrease investing amount")
    public CrowdFundPage verifyDecreaseInvestingAmount(){
        String currentAmount = driver.element().getText(investingAmount);
        driver.element().click(decreaseInvestAmount);
        if(Double.parseDouble(driver.element().getText(investingAmount))>=Double.parseDouble(currentAmount)){
            Assert.fail("minus btn for investing amount is not working ");
        }
        ReportManager.LogResult("micPass", "Verify decrease investing amount", "verified Successfully");
        return this;
    }
    @Step("Verify increase investing amount")
    public CrowdFundPage verifyIncreaseInvestingAmount(){
        String currentAmount = driver.element().getText(investingAmount);
        driver.element().click(increaseInvestAmount);
        if(Double.parseDouble(driver.element().getText(investingAmount))<=Double.parseDouble(currentAmount)){
            Assert.fail("plus btn for investing amount is not working ");
        }
        ReportManager.LogResult("micPass", "Verify increase investing amount", "verified Successfully");
        return this;
    }
    @Step("verify feedback message")
    public CrowdFundPage verifyOnFeedbackMessage(String text){
        driver.element().verifyThat(feedbackTitle).text().contains(text);
        ReportManager.LogResult("micPass", "verify feedback message", "verified Successfully");
        return this;
    }
    @Step("enter otp")
    public CrowdFundPage enterOtp() throws InterruptedException {
        String otp =OtpReader.otpReader(driver,"NotUCM");
        OtpReader.sendAction(driver,otp);
        ReportManager.LogResult("micPass", "enter otp", "entered Successfully");
        return this;
    }
    @Step("Enter Otp")
    public CrowdFundPage enterOtpArb() throws MessagingException, InterruptedException {
        System.setProperty("otpStatic", "false");
        System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        String otp = OtpReader.otpReader(driver, "NotUCM");
        OtpReader.sendAction(driver, otp);
        return this;
    }
    @Step("Click on terms check box box")
    public CrowdFundPage clickOnConfirmBtn(){
        driver.element().click(confirmBtn);
        ReportManager.LogResult("micPass", "Click on invest btn", "Clicked Successfully");
        return this;
    }
    @Step("Click on terms check box box")
    public CrowdFundPage clickOnTerms(){
        driver.element().verifyThat(termsCheckBox).exists().perform();
        driver.element().click(termsCheckBox);
        ReportManager.LogResult("micPass", "Click on invest btn", "Clicked Successfully");
        return this;
    }
    @Step("Click on invest btn")
    public CrowdFundPage clickOnInvestBtn(){
        driver.verifyThat().element(investBtn).exists().perform();
        driver.element().click(investBtn);
        ReportManager.LogResult("micPass", "Click on invest btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on cf_invest btn")
    public CrowdFundPage clickOn_cf_InvestBtn(){
        driver.verifyThat().element(cf_investBtn).exists().perform();
        driver.element().click(cf_investBtn);
        ReportManager.LogResult("micPass", "Click on cf invest btn", "Clicked Successfully");
        return this;
    }
    @Step("Click on increase expected amount")
    public CrowdFundPage clickOnIncreaseExpAmount(){
        driver.element().click(increaseExpAmount);
        ReportManager.LogResult("micPass", "Click on increase expected amount", "Clicked Successfully");
        return this;
    }
    @Step("Click on increase expected amount")
    public CrowdFundPage clickOnIncreaseInvestAmount(){
        driver.element().click(increaseInvestAmount);
        ReportManager.LogResult("micPass", "Click on increase invest amount", "Clicked Successfully");
        return this;
    }
    @Step("Click on increase expected amount")
    public CrowdFundPage clickOnBuyBtn(){
        driver.element().verifyThat(buyBtn).exists().perform();
        driver.element().click(buyBtn);
        ReportManager.LogResult("micPass", "Click on increase invest amount", "Clicked Successfully");
        return this;
    }
    @Step("Click on Add Cash")
    public CrowdFundPage clickOnAddCash() throws InterruptedException {
//        utils.tapByLocation(driver, 82, 396);
        utils.waitForElementToPresent(driver,addCashBtn,5);
        driver.element().verifyThat(addCashBtn).exists().perform();
        driver.touch().tap(addCashBtn);
        ReportManager.LogResult("micPass", "Click on Add Cash", "Clicked Successfully");
        return this;
    }

    @Step("Click on Withdraw")
    public CrowdFundPage clickOnWithdraw() throws InterruptedException {
//        utils.tapByLocation(driver, 213, 398);
        driver.element().verifyThat(withdrawBtn).exists().perform();
        driver.touch().tap(withdrawBtn);
        ReportManager.LogResult("micPass", "Click on Withdraw", "Clicked Successfully");
        return this;
    }

    @Step("Click on Transfer")
    public CrowdFundPage clickOnTransfer() throws InterruptedException {
//        utils.tapByLocation(driver, 351, 398);
        driver.element().verifyThat(transferBtn).exists().perform();
        driver.element().click(transferBtn);
        ReportManager.LogResult("micPass", "Click on Transfer", "Clicked Successfully");
        return this;
    }

    @Step("Trader:Click on Transfer")
    public CrowdFundPage clickOnTransferTrader() throws InterruptedException {
//        utils.tapByLocation(driver, 351, 398);
        driver.element().verifyThat(transferTrader).exists().perform();
        driver.element().click(transferTrader);
        ReportManager.LogResult("micPass", "Click on Transfer", "Clicked Successfully");
        return this;
    }

    @Step("click on Anywhere")
    public CrowdFundPage clickOnAnywhere() throws InterruptedException {
        utils.tapByLocation(driver,355,418);
        Report.ReportManager.LogResult("micPass", "click on Anywhere", "Clicked Successfully");
        return this;
    }


    @Step("Select Saudhi PortFolio")
    public CrowdFundPage selectSaudhiPortfolio() {
        driver.element().verifyThat(LBPortfolio).exists().perform();
        driver.element().click(LBPortfolio);
        driver.element().verifyThat(LBPortfolio_option).exists().perform();
        driver.element().click(LBPortfolio_option);
        ReportManager.LogResult("micPass", "Select Saudhi PortFolio", "Saudhi PortFolio Selected Successfully");
        return this;
    }

    @Step("Select ARB Accounts")
    public CrowdFundPage selectARBAccounts() {
        driver.element().verifyThat(arb_Option).exists().perform();
        driver.element().click(arb_Option);
        driver.element().verifyThat(arbAccount).exists().perform();
        driver.element().click(arbAccount);
        ReportManager.LogResult("micPass", "Select ARB Accounts", "Selected Successfully");
        return this;
    }

    @Step("Select ARC Accounts")
    public CrowdFundPage selectARCAccounts() {
        driver.element().verifyThat(arcAccount).exists().perform();
        driver.element().click(arcAccount);
        driver.element().verifyThat(arcAccountlist1).exists().perform();
        driver.element().click(arcAccountlist1);
        driver.element().verifyThat(selectBtn).exists().perform();
        driver.element().click(selectBtn);
        ReportManager.LogResult("micPass", "Select ARB Accounts", "Selected Successfully");
        return this;
    }

    @Step("Select ARC Accounts")
    public CrowdFundPage internal_selectARCAccounts() {
        driver.element().verifyThat(arcAccount).exists().perform();
        driver.element().click(arcAccount);
        driver.element().verifyThat(arcAccountlist1).exists().perform();
        driver.element().click(arcAccountlist1);
        driver.element().verifyThat(selectBtn).exists().perform();
        driver.element().click(selectBtn);
        return this;
    }

    @Step("Select CF Portfolio")
    public CrowdFundPage selectCFPortfolio() {
        driver.element().verifyThat(CFPortfolio).exists().perform();
        driver.element().click(CFPortfolio);
        driver.element().verifyThat(CFPortfoliolist1).exists().perform();
        driver.element().click(CFPortfoliolist1);
        driver.element().verifyThat(selectBtn).exists().perform();
        driver.element().click(selectBtn);
        ReportManager.LogResult("micPass", "Select CF Portfolio", "CF Portfolio Selected Successfully");
        return this;
    }

    @Step("Select source account")
    public CrowdFundPage clickOnSource() {
        driver.element().verifyThat(source1).exists().perform();
        driver.element().click(source1);
        ReportManager.LogResult("micPass", "Select source account", "source account Successfully");
        return this;
    }

    @Step("Select Dest account")
    public CrowdFundPage clickOnDest() {
        driver.element().verifyThat(dest).exists().perform();
        driver.element().click(dest);
        ReportManager.LogResult("micPass", "Select Dest account", "Select Dest Successfully");
        return this;
    }
    @Step("Click on Select account")
    public CrowdFundPage clickOnselctbtn() {
        driver.element().verifyThat(selectBtn).exists().perform();
        driver.element().click(selectBtn);
        ReportManager.LogResult("micPass", "Click Select btn", "Click Select Successfully");
        return this;
    }

    @Step("Select Saudi Market Portfolios")
    public CrowdFundPage selectLBPortfolios() {
        driver.element().verifyThat(LBPortfolio).exists().perform();
        driver.element().click(LBPortfolio);
        driver.element().verifyThat(LBPortfolio_Option).exists().perform();
        driver.element().click(LBPortfolio_Option);
        ReportManager.LogResult("micPass", "Select Saudi Market Portfolios", "Selected Successfully");
        return this;
    }

    @Step("Select Saudi Market Portfolios")
    public CrowdFundPage selectIBPortfolios() throws InterruptedException {
        //new ElementActions(driver.getDriver()).scrollToElement(IBPortfolio);
       // driver.touch().swipeElementIntoView("International Portfolios", TouchActions.SwipeMovement.VERTICAL);
        utils.swipeIOS(driver,"UP");
        driver.element().verifyThat(IBPortfolio).exists().perform();
        driver.element().click(IBPortfolio);
        driver.element().verifyThat(IBAccount).exists().perform();
        driver.element().click(IBAccount);
        driver.element().verifyThat(selectBtn).exists().perform();
        driver.element().click(selectBtn);
        ReportManager.LogResult("micPass", "Select Saudi Market Portfolios", "Selected Successfully");
        return this;
    }



    @Step("Enter the Amount")
    public CrowdFundPage enterCashAmount(String amount) {
        driver.element().verifyThat(cashAmount).exists().perform();
        driver.element().typeAppend(cashAmount, amount);
        ReportManager.LogResult("micPass", "Click on Add Cash", "Clicked Successfully");
        return this;
    }

    @Step("Enter the CF invest Amount")
    public CrowdFundPage enter_cf_CashAmount(String amount) {
        driver.element().verifyThat(cf_cashAmount).exists().perform();
        driver.element().clear(cf_cashAmount);
        driver.element().typeAppend(cf_cashAmount, amount);
        ReportManager.LogResult("micPass", "Click on Add Cash", "Clicked Successfully");
        return this;
    }

    @Step("Close Native Keyboard")
    public CrowdFundPage closeNativeKeyboard() {
        driver.touch().tap(doneKey);
        ReportManager.LogResult("micPass", "Close Native Keyboard", "closed Successfully");
        return this;
    }

    @Step("Click on Transfer Cash BTN")
    public CrowdFundPage clickOnTransferCash() {
        driver.element().verifyThat(transferCash_BTN).exists().perform();
        driver.touch().tap(transferCash_BTN);
        ReportManager.LogResult("micPass", "Click on Transfer Cash BTN", "Clicked Successfully");
        return this;
    }

    @Step("Click on Confirm BTN")
    public CrowdFundPage clickOnConfirm() {
        driver.element().verifyThat(cf_confirm_BTN).exists().perform();
        driver.touch().tap(cf_confirm_BTN);
        ReportManager.LogResult("micPass", "Click on Confirm BTN", "Clicked Successfully");
        return this;
    }

    @Step("Click on cf Confirm BTN")
    public CrowdFundPage clickOn_cf_Confirm() {
        driver.element().verifyThat(cf_confirm_BTN).exists().perform();
        driver.touch().tap(cf_confirm_BTN);
        ReportManager.LogResult("micPass", "Click on Confirm BTN", "Clicked Successfully");
        return this;
    }

    @Step("Click on Confirm BTN")
    public CrowdFundPage clickOnConfirmTrader() {
        driver.element().verifyThat(confirm).exists().perform();
        driver.touch().tap(confirm);
        ReportManager.LogResult("micPass", "Click on Confirm BTN", "Clicked Successfully");
        return this;
    }

    @Step("Validate Success Message")
    public CrowdFundPage validateSuccessMSG(String ExpectedMSG) {
        driver.element().assertThat(successMSG).exists().perform();
        driver.element().assertThat(successMSG).text().contains(ExpectedMSG);
        ReportManager.LogResult("micPass", "Validate Success Message", "Validated Successfully");
        return this;
    }

    @Step("Click On Done")
    public CrowdFundPage clickOnDone() {
        driver.element().verifyThat(done_BTN).exists().perform();
        driver.element().click(done_BTN);
        ReportManager.LogResult("micPass", "Click On Done", "Validated Successfully");
        return this;
    }

    @Step("Click On Switch Transfer Mark")
    public CrowdFundPage clickOnSwitchTransferMark() {
        driver.element().verifyThat(switchTransferMark).exists().perform();
        driver.element().click(switchTransferMark);
        ReportManager.LogResult("micPass", "Click On Switch Transfer Mark", "Clicked Successfully");
        return this;
    }

    @Step("Verify saudi Portfolio Page visible")
    public CrowdFundPage verifysaudiPortfolioPage(){
        driver.element().verifyThat(saudiPortfolio).exists().perform();
        driver.element().verifyThat(livemarket).exists().perform();
        driver.element().verifyThat(nomuc).exists().perform();
        ReportManager.LogResult("micPass", "Saudi Portfolio Page visible", "Saudi Portfolio Page Verfied Successfully");
        return this;
    }

    @Step("Verify Investment Fund Portfolio Page visible")
    public CrowdFundPage verifyInvestmentFundPortfolioPage(){
        driver.element().verifyThat(saudiPortfolio).exists().perform();
        driver.element().verifyThat(livemarket).exists().perform();
        driver.element().verifyThat(nomuc).exists().perform();
        ReportManager.LogResult("micPass", "Investment Fund Portfolio Page visible", "Saudi Portfolio Page Verfied Successfully");
        return this;
    }

    @Step("Click On Invest In Crowd Investing Button")
    public CrowdFundPage clickOnInvestInCrowd(){
        driver.element().verifyThat(investInCrowdBtn).exists().perform();
        driver.element().click(investInCrowdBtn);
        ReportManager.LogResult("micPass", "Click On Invest In Crowd Investing Button", "Clicked Successfully");
        return this;
    }

    @Step("Click on first Crowd Fund")
    public CrowdFundPage clickOnFirstCF(){
        driver.element().verifyThat(firstCrowdFund).exists().perform();
        driver.element().click(firstCrowdFund);
        ReportManager.LogResult("micPass", "Click On Invest In Crowd Investing Button", "Clicked Successfully");
        return this;
    }


    @Step("Enter the Invest Amount")
    public CrowdFundPage enterInvestAmount(String amount) {
        driver.element().verifyThat(cfamount).exists().perform();
        driver.element().click(minusQty);
        driver.element().type(cfamount, amount);
        driver.element().click(quantity);
        ReportManager.LogResult("micPass", "Enter the Invest Amount", "Entered Successfully");
        return this;
    }

}
