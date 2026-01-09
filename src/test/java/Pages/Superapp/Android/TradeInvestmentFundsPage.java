package Pages.Superapp.Android;

import Helper.OtpReader;
import Helper.utils;
import Pages.Regression.UCM.Android.UCM_TransactionPage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import javax.mail.MessagingException;

import static Helper.OtpReader.otpReader;
import static Tests.BaseTest.driver;

public class TradeInvestmentFundsPage {
    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public TradeInvestmentFundsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// Locators ///
    private final By sellTab = By.id("com.alrajhicapital:id/swiper_right_actions_0");
    private final By investTab = By.id("com.alrajhicapital:id/swiper_right_actions_1");
    private final By amountInvestInput = By.id("com.alrajhicapital:id/if_invest_amount_input");
    private final By amountSellInput = By.id("com.alrajhicapital:id/if_sell_amount_input");
    //private final By amountSellInput = By.id("com.alrajhicapital:id/if_sell_amount_input");
    private final By maxInvestBtn = By.id("com.alrajhicapital:id/if_max_button");
    private final By maxSellBtn = By.id("com.alrajhicapital:id/if_max_button");
    private final By placeOrderBtn = By.id("com.alrajhicapital:id/if_place_order_button");
    private final By termsInvestCheckBox = By.id("com.alrajhicapital:id/confirm_test_check_box");
    private final By termsSellCheckBox = By.id("com.alrajhicapital:id/BouncyCheckbox_pressable");
    private final By confirmBtn = By.id("com.alrajhicapital:id/modal_first_button");
    // private final By sellReasonList = By.id("com.alrajhicapital:id/if_sell_sell_reason_dropdown");
    private final By sellReasonList = By.id("com.alrajhicapital:id/if_sell_sell_reason_dropdown");
    private final By sellReasonList0_WalletPerformance = By.id("com.alrajhicapital:id/list_item_0");
    private final By sellReasonListIOS = By.id("com.alrajhicapital:id/if_sell_sell_reason_dropdown");
    private final By walletPerfReason = By.id("com.alrajhicapital:id/list_item_0");
    private final By scrollView = By.id("com.alrajhicapital:id/if_sell_scroll_view");
    private final By scrollViewInvest = By.id("com.alrajhicapital:id/if_invest_scroll_view");
    private final By acknowledgeBtn = By.id("com.alrajhicapital:id/modal_first_button");
    private final By backToProductsPageBtn = By.id("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By redeemSucesstxt = By.xpath("//android.widget.TextView[@text=\"Your redemption has been successfully recieved\"]");
    private final By investSucesstxt = By.id("com.alrajhicapital:id/title_text");
    private final By plusBtn = By.id("com.alrajhicapital:id/plus_icon");
    private final By otherSellReason = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/list_item_4\"])[1]");
    private final By otherSellReasonTxt = By.id("com.alrajhicapital:id/if_sell_other_sell_reason_input");
    private final By doneBtn = By.id("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By reinvestToggle = By.id("com.alrajhicapital:id/if_invest_toggle_reinvest");
    private final By sourceOfCash = By.id("com.alrajhicapital:id/change_source_of_cash_button");
    private final By walletSource = By.id("com.alrajhicapital:id/arc_wallet0");

    private final By continueBtn = By.id("com.alrajhicapital:id/if_continue_smart_investment");
    private final By proceedSheetBtn = By.id("com.alrajhicapital:id/if_smart_invest_sheet_proceed");
    private final By proceedBtn = By.id("com.alrajhicapital:id/if_proceed_smart_investment");
    private final By proceed = By.id("com.alrajhicapital:id/proceed");
    private final By next = By.id("com.alrajhicapital:id/next");
    private final By radio_btn = By.id("com.alrajhicapital:id/if_investment_plan_screen_strategy_radio_0");
    //private final By smartAmount = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_amount_input\"]");
    //private final By smartAmount = By.id("com.alrajhicapital:id/if_amount_input");
    private final By smartAmount = By.id("com.alrajhicapital:id/if_investment_plan_screen_amount_input");
    private final By changeBtn = By.id("com.alrajhicapital:id/if_change_investment_strategy");
    private final By doneNumPadBtn = AppiumBy.accessibilityId("Done");
    public static final By OTPCard = By.xpath("//android.widget.EditText");
    public static final By screenLoader = By.xpath("//android.widget.Image[@text=\"processing\"]");
    public static final By OTPSubmit = By.xpath("//android.widget.Button[@text=\"submit\"]");
    public static final By addCash = By.id("com.alrajhicapital:id/add_cash");
    private final By viewTerms = By.id("com.alrajhicapital:id/view");
    private final By downloadTerms = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By pdfViewer = By.xpath("(//android.widget.LinearLayout[@resource-id=\"android:id/sem_chooser_grid_item_view\"])[3]");
    private final By agreeAndSubmit = By.id("com.alrajhicapital:id/CF_submit_button");

    private By fund(int index) {
        return By.id("com.alrajhicapital:id/if_funds_product_fund_" + (index));
    }

    private By smartStrategy(int index) {
        return By.id("com.alrajhicapital:id/if_smart_invest_strategy_sheet_radio_" + String.valueOf(index));
    }

    /// Actions ///

    @Step("click on continue btn")
    public TradeInvestmentFundsPage clickOnContinueBtn() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(continueBtn).exists().perform();
        driver.touch().tap(continueBtn);
        ReportManager.LogResult("micPass", "click on continue btn", "btn clicked Successfully");
        return this;
    }

