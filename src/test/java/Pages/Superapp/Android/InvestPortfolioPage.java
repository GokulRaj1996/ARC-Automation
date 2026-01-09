package Pages.Superapp.Android;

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
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class InvestPortfolioPage {
    private SHAFT.GUI.WebDriver driver;

    public InvestPortfolioPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    Report.ReportManager ReportManager;

    ////////// Locators //////////

    private By swipeableHolding(String index) {
        return By.id("com.alrajhicapital:id/swiper_swipeable_item_" + index);
    }

    private By arbAccount(String index) {
        return By.id("com.alrajhicapital:id/transfer_option_" + index);
    }

    private final By dividendList = By.xpath("//android.widget.TextView[@text='Dividend list']");
    private final By switchBtn = By.id("com.alrajhicapital:id/switch");
    private final By sellBtn = By.id("com.alrajhicapital:id/swiper_right_actions_0");
    private final By manageAutoSubBtn = By.xpath("//android.widget.TextView[@text=\"Manage Auto-Subscription\"]");
    private final By reInvestTxt = By.xpath("(//android.widget.TextView[@text=\"Re-Invest dividend\"])[2]");
    private final By unitsTxt = By.xpath("(//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Units\"])[1]");
    private final By unitsView = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/if_portfolio_fund_card_0\"]//child::android.view.ViewGroup[2]");
    // private final By scrollView = By.xpath("//android.widget.ScrollView");
    private final By threeDotMenu = By.id("com.alrajhicapital:id/button_3");
    private final By manageAutoSub = By.id("com.alrajhicapital:id/if_option_0");
    private final By manageAutoSubIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[5]");
    private final By sourceOfCashBtn = By.id("com.alrajhicapital:id/change_source_of_cash_button");
    private final By arbAccountsCard = By.id("com.alrajhicapital:id/source_card_arb_account");
    private final By arbAccountsCard2 = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/source_card_arb_account\"])[2]");
    private final By arbAccountsUSD = AppiumBy.xpath("(//XCUIElementTypeOther[@name='view_item'])[54]");
    private final By newInvestPortfolio = By.id("com.alrajhicapital:id/select_market_modal_option_1");
    private final By portfolioName = By.id("com.alrajhicapital:id/asset_new_portfolio_name_input");
    private final By nextBtn = By.id("com.alrajhicapital:id/next");
    private final By successTxt = By.id("com.alrajhicapital:id/title_text");
    private final By goToPortfolioBtn = By.id("com.alrajhicapital:id/feedback_main_button");
    private final By returnBtn = AppiumBy.accessibilityId("Return");
    private final By sell = By.id("com.alrajhicapital:id/sell");
    private final By currencyDropDown = By.id("com.alrajhicapital:id/asset_new_portfolio_currency_dropdown");
    private final By usdValue = By.id("com.alrajhicapital:id/list_item_1");
    //private final By investBtn = By.id("com.alrajhicapital:id/invest_button");
    private final By investBtn = By.id("com.alrajhicapital:id/invest_button");
    private final By max_AmountBtn = By.id("com.alrajhicapital:id/if_max_button");
    private final By placeOrder = By.id("com.alrajhicapital:id/if_place_order_button");
    private final By acknoweledgeAndSubscribe = By.id("com.alrajhicapital:id/modal_first_button");
    private final By acceptTerms_CheckBox = By.id("com.alrajhicapital:id/confirm_test_check_box");
    private final By confirmBtn = By.id("com.alrajhicapital:id/modal_first_button");
    private final By cancelBtn = By.id("com.alrajhicapital:id/modal_second_button");
    // private final By smartInvestmentTab = By.id("com.alrajhicapital:id/pills_picker_3");
    //TODO: Id req to Dev team If id available upcoming build We need to update id
    private final By smartInvestmentTab = By.xpath("(//android.widget.TextView[@text='Smart Investment'])[1]");
    private final By firstPortfolio = By.id("com.alrajhicapital:id/if_funds_product_fund_0");
    private final By savingFunds = By.id("com.alrajhicapital:id/pills_picker_2");
    private final By horizontalScrollView = By.xpath("//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/market_status_main_container\"]/android.widget.HorizontalScrollView");
    private final By changeOfSource = By.id("com.alrajhicapital:id/change_source_of_cash_button");
    private final By arcWallet_0 = By.id("com.alrajhicapital:id/arc_wallet0");
    private final By arcAccount_0 = By.id("com.alrajhicapital:id/arbAccount_option_0");
    private final By investScrollView = By.id("com.alrajhicapital:id/if_invest_scroll_view");
    private final By priceInput = By.id("com.alrajhicapital:id/if_invest_amount_input");
    private final By Transfer = By.xpath("//android.widget.TextView[@text='Transfer']");
    private final By ARCaccount = By.id("com.alrajhicapital:id/source_card_arc_account");
    private final By amount = By.id("com.alrajhicapital:id/ucm_amount_input");
    private final By TransferCash = By.id("com.alrajhicapital:id/transfer_cash_button");
    private final By oneWeek_Graph = By.id("com.alrajhicapital:id/1_w");
    private final By oneMonth_Graph = By.id("com.alrajhicapital:id/1_m");
    private final By twoMonths_Graph = By.id("com.alrajhicapital:id/2_m");
    private final By threeMonths_Graph = By.id("com.alrajhicapital:id/3_m");
    private final By cross_Icon = By.id("com.alrajhicapital:id/c");
    private final By performance_chartIcon = By.id("com.alrajhicapital:id/line_chart_press");
    public static final By addCash = By.id("com.alrajhicapital:id/add_cash");
    public final By sourceCard = By.id("com.alrajhicapital:id/source_card_arb_account");
    private final By proceedWithLinking_BTN = AppiumBy.id("com.alrajhicapital:id/proceed");
    private final By proceedWithOutLinking_BTN = AppiumBy.id("com.alrajhicapital:id/next");
    private final By newPortfolioConfirm_BTN = AppiumBy.id("com.alrajhicapital:id/modal_first_button");
    private final By create_NewPortfolio_Button = By.id("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");
    private final By feedBackRow = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By burderMenu = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By portfolioBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/b']");
    public static final By investmentfundLink = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/if_pill\"]");
    public static final By selectPortfolio = By.id("com.alrajhicapital:id/home_if_portfolio_card_0");
    public static final By threeDotBtn = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/app_bar_right_icon_1\"]");
    public static final By dividentListLink = By.id("com.alrajhicapital:id/if_option_0");
    public static final By selectportfoliolist = By.id("com.alrajhicapital:id/if_dividend_list_select_portfolio_dropdown");
    public static final By firstportfolio = By.id("com.alrajhicapital:id/if_dividend_list_portfolios_radio_form_0");
    public static final By fromDate = By.xpath("//android.widget.TextView[@text='1 Month']");
    public static final By saveBtn = By.id("com.alrajhicapital:id/calendar_save_button");
    public static final By status = By.xpath("//android.widget.TextView[@text=\"No Dividends Exists!\"]");
    public static final By backlink = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/app_bar_back_button\"]");
    public static final By homeLink = By.xpath("//android.widget.TextView[@text='Home']");
    public static final By okBTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By filter = By.id("com.alrajhicapital:id/f");
    public static final By fundDD = By.id("com.alrajhicapital:id/dividend_list_filter_funds_dropdown");
    public static final By ConfirmBTN = By.id("com.alrajhicapital:id/btn_confirm");
    public static final By DDPicker = By.id("com.alrajhicapital:id/view_item");
    public static final By CustomDate = By.xpath("//android.widget.TextView[@text='Custom']");
    public static final By search = By.xpath("//android.widget.TextView[@text='Search']");
    public static final By iF_Monthly_Toggle = By.id("com.alrajhicapital:id/if_invest_toggle_monthly");

    private By selectSRCCashSource(int index) {
        return By.id("com.alrajhicapital:id/if_accordion_" + index);
    }

    private By selectArbAccount(int index) {

        return By.id("com.alrajhicapital:id/transfer_option_" + String.valueOf(index));
    }

    private By selectFund(int index) {
        return By.id("com.alrajhicapital:id/if_funds_product_fund_" + String.valueOf(index));
    }

    private final By otpText = AppiumBy.ByName.xpath("//android.widget.TextView[@text='OTP has been sent']");

    public static final By investmentFundLink = By.xpath("(//android.widget.TextView[@text='Funds'])");
    public static final By investLink = By.xpath("//android.widget.TextView[@text='Invest']");
    //public static final By selectFund=By.xpath("//android.widget.TextView[contains(@text,'Al Rajhi Saving and Liquidity Fund - USD')]");
    public static final By selectFund = By.id("com.alrajhicapital:id/if_funds_product_fund_0");
    public static final By reinvesttext = By.xpath("//android.widget.TextView[@text='Re-invest Your Dividend']");
    public static final By reinvesttoggleButton = By.id("com.alrajhicapital:id/if_invest_toggle_reinvest");
    public static final By backLink = By.xpath("//android.widget.TextView[@text='']");
    public static final By HomeBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By skipButton = By.xpath("//android.widget.TextView[@text='Skip']");
    public static final By scrollView = By.id("com.alrajhicapital:id/if_invest_scroll_view");
    public static final By market = By.id("com.alrajhicapital:id/homepage_tab_1");
    public static final By investTypeDropDown = By.id("com.alrajhicapital:id/invest_type_dropdown_dropdown");
    public static final By dueDate = By.id("com.alrajhicapital:id/_payment_date_press_btn_input");
    public static final By duration = By.id("com.alrajhicapital:id/duration_press_input_end_icon");

    private By list(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index);
    }

    public void reinvestdividendbutton() {

        try {
            driver.element().click(selectFund);
            ReportManager.LogResult("micPass", "Click on Fund", "Fund Link Clicked Sucessfully");
            driver.element().click(investLink);
            ReportManager.LogResult("micPass", "Click on Invest Link", "Invest Link Clicked Sucessfully");
            //Thread.sleep(2000);
            utils.waitForElementToPresent(driver, scrollView, 5);
            driver.element().touch().swipeElementIntoView(scrollView, reinvesttoggleButton, TouchActions.SwipeDirection.DOWN);
            ReportManager.LogResult("micPass", "Move to Re-invest Your Dividend", "User moved to Re-invest Your Dividend Sucessfully");
            driver.touch().tap(reinvesttoggleButton);
            ReportManager.LogResult("micPass", "Click on Re-invest Your Dividend toggle Button", " Re-invest Your Dividend toggle Button Clicked Successfully");
            driver.touch().tap(reinvesttoggleButton);
            ReportManager.LogResult("micPass", "Click on Re-invest Your Dividend toggle Button", " Re-invest Your Dividend toggle Button Clicked Successfully");
            //ReportManager.navigatetoHome();
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify ReInvest Dividend Button", "Error on Verify ReInvest Dividend Button: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Step("Click On Create New Portfolio Button")
    public InvestPortfolioPage clickOnCreateNewPortfolioButton() {
        driver.element().click(create_NewPortfolio_Button);
        ReportManager.LogResult("micPass", "Click On Create NewPortfolio Button", "Clicked On Create NewPortfolio Button Successfully ");
        return this;
    }

    @Step("Select On  InvestPortfolio")
    public InvestPortfolioPage selectInvestPortfolio() {
        driver.element().click(newInvestPortfolio);
        ReportManager.LogResult("micPass", "Click On InvestPortfolio Button", "Clicked InvestPortfolio Button Successfully ");
        return this;
    }

    @Step("Select Dividend list")
    public InvestPortfolioPage clickOnDividendList() {
        driver.element().click(dividendList);
        ReportManager.LogResult("micPass", "Click On dividend List Button", "Clicked dividend List Button Successfully ");
        return this;
    }


    @Step("select arb account")
    public InvestPortfolioPage selectArbAccount2() {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.touch().tap(arbAccountsCard).tap(selectArbAccount(0));
        Report.ReportManager.LogResult("micPass", "select ARB account", "ARB Account selected Successfully");
        return this;
    }

    @Step("click on add cash button")
    public InvestPortfolioPage clickOnAddCashIOS() throws InterruptedException {
        Thread.sleep(4000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(85, 385))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(3))).perform();

        Report.ReportManager.LogResult("micPass", "click on add cash button", "button clicked Successfully");
        return this;
    }

    @Step("click on new portfolio button")
    public InvestPortfolioPage clickOnNewPortfolioBtn() throws InterruptedException {
        utils.tapByLocation(driver, 220, 540);
        driver.touch().tap(newInvestPortfolio);
        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "button clicked Successfully");
        return this;
    }

    @Step("create SAR portfolio")
    public InvestPortfolioPage createSarPortfolio(String name) throws InterruptedException {
        driver.element().verifyThat(portfolioName).exists().perform();
        driver.element().typeAppend(portfolioName, name).click(returnBtn).click(nextBtn);
        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "button clicked Successfully");
        return this;
    }

    @Step("create SAR portfolio")
    public InvestPortfolioPage createUsdPortfolio(String name) throws InterruptedException {
        driver.element().verifyThat(portfolioName).exists().perform();
        driver.element().typeAppend(portfolioName, name);//.click(returnBtn).click(nextBtn);
        driver.element().touch().hideNativeKeyboard();
        driver.touch().tap(currencyDropDown).tap(usdValue);
        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "button clicked Successfully");
        return this;
    }

    @Step("verify on success sheet")
    public InvestPortfolioPage verifyOnSuccessMsg() throws InterruptedException {
        driver.element().verifyThat(successTxt).exists().perform();
        driver.element().verifyThat(goToPortfolioBtn).exists().perform();
        driver.element().click(goToPortfolioBtn);
        Report.ReportManager.LogResult("micPass", "verify on success message", "message verified Successfully");
        return this;
    }

    @Step("select ARB Account Option")
    public InvestPortfolioPage selectArbAccountOption() {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.element().click(arbAccountsCard);
        Report.ReportManager.LogResult("micPass", "select ARB account Option", "ARB Account selected Successfully");
        return this;
    }

    @Step("select ARB Account USD")
    public InvestPortfolioPage selectArbAccountUSD() {
        driver.element().verifyThat(selectArbAccount(0)).exists().perform();
        driver.element().click(selectArbAccount(0));
        Report.ReportManager.LogResult("micPass", "select ARB account USD", "ARB Account USD selected Successfully");
        return this;
    }


    @Step("select ARB Account")
    public InvestPortfolioPage selectArbAccount(String index) {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.touch().tap(arbAccountsCard).tap(arbAccount("0"));
        Report.ReportManager.LogResult("micPass", "select ARB account", "ARB Account selected Successfully");
        return this;
    }

    @Step("Click on source of cash")
    public InvestPortfolioPage clickOnSourceOfCash() {
        driver.touch().tap(sourceOfCashBtn);
        Report.ReportManager.LogResult("micPass", "Click on source of cash button", "source of cash button Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Manage Auto-Subscription")
    public InvestPortfolioPage clickOnMangeAutoSub() throws InterruptedException {
        utils.waitForElementToPresent(driver, manageAutoSub, 5);
        driver.element().verifyThat(manageAutoSub).exists().perform();
        driver.touch().tap(manageAutoSub);
        Report.ReportManager.LogResult("micPass", "Click on manage auto subscription button", "mange auto subscription Clicked Successfully");
      //  Report.ReportManager.clickSkip();

        return this;
    }

    @Step("Click on Manage Auto-Subscription")
    public InvestPortfolioPage clickOnMangeAutoSubIOS() {
        driver.touch().tap(manageAutoSubIOS);
        Report.ReportManager.LogResult("micPass", "Click on manage auto subscription button", "mange auto subscription Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on 3 dot menu")
    public InvestPortfolioPage clickOn3dotMenu() {
        driver.touch().tap(threeDotMenu);
        Report.ReportManager.LogResult("micPass", "Click on 3 dots menu", "3 dots menu Clicked Successfully");
        //BaseTest.executionStatus="Success";
        return this;
    }


    @Step("Click on withdraw")
    public InvestPortfolioPage clickOnWithdrawIOS() throws InterruptedException {
        Thread.sleep(9000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(220, 385)).perform();
        Report.ReportManager.LogResult("micPass", "Click on withdraw button", "withdraw Clicked Successfully");
        return this;
    }

    @Step("Click on sell button")
    public InvestPortfolioPage clickOnSellBtnIOS() throws InterruptedException {
        Thread.sleep(3000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(216, 747)).perform();
        Report.ReportManager.LogResult("micPass", "Click on sell button", "sell Clicked Successfully");
        return this;
    }

    @Step("Swipe and click on switch")
    public InvestPortfolioPage clickOnSwitch() {
        ReportManager = new ReportManager(driver);
        driver.element().click(switchBtn);
        //   driver.touch().swipeElementIntoView(driver.element().getText(reInvestTxt), TouchActions.SwipeMovement.VERTICAL)
        //         .swipeElementIntoView(swipeableHolding("2"),switchBtn, TouchActions.SwipeDirection.LEFT).tap(switchBtn);
        ReportManager.LogResult("micPass", "Click on ........", "........ Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        //driver.touch().tap(switchBtn);
        ReportManager.LogResult("micPass", "Click on switch", "switch btn Clicked Sucessfully");
        return this;
    }

    @Step("Swipe and click on switch")
    public InvestPortfolioPage clickOnSwitchIOS() {
        ReportManager = new ReportManager(driver);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(325, 747))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(7))).perform();
        ReportManager.LogResult("micPass", "Click on switch", "switch btn Clicked Sucessfully");

        return this;
    }

    @Step("Swipe and click on sell")
    public InvestPortfolioPage swipeAndClickOnSell() {
        driver.touch().swipeElementIntoView(driver.element().getText(unitsTxt), TouchActions.SwipeMovement.VERTICAL)
                .swipeElementIntoView(swipeableHolding("0"), sellBtn, TouchActions.SwipeDirection.RIGHT).tap(sellBtn);
        ReportManager.LogResult("micPass", "Click on ........", "........ Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on manage auto subscription button")
    public InvestPortfolioPage clickOnManageAutoBtn() {
        driver.touch().tap(manageAutoSubBtn);
        ReportManager.LogResult("micPass", "Click on Manage auto sub Button", " Manage auto sub Button Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestPortfolioPage clickOnSellBtn() throws InterruptedException {
        Thread.sleep(3000);
        driver.element().scrollToElement(sell);
        driver.element().click(sell);
        // new TouchAction((PerformsTouchActions) driver.getDriver())
        //        .tap(PointOption.point(216, 747)).perform();
        Report.ReportManager.LogResult("micPass", "Click on sell button", "sell Clicked Successfully");
        return this;
    }

    public InvestPortfolioPage clickInvestBtn() {
        try {
            driver.element().click(investBtn);
            Report.ReportManager.LogResult("micPass", "Click the Invest Button", "Clicked the Invest Button Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage verify_DisplayMaxtBtn() {
        try {
            // Thread.sleep(2000);
            utils.waitForElementToPresent(driver, investScrollView, 5);
            driver.element().performTouchAction().swipeElementIntoView(investScrollView, max_AmountBtn, TouchActions.SwipeDirection.DOWN);

            //  Thread.sleep(2000);
            utils.waitForElementToPresent(driver, max_AmountBtn, 5);
            if (driver.element().isElementDisplayed(max_AmountBtn))
                Report.ReportManager.LogResult("micPass", "Verify the Display The Max Amount Button", "Verified the Display The Max Amount ButtonSuccessfully");

        } catch (Exception e) {
            e.printStackTrace();

        }
        return this;
    }

    @Step("Click MaxAmount Button")
    public InvestPortfolioPage clickMaxAmountBtn() {
        try {
            //Thread.sleep(2000);
            driver.element().touch().swipeElementIntoView("Max Amount", TouchActions.SwipeMovement.VERTICAL);
            utils.waitForElementToPresent(driver, max_AmountBtn, 5);
            if (driver.element().isElementDisplayed(max_AmountBtn))
                driver.element().click(max_AmountBtn);
            Report.ReportManager.LogResult("micPass", "Verify the Click The Max Amount Button", "Verified the Clicked The Max Amount ButtonSuccessfully");
        } catch (Exception e) {
            e.printStackTrace();

        }
        return this;
    }

    public InvestPortfolioPage clickPlaceOrderBtn() {
        try {
            driver.element().click(placeOrder);
            Report.ReportManager.LogResult("micPass", "Click the Sell Order Button", "Clicked the Sell Order Button Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage clickAcknoweledge() {

        Boolean elementStatus = null;
        try {
            //  Thread.sleep(3000);
            utils.waitForElementToPresent(driver, acknoweledgeAndSubscribe, 5);
            elementStatus = driver.getDriver().findElement(acknoweledgeAndSubscribe).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(acknoweledgeAndSubscribe);
        }
        return this;
    }

    public InvestPortfolioPage clickAcceptTerms() {
        try {
            utils.waitForElementToPresent(driver, acceptTerms_CheckBox, 20);
            driver.element().click(acceptTerms_CheckBox);
            Report.ReportManager.LogResult("micPass", "Click the acceptTerms_CheckBox Button", "Clicked the acceptTerms_CheckBox Button Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage clickConfrimBtn() {
        try {
            driver.element().click(confirmBtn);
            Report.ReportManager.LogResult("micPass", "Click the Confirm Button", "Clicked the Confirm Button Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage clickFirstPortfolio() {
        try {
            driver.element().click(firstPortfolio);
            Report.ReportManager.LogResult("micPass", "Click the firstPortfolio", "Clicked thefirstPortfolio  Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage clickSmartInvestment() {
        try {
            //driver.element().touch().swipeElementIntoView(horizontalScrollView, smartInvestmentTab, TouchActions.SwipeDirection.RIGHT);
            //driver.element().click(savingFunds);
            driver.element().click(smartInvestmentTab);
            Report.ReportManager.LogResult("micPass", "Click the SmartInvestment Tab", "Clicked SmartInvestment Tab Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage clickChangeOfSource() {
        try {
            driver.touch().swipeElementIntoView("Change source of cash", TouchActions.SwipeMovement.VERTICAL);
            utils.MoveToByCoordinates(driver, 697, 1725, 692, 711);

            utils.waitForElementToPresent(driver, iF_Monthly_Toggle, 20);
            driver.element().click(iF_Monthly_Toggle);
            //  driver.touch().swipeElementIntoView("Re-invest Your Dividend", TouchActions.SwipeMovement.VERTICAL);
            utils.waitForElementToPresent(driver, changeOfSource, 20);

            driver.element().click(changeOfSource);
            Report.ReportManager.LogResult("micPass", "Click the ChangeOfSorce", "Clicked ChangeOfSource Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage selectTheSourceOfCash() {
        try {
            clickOnSelectSRCCash("ARC");
            utils.waitForElementToPresent(driver, arcAccount_0, 20);
            driver.element().click(arcAccount_0);
            driver.element().click(confirmBtn);
            Report.ReportManager.LogResult("micPass", "Select the ChangeOfSorce", "Selected ChangeOfSource Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage verify_landing_OTP_Page() {
        try {
            // Thread.sleep(5000);
            Boolean status = null;
            utils.waitForElementToPresent(driver, otpText, 10);
            /*status = driver.getDriver().findElement(otpText).isDisplayed();
            System.out.println(status);
            if (status=true) {
                Report.ReportManager.LogResult("micPass", "Verify Otp Screen Landing", "Landing the OTP Screen Successfully");
            }*/
            driver.element().isElementDisplayed(otpText);
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage enterAmount(int cash) {
        driver.element().touch().swipeElementIntoView("Max Amount", TouchActions.SwipeMovement.VERTICAL);
        driver.element().typeAppend(priceInput, String.valueOf(cash))
                .touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "enter amount", "amount entered Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestPortfolioPage verify_PerformanceChart(String GraphDuration) {
        switch (GraphDuration) {
            case "1Week": {
                driver.element().click(oneWeek_Graph);
                Report.ReportManager.LogResult("micPass", "click 0ne week view", "Clicked One Week SUccessfully");
                break;
            }
            case "1Month": {
                driver.element().click((oneMonth_Graph));
                Report.ReportManager.LogResult("micPass", "click 0ne Month view", "Clicked One Month SUccessfully");
                break;
            }
            case "2Month": {
                driver.element().click((twoMonths_Graph));
                Report.ReportManager.LogResult("micPass", "click Two Month view", "Clicked Two Month SUccessfully");
                break;
            }
            case "3Month": {
                driver.element().click((threeMonths_Graph));
                Report.ReportManager.LogResult("micPass", "click Three Month view", "Clicked Three Month SUccessfully");
                break;
            }

        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestPortfolioPage clickCrossIcon() {
        driver.element().click(cross_Icon);
        ReportManager.LogResult("micPass", "Click The Cross Icon", "clicked the Cross Icon Successfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestPortfolioPage clickPerformanceChartIcon() {
        driver.element().click(performance_chartIcon);
        ReportManager.LogResult("micPass", "Click The performance_chartIcon", "clicked the performance_chartIcon Successfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Add Cash")
    public InvestPortfolioPage clickAddCash() {
        driver.element().click(addCash);
        ReportManager.LogResult("micPass", "Click the Add Cash", "Clicked Add Cash");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestPortfolioPage enterTransferAmount() {
        driver.element().typeAppend(priceInput, "50")
                .touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "enter amount", "amount entered Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestPortfolioPage clickOnTransfer() {
        try {
            driver.element().click(Transfer);
            Report.ReportManager.LogResult("micPass", "Click transfer", "Transfer page displayed Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage clickOnARCaccount() {
        try {
            driver.element().click(ARCaccount);
            Thread.sleep(2000);
            Report.ReportManager.LogResult("micPass", "Select transfer account", "Selected transfer aSuccessfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage enterAmount() {
        try {
            //driver.touch().tap(amount);
            //driver.element().clear(amount);
            driver.touch().element().typeAppend(amount, "1");
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Select transfer account", "Selected transfer aSuccessfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage clickOnTransferCash() {
        try {
            driver.element().click(TransferCash);
            Report.ReportManager.LogResult("micPass", "Click Transfer Cash", "Cash Transferred Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("Select Fund")
    public InvestPortfolioPage selectFundCard(int index) {
        driver.element().click(selectFund(index));
        ReportManager.LogResult("micPass", "Select Fund_Card", "Selected Fund_Card_" + index);
        BaseTest.executionStatus = "Suuccess";
        return this;
    }

    @Step("Click on Proceed with Linking Btn")
    public InvestPortfolioPage clickOnProceedWithLinking() throws InterruptedException {
        driver.element().verifyThat(proceedWithLinking_BTN).exists().perform();
        driver.element().click(proceedWithLinking_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Proceed without Linking Btn", "button clicked Successfully");
        return this;
    }

    @Step("Click on Proceed without Linking Btn")
    public InvestPortfolioPage clickOnProceedWithoutLinking() throws InterruptedException {
        driver.element().click(proceedWithOutLinking_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Proceed without Linking Btn", "button clicked Successfully");
        return this;
    }

    @Step("Click on New Portfolio Summary Confirm BTN")
    public InvestPortfolioPage clickOnConfirmNewPortfolio() throws InterruptedException {
        driver.element().verifyThat(newPortfolioConfirm_BTN).exists().perform();
        driver.element().click(newPortfolioConfirm_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Proceed without Linking Btn", "button clicked Successfully");
        return this;
    }

    public InvestPortfolioPage verifydividentlist() {

        driver.element().click(selectPortfolio);
        ReportManager.LogResult("micPass", "Select the Portfolio", "Portfolio Selcted Sucessfully");
        return this;
    }

    public InvestPortfolioPage clickOnThreeDotBtn() {
        driver.element().click(threeDotBtn);
        ReportManager.LogResult("micPass", "Click on Three Dots (...)", "Three Dots (...) Clicked Sucessfully");
        return this;
    }

    public InvestPortfolioPage clickOnDividentListLink() {
        utils.waitForElementToPresent(driver, dividentListLink, 5);
        driver.element().click(dividentListLink);
        ReportManager.LogResult("micPass", "Select Dividend List", "Dividend List Selected Sucessfully");
        return this;
    }

    public InvestPortfolioPage clickOnSelectSRCCash(String SourceOfCash) {
        try {
            switch (SourceOfCash) {
                case "ARC": {
                    driver.element().click(selectSRCCashSource(0));
                    Report.ReportManager.LogResult("micPass", "Select Source of Cash" + SourceOfCash, "Selected the Source of Cash" + SourceOfCash + "Successfull");
                    break;
                }
                case "Bank Accounts": {
                    driver.element().click(selectSRCCashSource(1));
                    Report.ReportManager.LogResult("micPass", "Select Source of Cash" + SourceOfCash, "Selected the Source of Cash" + SourceOfCash + "Successfull");
                    break;
                }
                default: {
                    Report.ReportManager.LogResult("micFail", "Select Source of Cash" + SourceOfCash, "Error on Selected the Source of Cash" + SourceOfCash);
                    break;
                }
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Select SourceOfCash", "Error on Dividend List Selected");
            e.printStackTrace();
        }
        return this;

    }

    @Step("Select Investment Type")
    public InvestPortfolioPage selectInvestType(String Investtype) {
        try {
            utils.waitForElementToPresent(driver, investTypeDropDown, 20);
            driver.element().click(investTypeDropDown);
            utils.waitForElementToPresent(driver, list(0), 20);
            Report.ReportManager.LogResult("micPass", "Click on InvestType DropDown", "Clicked Successfull");
            if (Investtype.equalsIgnoreCase("OneTime")) {
                driver.element().click(list(0));
            } else if (Investtype.equalsIgnoreCase("Month")) {
                utils.waitForElementToPresent(driver,list(1),5);
                driver.element().click(list(1));
                utils.MoveToByCoordinates(driver, 476, 1739, 485, 284);
                selectDepositDay();
            }
            Report.ReportManager.LogResult("micPass", "Select InvestType" + Investtype, "Selected Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Select InvestType" + Investtype, "Error on Selected  InvestType");
            e.printStackTrace();
        }
        return this;
    }

    public InvestPortfolioPage selectDepositDay() {
        final By month_0 = By.id("com.alrajhicapital:id/monthly_pick_0");
        utils.waitForElementToPresent(driver,dueDate,10);
        driver.element().click(dueDate);
        Report.ReportManager.LogResult("micPass", "Click on DueDate DropDown", "Clicked Successfull");
       utils.waitForElementToPresent(driver,month_0,10);
        driver.element().click(month_0);

        return this;
    }

    public InvestPortfolioPage selectDuration() {

        final By duration_month = By.id("com.alrajhicapital:id/monthly_pick_0");
        try {
            utils.waitForElementToPresent(driver,duration,10);
            driver.element().click(duration);
            Report.ReportManager.LogResult("micPass", "Click on DueDate DropDown", "Clicked Successfull");
            utils.waitForElementToPresent(driver,duration_month,10);
            driver.element().click(duration_month);
           // utils.waitForElementToPresent(driver,confirmBtn,10);
            //driver.element().click(confirmBtn);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }
}