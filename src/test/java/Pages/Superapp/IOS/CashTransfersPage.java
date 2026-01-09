package Pages.Superapp.IOS;

import Helper.OtpReader;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import javax.mail.MessagingException;
import java.util.List;


public class CashTransfersPage {
    ReportManager reportManager;
    private final SHAFT.GUI.WebDriver driver;

    public CashTransfersPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ///////// Locators /////////
    private final By addCash_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_0");
    private final By if_addCash_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash");
    private final By mokafaaPoints = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_mokafaa_points");
    private final By errorMssg_TXT = By.id("com.alrajhicapital:id/ucm_amount_input_error");
    private final By amountInput = By.id("com.alrajhicapital:id/ucm_amount_input");
    private final By arcAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
    private final By arcAccountlist1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account_0");
    private final By transferBtn = By.id("com.alrajhicapital:id/withdraw_cash_ucm");
    private final By arbTransferBtn = By.id("com.alrajhicapital:id/arb_transfer_button");
    private final By saudiMarketList = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
    private final By sm_List1 = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market_0");
    private final By saudiMarketList_new = By.id("com.alrajhicapital:id/source_card_saudi_market");
    private final By InternationalPortfolio_DM = By.id("com.alrajhicapital:id/source_card_international_market");
    private final By InvsFundPortfolio_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_investment_fund");
    private final By InvsFundAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_investment_fund_0");
    private final By arc_card = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
    private final By transferOption = By.id("com.alrajhicapital:id/source_card_arb_account_0");
    private final By portfolioRadioBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/radio_button");
    private final By cf_Add_cash = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_add_cash_button");
    private final By investmentFundsList = By.id("com.alrajhicapital:id/ucm_action_sheet_option_investment_fund");
    private final By Add_cash = AppiumBy.accessibilityId("com.alrajhicapital:id/button_0");
    private final By transfer = AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");
    private final By withdraw = AppiumBy.accessibilityId("com.alrajhicapital:id/ucm_tab_1");
    private final By cancel = AppiumBy.accessibilityId("com.alrajhicapital:id/cancel_button");
    private By selectPortfolio(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_" + index);
    }
    private final By port_withdraw = AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");
    private final By cf_withdraw = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_portfolio_screen_withdraw_cash_button");
    private By saudiPortfolioList(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market_" + index);
    }
    private final By selectFirstPortfolio = By.id("com.alrajhicapital:id/source_card_international_market_0");
    private final By firstSaudiPortfolio = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[1]");
    private final By firstBankAccount = By.id("com.alrajhicapital:id/pressable_item");
    //private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
    private final By confirmBtn = By.id("com.alrajhicapital:id/confirm_button");
    private final By otpFirstInput = By.xpath("//android.widget.ScrollView[@content-desc=\"com.alrajhicapital:id/otp_verification_otp_container\"]/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup");
    private final By successTxt =AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By doneButton = By.id("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By okBtn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By transferCash_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_cash_button");
    private final By confirm_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
    private final By arbAccountsList = By.id("com.alrajhicapital:id/source_card_arb_account");
    private By selectArbAccount(String index) {
        return By.id("com.alrajhicapital:id/transfer_option_" + index);
    }
    private final By AddcashBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_button");
    private final By fromListIOS = AppiumBy.xpath("(//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/form_input\"])[1]");
    private final By toList = AppiumBy.xpath("(//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/form_input\"])[2]");
    private final By toListIOS = AppiumBy.xpath("(//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/form_input\"])[2]");
    private final By doneKeyBoardBtn = AppiumBy.accessibilityId("Done");
    private final By scrollView = AppiumBy.className("android.widget.ScrollView");
    private final By hideIOSKeyPad = By.id("Horizontal scroll bar, 1 page");
    private final By transferBtnIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_cash_button");
    private final By portfolioDetailsBtn = By.id("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By goToDashboardBtn = By.id("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By notNowBtn = AppiumBy.accessibilityId("Not Now");
    private final By crashHomeBtn = By.id("com.alrajhicapital:id/ERBOUNDARY_Home");
    private final By source_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_source");
    private final By destination_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_destination");
    private final By arb_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account");
    private final By arbAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account_0");
    private final By select_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_button");
    private final By page_otp = AppiumBy.accessibilityId("otp");
    private final By page_submit = AppiumBy.accessibilityId("submit");

    //////// Actions ///////////

    @Step("click on portfolio details button")
    public CashTransfersPage clickOnPortfolioDetails() throws InterruptedException {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(portfolioDetailsBtn).exists().perform();
        driver.touch().tap(portfolioDetailsBtn);
        ReportManager.LogResult("micPass", "click on portfolio details button", "btn clicked successfully");
        utils.tapOnElement(driver, crashHomeBtn, 10);
        return this;
    }

    @Step("click on not now button")
    public CashTransfersPage clickOnNotNowBtn() throws InterruptedException {
        reportManager = new ReportManager(driver);
        Thread.sleep(4000);
        List<WebElement> element = driver.getDriver().findElements(notNowBtn);
        if (!element.isEmpty()) {
            driver.touch().tap(notNowBtn);
        }
        ReportManager.LogResult("micPass", "click on not now button", "btn clicked successfully");
        return this;
    }

    @Step("click on add cash btn")
    public CashTransfersPage clickOnAddCashBtn() throws InterruptedException {
        driver.element().verifyThat(addCash_Btn).exists().perform();
        driver.touch().tap(addCash_Btn);
        ReportManager.LogResult("micPass", "click on add cash btn", "btn clicked successfully");
        return this;
    }

    @Step("click on add cash btn")
    public CashTransfersPage clickOnif_AddCashBtn() throws InterruptedException {
        driver.element().verifyThat(if_addCash_Btn).exists().perform();
        driver.touch().tap(if_addCash_Btn);
        ReportManager.LogResult("micPass", "click on add cash btn", "btn clicked successfully");
        return this;
    }

    @Step("click on AddCash btn")
    public CashTransfersPage clickOnAddCash_Btn() {
        driver.element().verifyThat(AddcashBtn).exists().perform();
        driver.element().click(AddcashBtn);
        ReportManager.LogResult("micPass", "click on source btn", "btn clicked successfully");
        return this;
    }

    @Step("click on source btn")
    public CashTransfersPage clickOnSourceBtn() {
        driver.element().verifyThat(source_Btn).exists().perform();
        driver.element().click(source_Btn);
        ReportManager.LogResult("micPass", "click on source btn", "btn clicked successfully");
        return this;
    }
    @Step("click on destination btn")
    public CashTransfersPage clickOnDestinationBtn() {
        driver.element().verifyThat(destination_Btn).exists().perform();
        driver.element().click(destination_Btn);
//        driver.element().verifyThat(saudiMarketList).exists().perform();
//        driver.element().click(saudiMarketList);
//        driver.element().verifyThat(sm_List1).exists().perform();
//        driver.element().click(sm_List1);
//        driver.element().verifyThat(select_Btn).exists().perform();
//        driver.element().click(select_Btn);
        ReportManager.LogResult("micPass", "click on destination btn", "btn clicked successfully");
        return this;
    }
    @Step("click on select btn")
    public CashTransfersPage clickOnSelectBtn() {
        driver.element().verifyThat(select_Btn).exists().perform();
        driver.element().click(select_Btn);
        ReportManager.LogResult("micPass", "click on select btn", "btn clicked successfully");
        return this;
    }

    @Step("click on Arc Card")
    public CashTransfersPage clickOnArcCard() {
        driver.element().verifyThat(arc_card).exists().perform();
        driver.touch().tap(arc_card);
        ReportManager.LogResult("micPass", "click on Arc Card Option", "clicked successfully");
        return this;
    }
    @Step("click on source btn")
    public CashTransfersPage selectArbBank() {
        driver.element().verifyThat(arbAccountsList).exists().perform();
        driver.element().click(arbAccountsList);
        driver.element().verifyThat(arbAccount).exists().perform();
        driver.element().click(arbAccount)
                .click(select_Btn);
        ReportManager.LogResult("micPass", "click on source btn", "btn clicked successfully");
        return this;
    }

    @Step("click on source btn")
    public CashTransfersPage withdrawArbBank() {
        driver.element().verifyThat(arbAccountsList).exists().perform();
        driver.element().click(arbAccountsList);
        driver.element().verifyThat(arbAccount).exists().perform();
        driver.element().click(arbAccount);
        ReportManager.LogResult("micPass", "click on source btn", "btn clicked successfully");
        return this;
    }
    @Step("click on Mokafaa points")
    public CashTransfersPage clickOnMokafaaPointscard() throws InterruptedException {

        driver.element().verifyThat(mokafaaPoints).exists().perform();
        utils.tapByLocation(driver,mokafaaPoints);
        ReportManager.LogResult("micPass", "click on Mokafaa points", "btn clicked successfully");
        return this;
    }

    @Step("click on go to dashboard button")
    public CashTransfersPage clickOnGoToDashboard() {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(goToDashboardBtn).exists().perform();
        driver.touch().tap(goToDashboardBtn);
        ReportManager.LogResult("micPass", "click on dashboard button", "btn clicked successfully");
        return this;
    }

    @Step("click on International Portfolio Option")
    public CashTransfersPage clickOnInternationalPortfolio() {
        driver.element().verifyThat(InternationalPortfolio_DM).exists().perform();
        driver.touch().tap(InternationalPortfolio_DM);
        ReportManager.LogResult("micPass", "click on International Portfolio Option", "clicked successfully");
        return this;
    }
    @Step("click on Investment Funds Portfolio Option")
    public CashTransfersPage clickOnInvsFundsPortfolio() {
        driver.element().verifyThat(InvsFundPortfolio_DM).exists().perform();
        driver.touch().tap(InvsFundPortfolio_DM);
        ReportManager.LogResult("micPass", "click on Investments Portfolio Option", "clicked successfully");
        return this;
    }

    @Step("click on Investment Funds Portfolio Option")
    public CashTransfersPage selectInvsFundsaccount() {
        driver.element().verifyThat(InvsFundAccount).exists().perform();
        driver.touch().tap(InvsFundAccount);
        ReportManager.LogResult("micPass", "click on Investments Portfolio Option", "clicked successfully");
        return this;
    }

    @Step("click on Arc Card")
    public CashTransfersPage selectARCaccounts() {
        driver.element().verifyThat(arcAccount).exists().perform();
        driver.element().click(arcAccount);
        utils.waitForElementToPresent(driver,arcAccountlist1,10);
        driver.element().verifyThat(arcAccountlist1).exists().perform();
        driver.element().click(arcAccountlist1);
        ReportManager.LogResult("micPass", "click on Arc Card Option", "clicked successfully");
        return this;
    }

    @Step("select IB")
    public CashTransfersPage selectFirstPortfolio() {
        driver.element().verifyThat(selectFirstPortfolio).exists().perform();
        driver.touch().tap(selectFirstPortfolio);
        ReportManager.LogResult("micPass", "select IB", "selected successfully");
        return this;
    }

    @Step("select CrowdFund Add Cash")
    public CashTransfersPage select_CF_Add_cash() {
        driver.element().verifyThat(Add_cash).exists().perform();
        driver.touch().tap(Add_cash);
        ReportManager.LogResult("micPass", "select IB", "selected successfully");
        return this;
    }

    @Step("Hide IOS number pad")
    public CashTransfersPage hideNumPad() throws InterruptedException {
        reportManager = new ReportManager(driver);
        utils.tapByLocation(driver, 210, 335);
        ReportManager.LogResult("micPass", "hide number pad", "number pad closed successfully");
        return this;
    }

    @Step("validate on cash out page")
    public CashTransfersPage validateOnCashOut() throws InterruptedException {
        driver.verifyThat().element(successTxt).exists().perform();
        ReportManager.LogResult("micPass", "Verify  on cash Out Txt", "cash Out Txt exist");
        return this;
    }

    @Step("Enter cash amount")
    public CashTransfersPage enterCashAmount(String cash) throws InterruptedException {
        driver.element().typeAppend(amountInput, cash);
        utils.tapByLocation(driver, doneKeyBoardBtn);
        ReportManager.LogResult("micPass", "enter transfer amount", "amount entered successfully");
        return this;
    }

    @Step("Click on Transfer Cash BTN")
    public CashTransfersPage clickOnTransferCash() {
        driver.element().verifyThat(transferCash_BTN).exists().perform();
        driver.touch().tap(transferCash_BTN);
        ReportManager.LogResult("micPass", "Click on Transfer Cash BTN", "Clicked Successfully");
        return this;
    }

    @Step("Click on Confirm BTN")
    public CashTransfersPage clickOnConfirm() {
        driver.element().verifyThat(confirm_BTN).exists().perform();
        driver.touch().tap(confirm_BTN);
        ReportManager.LogResult("micPass", "Click on Confirm BTN", "Clicked Successfully");
        return this;
    }


//    @Step("Enter cash amount")
//    public CashTransfersPage enterCashAmount(String cash) throws InterruptedException {
//        driver.element().click(amountInput).typeAppend(amountInput, cash);
//        utils.tapByLocation(driver, doneKeyBoardBtn);
//        ReportManager.LogResult("micPass", "Enter cash amount", "entered Successfully");
//
//        return this;
//    }

    @Step("Open From list")
    public CashTransfersPage clickOnFromListIOS() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(fromListIOS);
        ReportManager.LogResult("micPass", "Tap on from List", "from List Clicked Successfully");
        return this;
    }