    @Step("click on proceed btn")
    public TradeInvestmentFundsPage clickOnProceedBtn() {
        ReportManager = new ReportManager(driver);
        // driver.element().verifyThat(proceedBtn).exists().perform();
        driver.touch().tap(proceedBtn);
        ReportManager.LogResult("micPass", "click on proceed btn", "btn clicked Successfully");
        return this;
    }

    @Step("click on proceed btn")
    public TradeInvestmentFundsPage clickOnProceed() {
        ReportManager = new ReportManager(driver);
        // driver.element().verifyThat(proceedBtn).exists().perform();
        driver.touch().tap(proceed);
        ReportManager.LogResult("micPass", "click on proceed btn", "btn clicked Successfully");
        return this;
    }

    @Step("click on proceed btn")
    public TradeInvestmentFundsPage clickOnnext() {
        ReportManager = new ReportManager(driver);
        // driver.element().verifyThat(proceedBtn).exists().perform();
        driver.touch().tap(next);
        ReportManager.LogResult("micPass", "click on next btn", "btn clicked Successfully");
        return this;
    }

    @Step("click on proceed btn")
    public TradeInvestmentFundsPage select_radio() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(radio_btn);
        ReportManager.LogResult("micPass", "select radio btn", "radio btn clicked Successfully");
        return this;
    }


    @Step("enter smart amount")
    public TradeInvestmentFundsPage enterSmartAmount(int amount) {
        ReportManager = new ReportManager(driver);
        // driver.element().verifyThat(smartAmount).exists().perform();
        driver.element().typeAppend(smartAmount, String.valueOf(amount));
        driver.touch().hideNativeKeyboard();
        //  driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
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
        BaseTest.executionStatus = "Success";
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
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Click on re-invest toggle", "toggle Clicked Successfully");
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
        driver.touch().tap(backToProductsPageBtn);
        ReportManager.LogResult("micPass", "Click on back To Products Page Btn", "back To Products Page Btn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Click on Sell Reason list")
    public TradeInvestmentFundsPage clickOnSellReasonList() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            utils.tapByLocation(driver, sellReasonList);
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
        BaseTest.executionStatus = "Success";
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
//        driver.touch().tap(maxInvestBtn);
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
            driver.touch().tap(maxSellBtn);
            ReportManager.LogResult("micPass", "Tap on max sell Btn", "max sell Btn Clicked Sucessfully");


        }
        return this;
    }

    @Step("Click on place order button")
    public TradeInvestmentFundsPage clickOnPlaceOrderBtn() {
        //  driver.element().verifyThat(placeOrderBtn).exists().perform();
        driver.touch().tap(placeOrderBtn);
        ReportManager.LogResult("micPass", "Tap on place Order Btn", "place Order Btn Clicked Sucessfully");

        return this;
    }

    @Step("Click terms check box")
    public TradeInvestmentFundsPage clickOntermsCheckBox(String type) {
        if (type.equalsIgnoreCase("invest")) {
            // driver.element().verifyThat(termsInvestCheckBox).exists().perform();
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

    @Step("validate on redeem success txt")
    public TradeInvestmentFundsPage validateOnRedeemSuccessTxt() {
        driver.verifyThat().element(redeemSucesstxt).exists();
        ReportManager.LogResult("micPass", "Verify redeem Sucess txt", "redeem Sucess txt is verified Sucessfully");

        return this;
    }

    @Step("validate on invest success txt")
    public TradeInvestmentFundsPage validateOnInvestSuccessTxt() {
        driver.verifyThat().element(investSucesstxt).exists();
        ReportManager.LogResult("micPass", "Verify invest Success txt", "invest Sucess txt is verified Sucessfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Enter Otp")
    public TradeInvestmentFundsPage enterOtp() throws MessagingException, InterruptedException {
        String OTP = OtpReader.otpReader(driver, "NotUCM");
        OtpReader.sendAction(driver, OTP);
        Thread.sleep(5000);
        return this;
    }

    @Step("Enter OTP")
    public TradeInvestmentFundsPage EnterOTP(String OTP) throws InterruptedException, Exception {
        ReportManager ReportManager = new ReportManager(driver);
        if (!OTP.equalsIgnoreCase("None")) {

            Actions actions = new Actions(driver.getDriver());

            if (OTP.equalsIgnoreCase("Actual")) {
//                Thread.sleep(20000);
                actions.sendKeys(OtpReader.otpReader(driver, "NotUCM")).perform();
            } else if (OTP.equalsIgnoreCase("CVV")) {
                Thread.sleep(5000);
                actions.sendKeys("123").perform();
                ReportManager.LogResult("micPass", "Enter CVV", "CVV Entered Successfully");
                driver.element().type(OTPCard, "123123");
                ReportManager.LogResult("micPass", "Enter the Transaction OTP", "Transaction OTP Entered Successfully");
                driver.element().click(OTPSubmit);
                ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
                Thread.sleep(20000);
                for (int i = 0; i < 10; i++) {
                    try {
                        if (driver.getDriver().findElement(screenLoader).isDisplayed()) {
                            Thread.sleep(10000);
                            System.out.println("InsideCondition");
                        }
                    } catch (Exception e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                        break;

                    }
                }
            } else {
                Thread.sleep(5000);
                actions.sendKeys(OTP).perform();
            }
        }
        return this;
    }

    @Step("Click Add Cash")
    public TradeInvestmentFundsPage clickAddCash() {
        driver.element().click(addCash);
        ReportManager.LogResult("micPass", "Click the Add Cash", "Clicked Add Cash");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on fund")
    public TradeInvestmentFundsPage clickOnInvestFund(int index) {
     utils.waitForElementToPresent(driver,fund(index),50);
        driver.element().verifyThat(fund(index)).exists().perform();
        driver.element().click(fund(index));
        Report.ReportManager.LogResult("micPass", "click on fund", "clicked Successfully");
        return this;
    }
    public TradeInvestmentFundsPage enterStockCount(String amount){
        driver.element().typeAppend(amountSellInput, amount);
        ReportManager.LogResult("micPass", "verify amount sell input", "amount sell input verified Sucessfully");
        return this;
    }

    @Step("Click On View Terms and Conditions")
    public TradeInvestmentFundsPage clickOnViewTerms() {
        driver.touch().tap(viewTerms);
        ReportManager.LogResult("micPass", "tap on View Terms", "View Terms tapped Successfully");

        return this;
    }

    @Step("Click On Download Terms")
    public TradeInvestmentFundsPage clickOnDownloadTerms() {
        driver.touch().tap(downloadTerms);
        ReportManager.LogResult("micPass", "tap on Download Terms", "Download Terms tapped Successfully");
        return this;
    }

    @Step("Click On PDF Viewer")
    public TradeInvestmentFundsPage clickOnPDFViewer() {
        driver.touch().tap(pdfViewer);
        ReportManager.LogResult("micPass", "tap on PDF Viewer", "PDF Viewer tapped Successfully");
        return this;
    }

    @Step("Click On Agree and Submit")
    public TradeInvestmentFundsPage clickOnAgreeAndSubmit() {
        driver.element().verifyThat(agreeAndSubmit).exists().perform();
        driver.touch().tap(agreeAndSubmit);
        ReportManager.LogResult("micPass", "tap on Agree and Submit", "Agree and Submit tapped Successfully");
        return this;
    }


}
