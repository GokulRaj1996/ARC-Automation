package Pages.Superapp.Android;

import Helper.OtpReader;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.apache.poi.ss.formula.atp.Switch;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import javax.mail.MessagingException;
import java.time.Duration;
import java.util.List;
import java.util.Random;

import static Tests.BaseTest.otpStatic;


public class CashTransfersPage {
    private SHAFT.GUI.WebDriver driver;

    public CashTransfersPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ///////// Locators /////////
    private final By cashOutTxt = By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Cash Out\"]");
    private final By amountInput = By.id("com.alrajhicapital:id/ucm_amount_input");
    private final By amountInputIOS = AppiumBy.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/ucm_amount_input\"]");
    private final By transferBtn = By.id("com.alrajhicapital:id/withdraw_cash_ucm");
    private final By arbTransferBtn = By.id("com.alrajhicapital:id/transfer_cash_button");
    private final By saudiMarketList = By.id("com.alrajhicapital:id/source_card_saudi_market");
    private final By saudiMarketList_new = By.id("com.alrajhicapital:id/source_card_saudi_market");
    private final By investmentFundsList = By.id("com.alrajhicapital:id/ucm_action_sheet_option_investment_fund");
    private final By Add_cash = By.xpath("//android.widget.TextView[@text='Add Cash']");
    private final By Withdraw = By.xpath("//android.widget.TextView[@text='Withdraw']");
    private final By Transfer = By.xpath("//android.widget.TextView[@text='Transfer']");
    private final By TransferCash = By.id("com.alrajhicapital:id/transfer_cash_button");
    private final By Invest_withdraw = By.id("com.alrajhicapital:id/button_1");
    private final By selectARB = By.id("com.alrajhicapital:id/transfer_option_0");

    private By selectPortfolio1(String index) {
        return By.id("com.alrajhicapital:id/transfer_option_" + index);
    }

    private final By selectFirstPortfolio = By.id("com.alrajhicapital:id/transfer_option_0");
    private final By firstSaudiPortfolio = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[1]");
    private final By firstBankAccount = AppiumBy.accessibilityId("com.alrajhicapital:id/pressable_item");
    //private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
    private final By confirmBtn = By.id("com.alrajhicapital:id/confirm_button");
    private final By otpFirstInput = By.xpath("//android.widget.ScrollView[@content-desc=\"com.alrajhicapital:id/otp_verification_otp_container\"]/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup");
    private final By successTxt = By.id("com.alrajhicapital:id/title_text");
    private final By doneButton = By.id("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By AddCash = By.id("com.alrajhicapital:id/add_cash");
    private final By arbAccountsList = AppiumBy.id("com.alrajhicapital:id/source_card_arb_account");

    private By selectArbAccount(String index) {
        return By.id("com.alrajhicapital:id/transfer_option_" + index);
    }

    private By selectSRCArbAccount(String index) {
        return By.id("com.alrajhicapital:id/source_card_arb_account_" + index);
    }

    private final By fromListIOS = AppiumBy.xpath("(//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/form_input\"])[1]");
    private final By toList = AppiumBy.xpath("(//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/form_input\"])[2]");
    private final By toListIOS = AppiumBy.xpath("(//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/form_input\"])[2]");
    private final By doneKeyBoardBtn = AppiumBy.accessibilityId("Done");
    private final By scrollView = AppiumBy.className("android.widget.ScrollView");
    private final By hideIOSKeyPad = AppiumBy.accessibilityId("Horizontal scroll bar, 1 page");
    private final By transferBtnIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_cash_button");
    private final By portfolioDetailsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By goToDashboardBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By notNowBtn = AppiumBy.accessibilityId("Not Now");
    private final By avail_cash = By.xpath("//android.widget.ViewText[@Text='Available Cash']");
    private final By fromARBaccount = By.id("com.alrajhicapital:id/transfer_option_0");
    private final By ToARCaccount = By.id("com.alrajhicapital:id/source_card_arc_account");

    ////////////////////////////////////

    // public static final By withDrawBTN=By.id("com.alrajhicapital:id/button_1");
    public static final By withDrawBTN = By.xpath("//android.widget.TextView[@text='Withdraw']");
    // public static final By AddCashBTN=By.id("com.alrajhicapital:id/button_0");
    public static final By AddCashBTN = By.xpath("//android.widget.TextView[@text='Add Cash']");
    // public static final By IntTransfer=By.id("com.alrajhicapital:id/button_2");
    public static final By IntTransfer = By.xpath("//android.widget.TextView[@text='Transfer']");
    public static final By withDrawBTNPFD = By.id("com.alrajhicapital:id/withdraw_button");
    public static final By AddCashBTNPFD = By.id("com.alrajhicapital:id/add_cash_button");
    public static final By IntTransferPFD = By.id("com.alrajhicapital:id/transfer_button");

    public static final By selectSRCARC = By.id("com.alrajhicapital:id/source_card_arc_account");
    public static final By selectSRCARB = By.id("com.alrajhicapital:id/source_card_arb_account");
    public static final By selectSRCLB = By.id("com.alrajhicapital:id/source_card_saudi_market");
    public static final By selectSRCAM = By.id("com.alrajhicapital:id/source_card_investment_fund");
    public static final By selectSRCIB = By.id("com.alrajhicapital:id/source_card_international_market");
    public static final By selectPortfolio = By.id("com.alrajhicapital:id/transfer_option_0");
    public static final By DescBeneficiaries = By.id("com.alrajhicapital:id/source_card_beneficiary_account");
    public static final By DescARBAccounts = By.id("com.alrajhicapital:id/source_card_arb_account");
    public static final By amountInputField = By.id("com.alrajhicapital:id/ucm_amount_input");
    public static final By withDrawCashBTN = By.id("com.alrajhicapital:id/withdraw_cash_ucm");
    public static final By transferCashBTN = By.id("com.alrajhicapital:id/transfer_cash_button");
    public static final By scrollH = By.xpath("(//android.widget.HorizontalScrollView)[1]");
    public static final By scrollV = By.xpath("(//android.widget.ScrollView)[1]");

    public static final By selectBenfARB = By.xpath("//android.widget.TextView[@text='ARB']");
    public static final By confconfirmBTN = By.id("com.alrajhicapital:id/confirm_button");
    public static final By successMessage = By.id("com.alrajhicapital:id/title_text");
    public static final By doneBTN = By.xpath("//android.widget.TextView[@text='Done']");
    public static final By okBTN = By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By gotoDashboard = By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By scroller = By.xpath("//android.widget.ScrollView");
    public static final By currency = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='");
    public static final By selectSRCCrowd = By.id("com.alrajhicapital:id/source_card_crowd_fund");

    public static final By addCashSource = By.id("com.alrajhicapital:id/add_cash_source");
    public static final By selectSRCARBAccounts = By.xpath("//android.widget.TextView[@text='ARB Accounts']");

    public static final By selectButton = By.id("com.alrajhicapital:id/select_button");
    //public static final By curr=By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='"+IBCurrency+"']");
    public static final By addCashDestination = By.id("com.alrajhicapital:id/add_cash_destination");
    public static final By cF_InternalTransferBtn = By.id("com.alrajhicapital:id/cf_portfolio_screen_transfer_cash_button");
    private static final By cashSRCARBAccount1 = By.id("com.alrajhicapital:id/source_card_arb_account_0");
    private static final By cashSRCARCAccount1 = By.id("com.alrajhicapital:id/source_card_arc_account_0");

    private static final By cashSRCCrowdAccount0 = By.id("com.alrajhicapital:id/source_card_crowd_fund_0");
private static final By cashSRCInternationalMarket0=By.id("com.alrajhicapital:id/source_card_international_market_0");
   private static final By sourceCardSaudiMarket0=By.id("com.alrajhicapital:id/source_card_saudi_market_0");
private static final By sourceCardInvestmentCard1=By.id("com.alrajhicapital:id/source_card_investment_fund_1");
    private By selectMarket(String market) {
        return By.id("com.alrajhicapital:id/" + market + "_pill");
    }

    private By selectPortfolio(String portfolio) {
        return By.id("com.alrajhicapital:id/home_" + portfolio + "_portfolio_card_0");
    }

    private By selectDesc(String Descname) {
        return By.xpath("//android.widget.TextView[@text='" + Descname + "']");
    }

    private By successMessage(String CardType) {
        return By.xpath("//android.widget.TextView[@text='Your " + CardType + " Card has been added successfully']");
    }

    private By iBGetCurrencyLocater(String IBCurrency) {
        return By.xpath("(//android.widget.TextView[contains(@text,'" + IBCurrency + "')])[1]");
        //return By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/transfer_option_"+IBCurrency+"']");

    }

    private By iBGetCurrencyLocatertoClick(String IBCurrency) {
        return By.xpath("(//android.widget.TextView[contains(@text,'" + IBCurrency + "')])[1]");
        //return By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='"+IBCurrency+"']");
    }

    public By SRCARBAccountsSelections(String index) {
        return By.id("com.alrajhicapital:id/source_card_arb_account_" + index);
    }


    //////// Actions ///////////

    @Step("click on portfolio details button")
    public CashTransfersPage clickOnPortfolioDetails() {
        driver.element().verifyThat(portfolioDetailsBtn).exists().perform();
        driver.touch().tap(portfolioDetailsBtn);
        Report.ReportManager.LogResult("micPass", "click on portfolio details button", "btn clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on not now button")
    public CashTransfersPage clickOnNotNowBtn() throws InterruptedException {
        Thread.sleep(4000);
        List<WebElement> element = driver.getDriver().findElements(notNowBtn);
        if (!element.isEmpty()) {
            driver.touch().tap(notNowBtn);
        }
        Report.ReportManager.LogResult("micPass", "click on not now button", "btn clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on go to dashboard button")
    public CashTransfersPage clickOnGoToDashboard() {
        driver.element().verifyThat(goToDashboardBtn).exists().perform();
        driver.touch().tap(goToDashboardBtn);
        Report.ReportManager.LogResult("micPass", "click on dashboard button", "btn clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Hide IOS number pad")
    public CashTransfersPage hideNumPad() throws InterruptedException {
        utils.tapByLocation(driver, 210, 335);
        Report.ReportManager.LogResult("micPass", "hide number pad", "number pad closed successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("validate on cash out page")
    public CashTransfersPage validateOnCashOut() throws InterruptedException {
        //Thread.sleep(3000);
        utils.waitForElementToPresent(driver, successTxt, 5);
        driver.verifyThat().element(successTxt).exists().perform();
        Report.ReportManager.LogResult("micPass", "Verify  on cash Out Txt", "cash Out Txt exist");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter cash amount")
    public CashTransfersPage enterCashAmountIOS(String cash) throws InterruptedException {
        driver.element().typeAppend(amountInputIOS, cash);
        utils.tapByLocation(driver, 130, 290);
        Report.ReportManager.LogResult("micPass", "enter transfer amount", "amount entered successfully");
        return this;
    }

    @Step("Enter cash amount")
    public CashTransfersPage enterCashAmount(String cash) {
        driver.element().typeAppend(amountInput, cash);
        driver.touch().hideNativeKeyboard();
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Open From list")
    public CashTransfersPage clickOnFromListIOS() {
        driver.touch().tap(fromListIOS);
        ReportManager.LogResult("micPass", "Tap on from List", "from List Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Open To list")
    public CashTransfersPage clickOnToList() {
        driver.touch().tap(toList);
        ReportManager.LogResult("micPass", "Tap on to List", "to List Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Open To list")
    public CashTransfersPage clickOnToListIOS() {
        driver.touch().tap(toListIOS);
        ReportManager.LogResult("micPass", "Tap on to List", "to List Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select Saudi Market Portfolio Card")
    public CashTransfersPage selectSaudiMarketCard() {
        driver.touch().tap(saudiMarketList_new);
        ReportManager.LogResult("micPass", "Tap on saudi List", "saudi List Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select Saudi market portfolio")
    public CashTransfersPage selectSaudiPortfolio(String index) throws InterruptedException {

        driver.touch().tap(saudiMarketList);
        driver.element().click(selectFirstPortfolio);
        ReportManager.LogResult("micPass", "Tap on saudi Market List and selectPortfolio(index) ", "saudi Market List and selectPortfolio(index) Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select ARB Account")
    public CashTransfersPage selectArbBankAccount(String index) {
        driver.touch().tap(arbAccountsList)
                .tap(selectSRCArbAccount(index));
        ReportManager.LogResult("micPass", "Tap on ARB Accounts List and select account ", "account selected Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select Investment Funds portfolio")
    public CashTransfersPage selectInvestmentPortfolio(String index) {
        driver.element().performTouchAction().swipeElementIntoView(scrollView, avail_cash, TouchActions.SwipeDirection.DOWN);

        driver.touch().tap(investmentFundsList)
                .tap(selectPortfolio1(index));
        ReportManager.LogResult("micPass", "Tap on investment fund List and selectPortfolio(index) ", "investment fund List and selectPortfolio(index) Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public CashTransfersPage clickselectARB() {
        driver.element().click(selectARB);
        ReportManager.LogResult("micPass", "click on Transfer account", " Transfer account Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select To Account")
    public CashTransfersPage selectAccount() {
        driver.touch().tap(firstBankAccount);
        ReportManager.LogResult("micPass", "Tap on first Bank Account", "first Bank Account Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select To Account")
    public CashTransfersPage fromARBAccount() {
        driver.touch().tap(fromARBaccount);
        ReportManager.LogResult("micPass", "Tap on first Bank Account", "first Bank Account Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select To Account")
    public CashTransfersPage ToARCAccount() {
        driver.touch().tap(ToARCaccount);
        ReportManager.LogResult("micPass", "Tap on ARC Account", "ARC Account Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select To Account")
    public CashTransfersPage TransferCash() {
        driver.touch().tap(TransferCash);
        ReportManager.LogResult("micPass", "Tap on Transfer Cash", "Transfer Cash Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on transfer button")
    public CashTransfersPage clickOnTransferBtn() {
        if (BaseTest.device.equalsIgnoreCase("android")) {
            driver.touch().tap(transferBtn);
        } else {
            driver.touch().tap(transferBtnIOS);
        }
        ReportManager.LogResult("micPass", "Tap on transfer Btn", "transfer Btn Clicked Sucessfully");
//        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on transfer button")
    public CashTransfersPage clickOnTransfer(String TransactionType) {
        switch (TransactionType) {
            case "WithDraw": {
                driver.element().click(withDrawCashBTN);
                ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked Successfully");
                break;
            }
            case "AddCash":
            case "InternalTransfer": {
                driver.element().click(transferCashBTN);
                ReportManager.LogResult("micPass", "Click on Transfer Cash Button", "Transfer Cash Button Clicked Successfully");
                break;
            }
            default:
                ReportManager.LogResult("micFail", "Verify the UCM Transaction", TransactionType + " is Invalid Transaction");
        }
        return this;
    }

    @Step("Click on transfer USD button")
    public CashTransfersPage clickOnTransferUSDBtn() {
        if (BaseTest.device.equalsIgnoreCase("android")) {
            driver.touch().tap(transferBtn);
        } else {
            driver.touch().tap(transferBtnIOS);
        }
        ReportManager.LogResult("micPass", "Tap on transfer Btn", "transfer Btn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on transfer button")
    public CashTransfersPage clickOnArbTransferBtn() {
        driver.touch().tap(arbTransferBtn);
        ReportManager.LogResult("micPass", "Tap on arb transfer Btn", " arb transfer Btn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on confirm button")
    public CashTransfersPage clickOnConfirmBtn() {
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "Tap on confirm Btn", "confirm Btn Clicked Sucessfully");
//        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on confirm button")
    public CashTransfersPage clickOnAddCash() {
        driver.touch().tap(AddCash);
        ReportManager.LogResult("micPass", "Tap on AddCash Btn", "Add cash Btn Clicked Sucessfully");
//        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Validate on success text")
    public CashTransfersPage validateOnSuccessTxt(String text) {
        driver.verifyThat().element(successTxt).text().contains(text);
        ReportManager.LogResult("micPass", "Verify  on Success Txt", "success Txt exist");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on back to cash overview button")
    public CashTransfersPage clickOnDoneBtn() throws InterruptedException {
        driver.element().verifyThat(doneButton).exists().perform();
        driver.touch().tap(doneButton);
        ReportManager.LogResult("micPass", "Tap on back To Cash Overview Btn", "back To Cash Overview Btn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Check sms and mail notifications for cash transfer")
    public CashTransfersPage verifyOnSmsAndMailNotifications() throws InterruptedException, MessagingException {
//        Thread.sleep(10000);
        OtpReader.otpReader(driver, "NotUCM");
        Thread.sleep(5000);
        if (OtpReader.smsFlag.equals(Boolean.TRUE)) {
            Report.ReportManager.LogResult("micPass", "Verify on SMS Notification", "SMS Notification received successfully");
            System.out.println("SMS Pass");
        }
        if (OtpReader.mailFlag.equals(Boolean.TRUE)) {
            Report.ReportManager.LogResult("micPass", "Verify on mail Notification", "mail Notification received successfully");
            System.out.println("mail Pass");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter Otp")
    public CashTransfersPage enterOtp() throws MessagingException, InterruptedException {

        String OTP = OtpReader.otpReader(driver, "NotUCM");
        OtpReader.sendAction(driver, OTP);
        Thread.sleep(5000);
        return this;
    }

    @Step("verify Addcash")
    public CashTransfersPage verify_Addcash() {
        if (driver.element().isElementDisplayed(Add_cash)) {
            Report.ReportManager.LogResult("micPass", "Verify Addcash", "Addcash is displayed successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "Verify Addcash", "Addcash is not displayed");
        }
        return this;
    }

    @Step("verify Withdraw")
    public CashTransfersPage verify_withdraw() {
        if (driver.element().isElementDisplayed(Withdraw)) {
            Report.ReportManager.LogResult("micPass", "Verify Withdraw", "Withdraw is displayed successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "Verify Withdraw", "Withdraw is not displayed");
        }
        return this;
    }

    @Step("verify Transfer")
    public CashTransfersPage verify_Transfer() {
        if (driver.element().isElementDisplayed(Transfer)) {
            Report.ReportManager.LogResult("micPass", "Verify Transfer", "Transfer is displayed successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "Verify Transfer", "Transfer is not displayed");
        }
        return this;
    }

    @Step("click on Invest Withdraw")
    public CashTransfersPage clickonInvestwithdraw() {
        utils.waitForElementToPresent(driver, Invest_withdraw, 20);
        if (driver.element().isElementDisplayed(Invest_withdraw)) {
            driver.element().click(Invest_withdraw);
            Report.ReportManager.LogResult("micPass", "click on Withdraw", "Withdraw is click successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "click on Withdraw", "Withdraw is not Existed");
        }
        return this;
    }


    public void CF_Tranactions(String SourceScreen, String TransactionType, String Source, String Destination, String Descname, String OTP, String IBCurrency) {

        try {

            Random rand = new Random();
            int RN = rand.nextInt(99) + 100;
            Thread.sleep(5000);

            if (SourceScreen.equalsIgnoreCase("SuperAppDashboard")) {

                switch (TransactionType) {
                    case "WithDraw": {
                        driver.element().click(withDrawBTN);
                        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
                        break;
                    }
                    case "AddCash": {
                        utils.waitForElementToPresent(driver, AddCashBTN, 30);
                        driver.element().click(AddCashBTN);
                        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
                        break;
                    }
                    case "InternalTransfer": {
                        driver.element().click(IntTransfer);
                        ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
                                "Internal Transfer Button Clicked");
                        break;
                    }
                    default:
                        ReportManager.LogResult("micFail", "Verify the UCM Transaction",
                                TransactionType + " is Invalid Transaction");
                }
                clickOnADDCashSource();
                switch (Source) {
                    case "ARC": {
                        driver.element().click(selectSRCARC);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "CrowdFund": {
                        driver.element().click(selectSRCCrowd);
                        utils.MoveToByCoordinates(driver,543,1860,572,961);
                        driver.element().click(cashSRCCrowdAccount0);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "ARB": {
                        driver.element().click(selectSRCARB);
                        driver.element().click(cashSRCARBAccount1);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "ARB Account is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "LB": {
                        driver.element().click(selectSRCLB);
                        driver.element().click(sourceCardSaudiMarket0);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "Saudi market is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "AM": {
                        driver.element().click(selectSRCAM);
                        driver.element().click(sourceCardInvestmentCard1);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "Investment Fund is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "IB": {
                        //driver.element().touch().swipeElementIntoView("International Portfolios");
                        // Thread.sleep(2000);
                        driver.element().click(selectSRCIB);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "International Portfolios is Selected as " + TransactionType + " Source");

                        if (IBCurrency.equalsIgnoreCase("KWD") || IBCurrency.equalsIgnoreCase("BHD")
                                || IBCurrency.equalsIgnoreCase("GBP") || IBCurrency.equalsIgnoreCase("EUR")) {
                            utils.MoveToByCoordinates(driver, 501, 1860, 508, 960);
                            driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
                            driver.touch().swipeElementIntoView(IBCurrency);
                            Thread.sleep(5000);
                            String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
                            System.out.println(Locatertext);
                            driver.element().touch().swipeElementIntoView(Locatertext);
                            driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));

                        } else if (IBCurrency.equalsIgnoreCase("EUR")) {
                            utils.MoveToByCoordinates(driver, 501, 1833, 508, 1790);

                        } else if (IBCurrency.equalsIgnoreCase("QAR")) {
                            //utils.MoveToByCoordinates(driver,501, 1833,508, 1750);
                            driver.element().click(By.id("com.alrajhicapital:id/transfer_option_3"));

                        } else if (IBCurrency.equalsIgnoreCase("USD")) {
                            new TouchAction((PerformsTouchActions) driver.getDriver())
                                    .tap(PointOption.point(452, 1290)).perform();
                            driver.element().click(By.id("com.alrajhicapital:id/transfer_option_1"));
                        }

                        break;
                    }
                    default:
                        new TouchAction((PerformsTouchActions) driver.getDriver())
                                .tap(PointOption.point(525, 1050)).perform();
                        ReportManager.LogResult("micFail", "Verify the Source to Select",
                                Source + " is Invalid Source to Select");
                }
//||Source.equalsIgnoreCase("IB")
                if (Source.equalsIgnoreCase("LB") || Source.equalsIgnoreCase("AM") || Source.equalsIgnoreCase("ARB") || Source.equalsIgnoreCase("CrowdFund")) {
                    driver.element().click(selectPortfolio);
                    ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                }

            } else if (SourceScreen.equalsIgnoreCase("TradersMode")) {
                System.out.println("Entered into TradersModeScreen");
                switch (TransactionType) {
                    case "WithDraw": {
                        driver.element().click(withDrawBTN);
                        ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked");
                        break;
                    }
                    case "AddCash": {
                        //  driver.element().click(IntTransfer);
                        driver.element().click(AddCashBTN);
                        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
                        break;
                    }
                    case "InternalTransfer": {
                        driver.element().click(IntTransfer);
                        ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
                                "Internal Transfer Button Clicked");
                        break;
                    }
                    default:
                        ReportManager.LogResult("micFail", "Verify the UCM Transaction",
                                TransactionType + " is Invalid Transaction");
                }
                clickOnADDCashSource();
                switch (Source) {
                    case "ARC": {
                        driver.element().click(selectSRCARC);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "CrowdFund": {
                        driver.element().click(selectSRCCrowd);
                        utils.MoveToByCoordinates(driver,543,1860,572,961);
                        driver.element().click(cashSRCCrowdAccount0);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "ARB": {
                        driver.element().click(selectSRCARB);
                        driver.element().click(cashSRCARBAccount1);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "ARB Account is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "LB": {
                        driver.element().click(selectSRCLB);
                        driver.element().click(sourceCardSaudiMarket0);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "Saudi market is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "AM": {
                        driver.element().click(selectSRCAM);
                        driver.element().click(sourceCardInvestmentCard1);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "Investment Fund is Selected as " + TransactionType + " Source");
                        break;
                    }
                    case "IB": {
                        //driver.element().touch().swipeElementIntoView("International Portfolios");
                        // Thread.sleep(2000);
                        driver.element().click(selectSRCIB);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "International Portfolios is Selected as " + TransactionType + " Source");

                        if (IBCurrency.equalsIgnoreCase("KWD") || IBCurrency.equalsIgnoreCase("BHD")
                                || IBCurrency.equalsIgnoreCase("GBP") || IBCurrency.equalsIgnoreCase("EUR")) {
                            utils.MoveToByCoordinates(driver, 501, 1860, 508, 960);
                            driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
                            driver.touch().swipeElementIntoView(IBCurrency);
                            Thread.sleep(5000);
                            String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
                            System.out.println(Locatertext);
                            driver.element().touch().swipeElementIntoView(Locatertext);
                            driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));

                        } else if (IBCurrency.equalsIgnoreCase("EUR")) {
                            utils.MoveToByCoordinates(driver, 501, 1833, 508, 1790);

                        } else if (IBCurrency.equalsIgnoreCase("QAR")) {
                            //utils.MoveToByCoordinates(driver,501, 1833,508, 1750);
                            driver.element().click(By.id("com.alrajhicapital:id/transfer_option_3"));

                        } else if (IBCurrency.equalsIgnoreCase("USD")) {

                            driver.element().click(cashSRCInternationalMarket0);
                        }

                        break;
                    }
                    default:
                        new TouchAction((PerformsTouchActions) driver.getDriver())
                                .tap(PointOption.point(525, 1050)).perform();
                        ReportManager.LogResult("micFail", "Verify the Source to Select",
                                Source + " is Invalid Source to Select");
                }

               /* if (Source.equalsIgnoreCase("LB") || Source.equalsIgnoreCase("AM")) {
                    driver.element().click(selectPortfolio);
                    ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                }*/
                clickOnSelectButton();
                if (SourceScreen.equalsIgnoreCase("SuperAppDashboard") || SourceScreen.equalsIgnoreCase("TradersMode")) {
                    driver.element().typeAppend(amountInputField, Integer.toString(RN));
                    ReportManager.LogResult("micPass", "Enter the " + TransactionType + " Amount", TransactionType + " Amount entered as " + Integer.toString(RN) + " SAR");
                }
                if (SourceScreen.equalsIgnoreCase("TradersMode") || SourceScreen.equalsIgnoreCase("SuperAppDashboard")) {
                    clickOnDestination();
                    // driver.element().touch().swipeElementIntoView(Destination);
                    if (Destination.equalsIgnoreCase("CrowdFund")) {
                        driver.element().touch().swipeElementIntoView("Crowd Investing Portfolio", TouchActions.SwipeMovement.VERTICAL);
                        utils.MoveToByCoordinates(driver, 524, 1831, 562, 875);
                        driver.element().click(selectSRCCrowd);
                        driver.element().click(cashSRCCrowdAccount0);
                        ReportManager.LogResult("micPass", "Select the Destintion", "Saudi market is Selected as " + TransactionType + " TransactionType");
//                        driver.element().click(selectDesc(Descname));
                        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                    } else if (Destination.equalsIgnoreCase("Beneficiaries")) {
                        driver.element().click(DescBeneficiaries);
                        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
                        driver.element().click(selectDesc(Descname));
                        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
                    } else if (Destination.equalsIgnoreCase("ARB Accounts")) {
                        driver.element().click(DescARBAccounts);
                        ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
                        // driver.element().click(selectDesc(Descname));
                        driver.element().click(cashSRCARBAccount1);
                        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
                    } else if (Destination.equalsIgnoreCase("Saudi Market Portfolios")) {
                        driver.element().click(selectSRCLB);
                        ReportManager.LogResult("micPass", "Select the Destintion", "Saudi market is Selected as " + TransactionType + " TransactionType");
                        // driver.element().click(selectPortfolio);
                        //driver.element().clear(selectDesc(Descname));
                        driver.element().click(sourceCardSaudiMarket0);
                        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                    } else if (Destination.equalsIgnoreCase("Investment Funds Portfolios")) {
                        driver.element().touch().swipeElementIntoView(Destination);
                        driver.element().click(selectSRCAM);
                        ReportManager.LogResult("micPass", "Select the Source", "Investment Fund is Selected as " + TransactionType + " TransactionType");
                        driver.element().click(selectPortfolio);
                        ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                    } else if (Destination.equalsIgnoreCase("ARC")) {
                        driver.element().click(ToARCaccount);
                        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
                        driver.element().click(cashSRCARCAccount1);
                        ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
                    } else if (Destination.equalsIgnoreCase("International Portfolios")) {
                        utils.MoveToByCoordinates(driver,543,1860,572,961);
                        driver.element().click(selectSRCIB);
                        ReportManager.LogResult("micPass", "Select the Source", "International Portfolios is Selected as " + TransactionType + " TransactionType");
                        //JavascriptExecutor js = (JavascriptExecutor) driver.getDriver();
                        //js.executeScript("arguments[0].scrollIntoView(true);", driver.getDriver().findElement(iBGetCurrencyLocater(IBCurrency)));
                        if (IBCurrency.equalsIgnoreCase("KWD") || IBCurrency.equalsIgnoreCase("BHD")
                                || IBCurrency.equalsIgnoreCase("GBP") || IBCurrency.equalsIgnoreCase("EUR")) {
                            utils.MoveToByCoordinates(driver, 501, 1833, 508, 1005);
                        } else if (IBCurrency.equalsIgnoreCase("EUR")) {
                            utils.MoveToByCoordinates(driver, 501, 1833, 508, 1790);
                        } else if (IBCurrency.equalsIgnoreCase("QAR")) {
                            utils.MoveToByCoordinates(driver, 501, 1833, 508, 1750);
                        }

                        //driver.element().touch().swipeElementIntoView(curr,SwipeDirection.UP);
                        //xyCoordinates();
                        //driver.element().performTouchAction().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.UP);
                        driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
                        driver.touch().swipeElementIntoView(IBCurrency);
                        Thread.sleep(5000);
                        String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
                        System.out.println(Locatertext);
                        driver.element().touch().swipeElementIntoView(Locatertext);
                        driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
                        ReportManager.LogResult("micPass", "Select the Portfolio", Locatertext + " Postfolio Selected Successfully");
                    }
                }
                clickOnSelectButton();
            }

                if (SourceScreen.equalsIgnoreCase("PortFolioDashboard")) {
                    //driver.element().touch().swipeElementIntoView(scrollH, selectMarket("all"), SwipeDirection.LEFT);
                    // driver.element().click(selectMarket("all"));
                    switch (Source) {
                        case "ARC": {
                            driver.element().click(selectSRCARC);
                            ReportManager.LogResult("micPass", "Select the Source",
                                    "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
                            break;
                        }

                        case "LB": {
                            //driver.element().touch().swipeElementIntoView(scrollH, selectMarket("sm"), SwipeDirection.LEFT);
                            driver.element().click(selectMarket("sm"));
                            ReportManager.LogResult("micPass", "Select the Source",
                                    "Saudi market is Selected as " + TransactionType + " Source");
                            driver.element().click(selectPortfolio("sm"));
                            ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                            break;
                        }
                        case "AM": {
                            //driver.element().touch().swipeElementIntoView(scrollH, selectMarket("if"), SwipeDirection.LEFT);
                           utils.waitForElementToPresent(driver,selectMarket("if"),20);
                            driver.element().click(selectMarket("if"));
                            ReportManager.LogResult("micPass", "Select the Source",
                                    "Investment Fund is Selected as " + TransactionType + " Source");
                            driver.element().click(selectPortfolio("if"));
                            ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                            break;
                        }
                        case "IB": {
                            //driver.element().touch().swipeElementIntoView(scrollH, selectMarket("ib"), SwipeDirection.LEFT);
                            driver.element().click(selectMarket("if"));
                            driver.element().click(selectMarket("ib"));
                            ReportManager.LogResult("micPass", "Select the Source",
                                    "International Portfolios is Selected as " + TransactionType + " Source");
                            driver.element().click(selectPortfolio("ib"));
                            ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                            break;
                        }
                        default:
                            ReportManager.LogResult("micFail", "Verify the Source to Select",
                                    Source + " is Invalid Source to Select");
                    }
                    if (TransactionType.equalsIgnoreCase("AddCash")) {
                        driver.element().click(AddCashBTN);
                        ReportManager.LogResult("micPass", "Click on Add Cash Button", "Add Cash Button Clicked");
                        clickOnADDCashSource();
                        driver.element().click(selectSRCARB);
                        driver.element().click(cashSRCARBAccount1);
                        ReportManager.LogResult("micPass", "Select the Source",
                                "ARB Account is Selected as " + TransactionType + " Source");
                        clickOnSelectButton();

                    } else if (TransactionType.equalsIgnoreCase("InternalTransfer")) {
                        driver.element().click(IntTransfer);
                        ReportManager.LogResult("micPass", "Click on Internal Transfer Button",
                                "Internal Transfer Button Clicked");
                        clickOnDestination();
                        // driver.element().touch().swipeElementIntoView(Destination);
                        if (Destination.equalsIgnoreCase("CrowdFund")) {
                            driver.element().touch().swipeElementIntoView("Crowd Fund Portfolio", TouchActions.SwipeMovement.VERTICAL);
                            driver.element().click(selectSRCCrowd);
                            utils.MoveToByCoordinates(driver, 524, 1831, 562, 875);
                            ReportManager.LogResult("micPass", "Select the Destintion", "Saudi market is Selected as " + TransactionType + " TransactionType");
                            driver.element().click(selectDesc(Descname));
                            ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                        } else if (Destination.equalsIgnoreCase("Beneficiaries")) {
                            driver.element().click(DescBeneficiaries);
                            ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
                            driver.element().click(selectDesc(Descname));
                            ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
                        } else if (Destination.equalsIgnoreCase("ARB Accounts")) {
                            utils.waitForElementToPresent(driver,DescARBAccounts,10);
                            driver.element().click(DescARBAccounts);
                            ReportManager.LogResult("micPass", "Click on " + Destination, Destination + " Link Clicked");
                            // driver.element().click(selectDesc(Descname));
                            driver.element().click(cashSRCARBAccount1);
                            ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
                        } else if (Destination.equalsIgnoreCase("Saudi Market Portfolios")) {
                            driver.element().click(selectSRCLB);
                            ReportManager.LogResult("micPass", "Select the Destintion", "Saudi market is Selected as " + TransactionType + " TransactionType");
                            // driver.element().click(selectPortfolio);
                            //driver.element().clear(selectDesc(Descname));
                            driver.element().click(sourceCardSaudiMarket0);
                            ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                        } else if (Destination.equalsIgnoreCase("Investment Funds Portfolios")) {
                            driver.element().touch().swipeElementIntoView(Destination);
                            driver.element().click(selectSRCAM);
                            ReportManager.LogResult("micPass", "Select the Source", "Investment Fund is Selected as " + TransactionType + " TransactionType");
                            driver.element().click(selectPortfolio);
                            ReportManager.LogResult("micPass", "Select the Portfolio", "Postfolio Selected Successfully");
                        } else if (Destination.equalsIgnoreCase("ARC")) {
                            driver.element().click(ToARCaccount);
                            ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
                            driver.element().click(cashSRCARCAccount1);
                            ReportManager.LogResult("micPass", "Select Destintion as " + Descname, Descname + " Selected as Destination");
                        } else if (Destination.equalsIgnoreCase("International Portfolios")) {
                            driver.element().click(selectSRCIB);
                            ReportManager.LogResult("micPass", "Select the Source", "International Portfolios is Selected as " + TransactionType + " TransactionType");
                            //JavascriptExecutor js = (JavascriptExecutor) driver.getDriver();
                            //js.executeScript("arguments[0].scrollIntoView(true);", driver.getDriver().findElement(iBGetCurrencyLocater(IBCurrency)));
                            if (IBCurrency.equalsIgnoreCase("KWD") || IBCurrency.equalsIgnoreCase("BHD")
                                    || IBCurrency.equalsIgnoreCase("GBP") || IBCurrency.equalsIgnoreCase("EUR")) {
                                utils.MoveToByCoordinates(driver, 501, 1833, 508, 1005);
                            } else if (IBCurrency.equalsIgnoreCase("EUR")) {
                                utils.MoveToByCoordinates(driver, 501, 1833, 508, 1790);
                            } else if (IBCurrency.equalsIgnoreCase("QAR")) {
                                utils.MoveToByCoordinates(driver, 501, 1833, 508, 1750);
                            }

                            //driver.element().touch().swipeElementIntoView(curr,SwipeDirection.UP);
                            //xyCoordinates();
                            //driver.element().performTouchAction().swipeElementIntoView(scroller, iBGetCurrencyLocater(IBCurrency), SwipeDirection.UP);
                            driver.element().scrollToElement(iBGetCurrencyLocater(IBCurrency));
                            driver.touch().swipeElementIntoView(IBCurrency);
                            Thread.sleep(5000);
                            String Locatertext = driver.element().getText(iBGetCurrencyLocater(IBCurrency));
                            System.out.println(Locatertext);
                            driver.element().touch().swipeElementIntoView(Locatertext);
                            driver.element().click(iBGetCurrencyLocatertoClick(Locatertext));
                            ReportManager.LogResult("micPass", "Select the Portfolio", Locatertext + " Postfolio Selected Successfully");
                        }
                        clickOnSelectButton();
                    }
                    utils.waitForElementToPresent(driver,amountInputField,20);
                        driver.element().typeAppend(amountInputField, Integer.toString(RN));
                        ReportManager.LogResult("micPass", "Enter the " + TransactionType + " Amount", TransactionType + " Amount entered as " + Integer.toString(RN) + " SAR");

                }

            switch (TransactionType) {
                case "WithDraw": {
                    driver.element().click(withDrawCashBTN);
                    ReportManager.LogResult("micPass", "Click on Withdraw Button", "Withdraw Button Clicked Successfully");
                    break;
                }
                case "AddCash":
                case "InternalTransfer": {
                    driver.element().click(transferCashBTN);
                    ReportManager.LogResult("micPass", "Click on Transfer Cash Button", "Transfer Cash Button Clicked Successfully");
                    break;
                }
                default:
                    ReportManager.LogResult("micFail", "Verify the UCM Transaction", TransactionType + " is Invalid Transaction");
            }
            clickOnConfirmBtn();
            enterOtp();
            validateOnSuccessTxt("Transfer Success");
            clickOnDoneBtn();
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARB_Saudi_Onboarding", "Error on ARB_Saudi_Onboarding: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

    @Step("Click On Sourch Cash Accounts")
    public CashTransfersPage clickOnADDCashSource() {
        try {
            driver.element().click(addCashSource);
            ReportManager.LogResult("micPass", "Click on Cash Source", "Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Cash Source", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Sourch Cash Accounts")
    public CashTransfersPage clickOnSelectButton() {
        try {
            driver.element().click(selectButton);
            ReportManager.LogResult("micPass", "Click on Select Button", "Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Select Button", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Sourch Cash Accounts")
    public CashTransfersPage clickOnDestination() {
        try {
            driver.element().click(addCashDestination);
            ReportManager.LogResult("micPass", "Click on addCashDestination", "Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on addCashDestination", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }

    public CashTransfersPage CF_WithdrawFunction() {
        try {
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public CashTransfersPage clickOnWithdrawCashBtn() {
        try {
            driver.element().click(withDrawBTN);
            ReportManager.LogResult("micPass", "Click On WIthdraw cash Button", "Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click On WIthdraw cash Button", "Error on Clicked ");

        }
        return this;
    }

    public CashTransfersPage selectSource(String TransactionType, String Source) {
        try {
            switch (Source) {
                case "ARC": {
                    driver.element().click(selectSRCARC);
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Al Rajhi Capital Account is Selected as " + TransactionType + " Source");
                    break;
                }
                case "ARB": {
                    driver.element().click(selectSRCARBAccounts);
                    ReportManager.LogResult("micPass", "Select the Source",
                            "ARB Account is Selected as " + TransactionType + " Source");
                    break;
                }
                case "LB": {
                    driver.element().click(selectSRCLB);
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Saudi market is Selected as " + TransactionType + " Source");
                    break;
                }
                case "AM": {
                    driver.element().click(selectSRCAM);
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Investment Fund is Selected as " + TransactionType + " Source");
                    break;
                }
                case "CrowdFund": {
                    driver.element().click(selectSRCCrowd);
                    ReportManager.LogResult("micPass", "Select the Source",
                            "Investment Fund is Selected as " + TransactionType + " Source");
                    break;
                }
                default:
                    ReportManager.LogResult("micFail", "Verify the UCM Transaction", TransactionType + " is Invalid Transaction");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public CashTransfersPage selectSourcePortfolio(String index) {
        try {
            driver.element().click(selectPortfolio1(index));
            ReportManager.LogResult("micPass", "select the source Portfolio", "Selected Portfolio is:" + index);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "select the source Portfolio", "Error on Select Portfolio ");

        }
        return this;
    }

    public CashTransfersPage clickOnInternalTransfer() {
        try {
            driver.element().click(cF_InternalTransferBtn);
            ReportManager.LogResult("micPass", "ClickOnInternalTransfer Button", "Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ClickOnInternalTransfer Button", "Error on Clicked ");
        }
        return this;
    }


}