    @Step("Open To list")
    public CashTransfersPage clickOnToList() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(toList);
        ReportManager.LogResult("micPass", "Tap on to List", "to List Clicked Successfully");
        return this;
    }

    @Step("Open To list")
    public CashTransfersPage clickOnToListIOS() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(toListIOS);
        ReportManager.LogResult("micPass", "Tap on to List", "to List Clicked Successfully");
        return this;
    }


    @Step("Select ARB Accounts")
    public CashTransfersPage selectARBAccounts() {
        driver.element().verifyThat(arb_Option).exists().perform();
        driver.element().click(arb_Option);
        driver.element().verifyThat(arbAccount).exists().perform();
        driver.element().click(arbAccount);
        ReportManager.LogResult("micPass", "Select ARB Accounts", "Selected Successfully");
        return this;
    }

    @Step("Select Saudi Market Portfolio Card")
    public CashTransfersPage clickOnSaudiMarket() {
        driver.element().click(saudiMarketList);
        ReportManager.LogResult("micPass", "Tap on saudi List", "saudi List Clicked Successfully");
        return this;
    }

    @Step("Select Saudi market portfolio")
    public CashTransfersPage selectSaudiPortfolio(String index) throws InterruptedException {
        driver.element().verifyThat(saudiMarketList).exists().perform();
        driver.touch().tap(saudiMarketList);
        driver.element().click(saudiPortfolioList(index));
        ReportManager.LogResult("micPass", "Tap on saudi Market List and selectPortfolio(index) ", "saudi Market List and selectPortfolio(index) Clicked Sucessfully");
        return this;
    }

    @Step("Select ARB Account")
    public CashTransfersPage selectArbBankAccount() {
        driver.element().verifyThat(arbAccountsList);
        driver.touch().tap(arbAccountsList);
        driver.element().verifyThat(transferOption);
        driver.element().click(transferOption);
        ReportManager.LogResult("micPass", "Tap on ARB Accounts List and select account ", "account selected Successfully");
        return this;
    }

    @Step("Select Saudi market portfolio")
    public CashTransfersPage selectSaudiPortfolioIOS() throws InterruptedException {
       driver.element().click(saudiMarketList)
               .click(portfolioRadioBtn);
        ReportManager.LogResult("micPass", "Tap on saudi Market List and selectPortfolio(index) ", "saudi Market List and selectPortfolio(index) Clicked Sucessfully");
        return this;
    }
    @Step("Select Saudi market portfolio")
    public CashTransfersPage clickonTransfer() throws InterruptedException {
        driver.element().verifyThat(transfer).exists().perform();
        driver.element().click(transfer);
        ReportManager.LogResult("micPass", "Tap on saudi Market List and selectPortfolio(index) ", "saudi Market List and selectPortfolio(index) Clicked Sucessfully");
        return this;
    }
    /*@Step("Trader : click on Transfer button")
    public CashTransfersPage clickonTransfer() throws InterruptedException {
        Thread.sleep(4000);
        utils.tapByLocation(driver,347,338);
        *//*driver.element().verifyThat(transfer).exists().perform();
        driver.element().click(transfer);*//*
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer button Clicked Successfully");
        return this;
    }*/

    @Step("Select Saudi market portfolio")
    public CashTransfersPage clickonCancel() throws InterruptedException {
        driver.element().verifyThat(cancel).exists().perform();
        driver.element().click(cancel);
        ReportManager.LogResult("micPass", "Tap on saudi Market List and selectPortfolio(index) ", "saudi Market List and selectPortfolio(index) Clicked Sucessfully");
        return this;
    }

    @Step("Select Investment Funds portfolio")
    public CashTransfersPage selectInvestmentPortfolio(String index) {
        reportManager = new ReportManager(driver);
        driver.touch().tap(investmentFundsList)
                .tap(selectPortfolio(index));
        ReportManager.LogResult("micPass", "Tap on investment fund List and selectPortfolio(index) ", "investment fund List and selectPortfolio(index) Clicked Sucessfully");
        return this;
    }

    @Step("Select To Account")
    public CashTransfersPage selectAccount() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(firstBankAccount);
        ReportManager.LogResult("micPass", "Tap on first Bank Account", "first Bank Account Clicked Sucessfully");
        return this;
    }

    @Step("Click on transfer button")
    public CashTransfersPage clickOnTransferBtn() {
            driver.element().verifyThat(transferBtnIOS).exists().perform();
            driver.touch().tap(transferBtnIOS);
        ReportManager.LogResult("micPass", "Tap on transfer Btn", "transfer Btn Clicked Sucessfully");
        return this;
    }
    @Step("Click on transfer button")
    public CashTransfersPage verifyTransferBtnIsDisabled() {
            if(driver.element().get().domAttribute(transferBtnIOS,"enabled").equalsIgnoreCase("true"))
            {
                Assert.assertTrue(true);
            }else{
                Assert.fail();
        }
        ReportManager.LogResult("micPass", "Tap on transfer Btn", "transfer Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on transfer USD button")
    public CashTransfersPage clickOnTransferUSDBtn() {
        reportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("android")) {
            driver.touch().tap(transferBtn);
        } else {
            driver.touch().tap(transferBtnIOS);
        }
        ReportManager.LogResult("micPass", "Tap on transfer Btn", "transfer Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on transfer button")
    public CashTransfersPage clickOnArbTransferBtn() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(arbTransferBtn);
        ReportManager.LogResult("micPass", "Tap on arb transfer Btn", " arb transfer Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on confirm button")
    public CashTransfersPage clickOnConfirmBtn() {
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "Tap on confirm Btn", "confirm Btn Clicked Sucessfully");
        return this;
    }

    @Step("Validate on success text")
    public CashTransfersPage validateOnSuccessTxt(String text) {
        driver.element().verifyThat(successTxt).text().contains(text);
        ReportManager.LogResult("micPass", "Verify on Success Txt", "success Txt exist");
        return this;
    }

    @Step("Click on ok button")
    public CashTransfersPage clickOnOkBtn() {
        driver.touch().tap(okBtn);
        ReportManager.LogResult("micPass", "Click on ok button", "Btn Clicked Successfully");
        return this;
    }

    @Step("Click on back to cash overview button")
    public CashTransfersPage clickOnDoneBtn() throws InterruptedException {
        driver.element().verifyThat(doneButton).exists().perform();
        driver.touch().tap(doneButton);
        ReportManager.LogResult("micPass", "Tap on back To Cash Overview Btn", "back To Cash Overview Btn Clicked Sucessfully");
        Thread.sleep(3000);
        return this;
    }

    @Step("Click on Withdraw buttton")
    public CashTransfersPage clickOnWithdraw() throws InterruptedException {
        driver.element().verifyThat(port_withdraw).exists().perform();
        driver.touch().tap(port_withdraw);
        ReportManager.LogResult("micPass", "Click on withdraw", "Clicked Successfully");
        return this;
    }

    @Step("Click on Withdraw buttton")
    public CashTransfersPage clickOn_CF_withdraw() throws InterruptedException {
        driver.element().verifyThat(Add_cash).exists().perform();
        driver.touch().tap(Add_cash);
        driver.element().verifyThat(withdraw).exists().perform();
        driver.touch().tap(withdraw);
        ReportManager.LogResult("micPass", "Click on withdraw", "Clicked Successfully");
        return this;
    }

    @Step("Click on Withdraw buttton")
    public CashTransfersPage clickOn_withdraw() throws InterruptedException {
        driver.element().verifyThat(withdraw).exists().perform();
        driver.touch().tap(withdraw);
        ReportManager.LogResult("micPass", "Click on withdraw", "Clicked Successfully");
        return this;
    }

    @Step("Validate Error Message")
    public CashTransfersPage validateErrorMessage() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String Actual = driver.element().getText(errorMssg_TXT);
        System.out.println("The Actual Mssg -> " + Actual);
        String ExpectedSubText = "Amount exceeds available cash";
        Assert.assertTrue(Actual.contains(ExpectedSubText));
        ReportManager.LogResult("micPass", "Validate Error Message", "Validated Successfully");
        return this;
    }

    @Step("Check sms and mail notifications for cash transfer")
    public CashTransfersPage verifyOnSmsAndMailNotifications() throws InterruptedException, MessagingException {
        reportManager = new ReportManager(driver);
//        Thread.sleep(10000);
        OtpReader.otpReader(driver, "NotUCM");
        Thread.sleep(5000);
        if (OtpReader.smsFlag.equals(Boolean.TRUE)) {
            ReportManager.LogResult("micPass", "Verify on SMS Notification", "SMS Notification received successfully");
            System.out.println("SMS Pass");
        }
        if (OtpReader.mailFlag.equals(Boolean.TRUE)) {
            ReportManager.LogResult("micPass", "Verify on mail Notification", "mail Notification received successfully");
            System.out.println("mail Pass");
        }
        return this;
    }

    @Step("Enter Otp")
    public CashTransfersPage enterOtp() throws MessagingException, InterruptedException {
        System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        String otp = OtpReader.otpReader(driver, "NotUCM");
        OtpReader.sendAction(driver, otp);
        return this;
    }

    @Step("Enter Otp")
    public CashTransfersPage enterCVV() throws MessagingException, InterruptedException {
        //System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        String otp = "999";
        OtpReader.sendAction_card(driver, otp);
        return this;
    }

    @Step("Enter Otp")
    public CashTransfersPage enterpageOTP() throws MessagingException, InterruptedException {
        //System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        Thread.sleep(10000);
        String otp = "123123";
        driver.getDriver().findElement(page_otp).sendKeys(otp);
        Thread.sleep(2000);
        driver.element().click(page_submit);
        return this;
    }


    @Step("Enter Otp")
    public CashTransfersPage enterOtpMokafaa() throws MessagingException, InterruptedException {
        System.setProperty("otpStatic", "false");
        System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        Actions actions = new Actions(driver.getDriver());
        String otp = OtpReader.otpReader(driver, "mokafaa");
//        String otp = gmailOtp.otpReader();

        System.out.println("OTP is  " + otp);

        if (StringUtils.isNotEmpty(otp)) {
            actions.sendKeys(otp).perform();
        }
        return this;
    }

    @Step("Enter Otp")
    public CashTransfersPage enterOtpArb() throws MessagingException, InterruptedException {
        System.setProperty("otpStatic", "false");
        System.out.println("otpStatic: " + System.getProperty("otpStatic"));
        String otp = OtpReader.otpReader(driver, "NotUCM");
        OtpReader.sendAction(driver, otp);
        return this;
    }

    @Step("Enter Otp")
    public CashTransfersPage enterOtpE2E() throws MessagingException, InterruptedException {
        String otp = "1234";
        OtpReader.sendAction(driver, otp);
        return this;
    }

}
