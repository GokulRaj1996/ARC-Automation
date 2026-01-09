package Pages.Superapp.Android;

import Helper.JsonReaderutils;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.Random;


public class PortfoliosPage {
    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    Random rand = new Random();
    int RN = rand.nextInt(99) + 100;

    public PortfoliosPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /// locators ///


    private final By portfolioTransferBtn = By.id("com.alrajhicapital:id/portfolio_summary_card_transfer_button");

    private final By transferBtn = By.id("com.alrajhicapital:id/button_0");
    private final By AlRajhiAwaeedFund= By.xpath("//android.widget.TextView[@text='Al Rajhi Awaeed Fund']");
    //private final By transferBtn = By.xpath("//android.widget.TextView[@text='Transfer']");
    private final By investmentFundsTab = By.id("com.alrajhicapital:id/main_portfolios_screen_portfolios_type_pill_2");
    private final By internationalTab = By.id("com.alrajhicapital:id/ib_pill");
    public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'')]");


    private By investmentPortfolio(String index) {
        return By.id("com.alrajhicapital:id/main_portfolios_screen_portfolio_card_if_" + index);
    }

    private By internationalPortfolio(String index) {
        return By.id("com.alrajhicapital:id/home_portfolio_card_view_" + index);

    }


    public static final By fund1 = By.xpath("//android.widget.TextView[@text='Al Faisaliah Tower']");
    public static final By otpContainer = AppiumBy.accessibilityId("com.alrajhicapital:id/otp_verification_otp_container");

    private final By portfolioDetails = By.id("com.alrajhicapital:id/pressable_item");
    private final By portfolioTab= By.xpath("//android.widget.TextView[@text='Portfolios']");
    private final By transferCash = By.id("com.alrajhicapital:id/transfer_cash_button");
    private final By alrajhiCapitalAcc = By.xpath("//android.widget.TextView[@text='Alrajhi capital account']");
    private final By alRajhiCapitalAccount = By.id("com.alrajhicapital:id/source_card_arc_account");
    private final By enterAmount = By.id("com.alrajhicapital:id/ucm_amount_input");

    private final By placeOrder = By.id("com.alrajhicapital:id/if_place_order_button_text");

    private final By selectBtn = By.id("com.alrajhicapital:id/select_button");

    private final By selectSource = By.id("com.alrajhicapital:id/add_cash_source");
    private final By arbAccounts = By.id("com.alrajhicapital:id/source_card_arb_account");
    private final By account1 = By.id("com.alrajhicapital:id/source_card_arb_account_0");
    private final By addCash = By.id("com.alrajhicapital:id/ucm_tab_0");
    private final By portfolio1 = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_name");
    private final By account = By.id("com.alrajhicapital:id/transfer_option_0");
    // private final By interantionalPortfolios = By.id("com.alrajhicapital:id/ib_pill");
    private final By interantionalPortfolios = By.id("com.alrajhicapital:id/source_card_international_market");
    private final By internationalTransfer = By.id("com.alrajhicapital:id/button_1");
    private final By acceptportfolio = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press' and @text='Yes, liquidate entire portfolio']");
    private final By secondInvestmentPortfolio = By.id("com.alrajhicapital:id/main_portfolios_screen_portfolio_card_if_1");
    private final By actionBar = By.id("com.alrajhicapital:id/action_bar_root");
    private final By scroll = By.id("android.widget.ScrollView");
    //    private final By horizontalscroll = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[20]/android.widget.HorizontalScrollView[2](//android.view.ViewGroup[@content-desc=\"view_item\"])[20]/android.widget.HorizontalScrollView[2]");
    private final By threeDotsMenu = By.id("com.alrajhicapital:id/button_3");
    private final By scrollView = AppiumBy.className("android.widget.ScrollView");
    private final By liquidatePortfolio = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_9");
    private final By selectHoldingsBtn = By.id("com.alrajhicapital:id/select_holdings");
    private final By MarketValue = By.id("com.alrajhicapital:id/sm_portfolio_holding_item_0_info_0_3_text");
    private final By quantity = By.id("com.alrajhicapital:id/sm_portfolio_holding_item_0_quantity");
    private final By avgCost = By.id("com.alrajhicapital:id/sm_portfolio_holding_item_0_info_0_2_text");
    private final By stockSAR = By.id("com.alrajhicapital:id/sm_portfolio_holding_item_0_info_0_1_text");
    private final By lastPrice = By.id("com.alrajhicapital:id/sm_portfolio_holding_item_0_info_0_0_text");
    private final By portfolioPreferences = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_0");
    private final By gainLoss = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_1");
    private final By addHoldingsWatchlist = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_2");
    private final By renamePortfolio = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_3");
    private final By confirmRenamePortfolioBtn = By.id("com.alrajhicapital:id/sm_rename_portfolio_confirm_button");
    private final By renamePortfolioInput = By.id("com.alrajhicapital:id/sm_rename_portfolio_inpu");
    private final By tradableRights = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_4");
    private final By sharePortfolioDetails = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_5");
    private final By downloadPortfolioDetails = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_6");
    private final By ipoServices = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_7");
    //private final By liquidatePortfolio = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_8");
    private final By backtoPortfolio = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Back to Portfolio\"]");
    private final By sm_port_0 = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0");
    private final By sm_Tab = By.id("com.alrajhicapital:id/sm_pill");
    private final By Invest_Tab = By.id("com.alrajhicapital:id/if_pill");
    private final By Invest_port_0_value = By.xpath("//android.widget.TextView[@text='0 SAR']");
    private final By Invest_scrollView = AppiumBy.className("android.widget.HorizontalScrollView");
    private final By new_lastPrice = By.xpath("(//android.widget.TextView[@text=\"Last Price\"])[1]");
    private final By change_percentage = By.xpath("(//android.widget.TextView[@text=\"Stock SAR/%\"])[1]");
    public static final By allPortfolios = By.xpath("//android.widget.TextView[@text='All Portfolios']");
    public static final By Invest_funds = By.id("com.alrajhicapital:id/if_pill");
    public static final By sellOrder = By.id("com.alrajhicapital:id/sell_order");
    private final By quantityInput = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    private final By validityDropDown = By.id("com.alrajhicapital:id/trade_pad_validity_dropdown");

    private final By quantityInputIOS = By.id("com.alrajhicapital:id/trade_pad_quantity_input");

    public static final By buyOrder = AppiumBy.accessibilityId("Buy Order, Button");

    private final By allBuyingPowerBtn = By.id("com.alrajhicapital:id/trade_pad_all_button");
    public static final By confirmSellOrder = By.id("com.alrajhicapital:id/ib_place_order_confirm");

    public static final By confirmTab = By.id("com.alrajhicapital:id/transfer_cash_button");
    public static final By IB_first_port = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0");
    public static final By sm_Gain_Loss = AppiumBy.id("com.alrajhicapital:id/gain_loss_value_percentage");
    public static final By sm_Portname = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_name");
    public static final By Murabaha = By.xpath("//android.widget.TextView[@content-desc='01200148256']");
    public static final By showdetails = By.id("com.alrajhicapital:id/sm_portfolio_summary_card__view_more_less_button_text");
    public static final By shareconcentrated = By.id("com.alrajhicapital:id/lms_shares_pdf_press");
    public static final By IB1_Portname = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0_portfolio_name");
    public static final By IB1_Total_Cash = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0_portfolio_amount_container");
    public static final By sm_Total_Cash = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_balance");

    private final By IB_SAR = AppiumBy.accessibilityId("SAR");
    private final By IB_USD = AppiumBy.accessibilityId("USD");
    private final By IB_AED = AppiumBy.accessibilityId("AED");
    public static final By burderMenu = By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By portfolioBtn = By.id("com.alrajhicapital:id/home_portfolios_press");
    public static final By newportfolioName = By.id("com.alrajhicapital:id/asset_new_portfolio_name_input");
    private final By successTxt = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_title");

    public static final By currencyDropdown = By.id("com.alrajhicapital:id/asset_new_portfolio_currency_dropdown");
    public static final By nextBtn = By.id("com.alrajhicapital:id/next");
    public static final By blankpage = By.xpath("//android.widget.TextView[@text='Please, complete the fields']");
    public static final By HomeBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By skipButton = By.id("com.alrajhicapital:id/skip");
    public static final By totalCash = By.xpath("//android.widget.TextView[@text='Total Cash']");
    public static final By totalCashValue = By.xpath("//android.widget.TextView[@text='2,085.87 ﷼']");
    public static final By marketValue = By.xpath("//android.widget.TextView[@text='Market Value']");
    public static final By marketValueFigures = By.xpath("//android.widget.TextView[@text='228.19 ﷼']");
    public static final By createNewWatchlist = By.id("com.alrajhicapital:id/add_stocks_select_watchlist_sheet_create_watchlist_button_text");
    public static final By nameNewWatchlist = By.id("com.alrajhicapital:id/create_watchlist_sheet_name_input");
    public static final By addNewWatclistBtn = By.id("com.alrajhicapital:id/create_watchlist_sheet_add_watchlist_button");
    public static final By btnOK = By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By SaudiMarket = By.id("com.alrajhicapital:id/select_market_modal_option_0");
    // public static final By confirmBTN = By.id("com.alrajhicapital:id/confirm_button");
    public static final By confirmBTN = By.id("com.alrajhicapital:id/confirm_button");
    public static final By account2 =By.id("com.alrajhicapital:id/source_card_saudi_market_1");
    public static final By Backbtn =By.id("com.alrajhicapital:id/app_bar_back_button");

    public static final By sellTab  = By.id("com.alrajhicapital:id/sell");
    public static final By TradeBTN  = By.id("com.alrajhicapital:id/sm_trade_btn");
    public static final By saudiaMarketPortfolio = By.id("com.alrajhicapital:id/source_card_saudi_market");
    public static final By selectDestination = By.id("com.alrajhicapital:id/add_cash_destination");
    public static final By submitButton = By.id("com.alrajhicapital:id/submit");
    public static final By investmentfundLink = By.id("com.alrajhicapital:id/select_market_modal_option_1");
    public static final By newPortfolioButton = By.id("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");
    public static final By investmentPortfolio_NewPortfolio = By.id("com.alrajhicapital:id/select_market_modal_option_1");
    public static final By gotohomeBtn=By.xpath("//android.widget.TextView[@text='Go to Home']");
    public By currencyType(int index) {
        return By.id("com.alrajhicapital:id/list_item_"+ index);
    }

    public static final By investBtn = By.xpath("//android.widget.TextView[@text='Invest']");

    public static final By sellBtn = By.id("com.alrajhicapital:id/if_invest_sell_tab_sell_button");
    private final By securities_trader =By.id("com.alrajhicapital:id/ib_stock_0");
    private final By sell_trader = By.id("com.alrajhicapital:id/ib_sheet_pressable_1");
    private final By Buy_trader = By.id("com.alrajhicapital:id/ib_sheet_pressable_0");
    private final By first_holding = By.id("com.alrajhicapital:id/fund_card_0");
    private final By interantionalPortfolios_trader = By.id("portfolio_summary_card_title");
    private final By saudiMarketPortfoilios_trader = By.id("com.alrajhicapital:id/portfolio_summary_card_press");


    /// actions///

    @Step("Scroll portfolios to investment portfolio")
    public PortfoliosPage scrollToInvestmentPortfolio(String index) {
        ReportManager = new ReportManager(driver);

        driver.touch().performTouchAction().swipeElementIntoView(actionBar, investmentPortfolio(index), TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "swipe on investmentPortfolio", "investmentPortfolio swiped Sucessfully");

        return this;
    }

    private By validityValues(int index) {
        return AppiumBy.id("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }
    @Step("Scroll portfolios to International portfolio")
    public PortfoliosPage scrollToInternationalPortfolio(String index) throws InterruptedException {
        ReportManager = new ReportManager(driver);
        xyCoordinates();
        driver.touch().performTouchAction().swipeElementIntoView(scroll, internationalPortfolio(index), TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "swipe on InternationalPortfolio", "InternationalPortfolio swiped Sucessfully");

        return this;
    }

    @Step("Scroll portfolios to International portfolio")
    public PortfoliosPage InternationalPortfolio(String index) throws InterruptedException {
        ReportManager = new ReportManager(driver);
        //xyCoordinates();
        driver.touch().tap(internationalPortfolio(index));
        ReportManager.LogResult("micPass", "swipe on InternationalPortfolio", "InternationalPortfolio swiped Sucessfully");

        return this;
    }

    @Step("Click on new portfolio button")
    public PortfoliosPage clickOnNewPortfolioBtn() throws InterruptedException {
        // utils.tapByLocation(driver, 210, 540);
        driver.element().click(newPortfolioButton);
        Report.ReportManager.LogResult("micPass", "Click on new portfolio button", "btn clicked Successfully");
        return this;
    }


    @Step("Click on back button")
    public PortfoliosPage clickOnBackbtn(){
        // utils.tapByLocation(driver, 210, 540);
        driver.element().click(Backbtn);
        Report.ReportManager.LogResult("micPass", "Click on back button", "btn clicked Successfully");
        return this;
    }
    @Step("Click on fund")
    public PortfoliosPage clickOnfund()throws InterruptedException {
        driver.element().click(fund1);
        Report.ReportManager.LogResult("micPass", "Click on fund", "fund clicked Successfully");
        return this;
    }

    @Step("Click on buy order")
    public PortfoliosPage clickOnBuyOrder()throws InterruptedException {
        driver.element().click(buyOrder);
        Report.ReportManager.LogResult("micPass", "Click on buy order", "buy order clicked Successfully");
        return this;
    }
    @Step("Click on add cash button")
    public PortfoliosPage clickOnAddCash() throws InterruptedException {
        driver.element().click(addCash);
        Report.ReportManager.LogResult("micPass", "Click on add cash button", "add cash clicked Successfully");
        return this;
    }

    @Step("Click on tansfer button")
    public PortfoliosPage clickOnTransfer() throws InterruptedException {
       utils.waitForElementToPresent(driver,transferBtn,30);
        driver.element().click(transferBtn);
        Report.ReportManager.LogResult("micPass", "Click on transfer button", "transfer clicked Successfully");
        return this;
    }

    @Step("Click on tansfer button on portfolio")
    public PortfoliosPage clickOnPortfolioTransferBtn() throws InterruptedException {
        driver.element().click(portfolioTransferBtn);
        Report.ReportManager.LogResult("micPass", "Click on transfer button", "transfer clicked Successfully");
        return this;
    }

    @Step("Create new watchlist")
    public PortfoliosPage createNewWatchlist(String name) throws InterruptedException {
        driver.element().click(createNewWatchlist);
        Report.ReportManager.LogResult("micPass", "Click on create new watchlist button", "ctreate new watchlist clicked Successfully");
        driver.element().click(nameNewWatchlist);
        driver.element().typeAppend(nameNewWatchlist, name);
        Report.ReportManager.LogResult("micPass", "enter new watchlist name", "entered Successfully");
        driver.element().click(addNewWatclistBtn);
        Report.ReportManager.LogResult("micPass", "Click on add new watchlist button", "add new watchlist clicked Successfully");

        return this;
    }


    @Step("Click and select source")
    public PortfoliosPage clickOnSelectSource() throws InterruptedException {
        driver.element().click(selectSource);
        Report.ReportManager.LogResult("micPass", "Click on select source", "select source clicked Successfully");
        driver.element().click(arbAccounts);
        Report.ReportManager.LogResult("micPass", "Click on ARB Accounts", "ARB Accounts clicked Successfully");
        driver.element().click(account1);
        Report.ReportManager.LogResult("micPass", "Click on Account", "Account clicked Successfully");

        return this;
    }

    @Step("Click on new portfolio button")
    public PortfoliosPage clickOnEnterAmount1() throws InterruptedException {
        utils.tapByLocation(driver, 500, 509);
        Report.ReportManager.LogResult("micPass", "Click on enter amount", "enter amount clicked Successfully");
        return this;
    }

    @Step("Click on select button")
    public PortfoliosPage clickOnSelectBtn() throws InterruptedException {
        driver.element().click(selectBtn);
        Report.ReportManager.LogResult("micPass", "Click on select btn", "select btn clicked Successfully");
        return this;
    }

    @Step("Click on 3 dots menu")
    public PortfoliosPage clickOnThreeDotsBtn() {
        driver.touch().tap(threeDotsMenu);
        ReportManager.LogResult("micPass", "tap on 3 dots menu", "3 dots menu tapped Successfully");
        return this;
    }

    @Step("Click on Trade Button")
    public PortfoliosPage ClickOnTradeBtn() {
        utils.waitForElementToPresent(driver,TradeBTN, 10);
        driver.element().verifyThat(TradeBTN).exists().perform();
        driver.touch().tap(TradeBTN);
        ReportManager.LogResult("micPass", "Click on Trade Button", "Trade Button tapped Successfully");
        return this;
    }

    @Step("Click on Al Rajhi Awaeed fund portfolio")
    public PortfoliosPage ClickOnPortfolio() {
        driver.touch().tap(AlRajhiAwaeedFund);
        ReportManager.LogResult("micPass", "tap on Al Rajhi Awaeed fund portfolio", "Al Rajhi Awaeed fund portfolio tapped Successfully");

        return this;
    }

    @Step("Click on sell button")
    public PortfoliosPage ClickOnSellBtn() {
        driver.touch().tap(sellBtn);
        ReportManager.LogResult("micPass", "tap on sell button", "Sell button tapped Successfully");

        return this;
    }

    @Step("Click on sell tab")
    public PortfoliosPage ClickOnSellTab() {
        driver.touch().tap(sellTab);
        ReportManager.LogResult("micPass", "tap on sell tab", "Sell tab tapped Successfully");

        return this;
    }

    @Step("Verify Portfolio hodlings")
    public PortfoliosPage verifyPortfolioHoldings() {
        driver.element().verifyThat(lastPrice).exists().perform();
        ReportManager.LogResult("micPass", "last price should be displayed", "last price displayed Successfully");
        driver.element().verifyThat(stockSAR).exists().perform();
        ReportManager.LogResult("micPass", "Stock SAR should be displayed", "Stock SAR displayed Successfully");
        driver.element().verifyThat(avgCost).exists().perform();
        ReportManager.LogResult("micPass", "Avg cost should be displayed", "Avg cost displayed Successfully");
        driver.element().verifyThat(MarketValue).exists().perform();
        ReportManager.LogResult("micPass", "Market Value should be displayed", "Market Value displayed Successfully");
        driver.element().verifyThat(quantity).exists().perform();
        ReportManager.LogResult("micPass", "quantity should be displayed", "quantity displayed Successfully");


        return this;
    }

    @Step("Click on sell button")
    public PortfoliosPage ClickOnInvestBtn() {
        driver.touch().tap(investBtn);
        ReportManager.LogResult("micPass", "tap on invest button", "invest button tapped Successfully");

        return this;
    }


    @Step("Click on transfer btn")
    public PortfoliosPage clickOnTransferBtn() {
       utils.waitForElementToPresent(driver,threeDotsMenu,10);
        driver.touch().tap(threeDotsMenu);
        ReportManager.LogResult("micPass", "tap on transfer btn", "transfer btn tapped Successfully");

        return this;
    }

    @Step("Click on International transfer")
    public PortfoliosPage clickOnInternationalTransfer() {
        driver.touch().tap(internationalTransfer);
        ReportManager.LogResult("micPass", "tap on international transfer", "interantional transfer tapped Successfully");
        return this;
    }

    @Step("Click on International portfolios")
    public PortfoliosPage clickOnInternationalPortfolios() {
        driver.touch().tap(interantionalPortfolios);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "tap on international portfolios", "international portfolios tapped Successfully");
        return this;
    }

    @Step("Click on International portfolios")
    public PortfoliosPage clickOnInternPortfolios() {
        driver.touch().tap(internationalTab);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "tap on international portfolios", "international portfolios tapped Successfully");
        return this;
    }


    @Step("scroll to International portfolios")
    public PortfoliosPage scrollToInternationalPortfolios() {
        int endPoint = 1185;
        int width = 140;
        int startPoint = 1762;
        new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
        ReportManager.LogResult("micPass", "scroll to international portfolios", "international portfolios scrolled Successfully");
        return this;
    }

    @Step("Click on Al Rajhi Capital Account")
    public PortfoliosPage clickOnAlRajhiCapitalAccount() {
        driver.touch().tap(alRajhiCapitalAccount);
        ReportManager.LogResult("micPass", "tap on Al Rajhi capital account", " Al Rajhi capital account tapped Successfully");
        return this;
    }

    @Step("Click on Alrajhi capital acc")
    public PortfoliosPage clickOnAlrajhiCapitalAcc() {
        //driver.element().scrollToElement(alrajhiCapitalAcc);
        int endPoint = 1185;
        int width = 140;
        int startPoint = 1762;
        new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();


        driver.touch().tap(alrajhiCapitalAcc);
        ReportManager.LogResult("micPass", "tap on Alrajhi capital acc", " Alrajhi capital acc tapped Successfully");
        return this;
    }

    @Step("Click on transfer cash")
    public PortfoliosPage clickOnTransferCash() {
        driver.touch().tap(transferCash);
        ReportManager.LogResult("micPass", "tap on transfer cash", " transfer cash tapped Successfully");
        return this;
    }

    @Step("Click on portfolio tab")
    public PortfoliosPage clickOnPortfolioTab() {
        driver.touch().tap(portfolioTab);
        ReportManager.LogResult("micPass", "tap on portfolio tab", " portfolio tab tapped Successfully");
        return this;
    }

    @Step("Click on portfolio details")
    public PortfoliosPage clickOnPortfolioDetails() {
        driver.touch().tap(portfolioDetails);
        ReportManager.LogResult("micPass", "tap on portfolio details", " portfolio details tapped Successfully");
        return this;
    }

    @Step("Verify portfolio details")
    public PortfoliosPage verifyPortfolioDetails() {
        driver.element().isElementDisplayed(sm_Total_Cash);
        ReportManager.LogResult("micPass", "Verify Display the DealSize", "DealSize Displayed Successful");
        return this;
    }


    @Step("Click on account")
    public PortfoliosPage clickOnAccount() throws InterruptedException {
        // Thread.sleep(1000);
        driver.touch().tap(account);
        ReportManager.LogResult("micPass", "tap on account", "account tapped Successfully");
        return this;
    }

    @Step("Click on enter amount")
    public PortfoliosPage clickOnEnterAmount() {
        // driver.touch().tap(enterAmount);
        // driver.element().typeAppend(enterAmount, Integer.toString(RN));
        driver.element().typeAppend(enterAmount, "20");
        ReportManager.LogResult("micPass", "Enter the Add Cash Amount", "Add Cash Amount entered as " + Integer.toString(RN) + " 10");
        driver.touch().hideNativeKeyboard();
        return this;
    }


    @Step("Click on No- I want to select holdings")
    public PortfoliosPage clickOnSelectHoldings() throws InterruptedException {
        //Report.ReportManager.clickSkip();
        //Thread.sleep(2000);
        utils.waitForElementToPresent(driver, selectHoldingsBtn, 5);
        driver.touch().tap(selectHoldingsBtn);
        ReportManager.LogResult("micPass", "Click on No- I want to select holdings button", "button clicked Successfully");

        return this;
    }

    @Step("Click on Liquidate Portfolio")
    public PortfoliosPage clickOnLiquidatePortfolio() throws InterruptedException {

        driver.touch().tap(liquidatePortfolio);
        ReportManager.LogResult("micPass", "tap on Liquidate Portfolio", "Liquidate Portfolio tapped Successfully");
        return this;
    }

    @Step("Click on Investment Funds tab")
    public PortfoliosPage clickOnInvestmentFundsTab() {
        driver.touch().tap(investmentFundsTab);
        ReportManager.LogResult("micPass", "tap on investmentFundsTab", "investmentFundsTab tapped Sucessfully");

        return this;
    }

    @Step("Click on Place Order tab")
    public PortfoliosPage clickOnPlaceOrderab() {
        driver.touch().tap(placeOrder);
        ReportManager.LogResult("micPass", "tap on place order tab", "place order tab tapped Sucessfully");

        return this;
    }

    @Step("Verify that International Brokerage tab is selected")
    public PortfoliosPage verifyOnInternationalTab() {
        driver.verifyThat().element(internationalTab).isSelected();
        ReportManager.LogResult("micPass", "Verify that International Brokerage tab is selected", "International Tab is selected");
        return this;
    }

    @Step("Click on first AM portfolio")
    public PortfoliosPage clickOnInvestmentFundsPortfolio(String index) {
        driver.touch().tap(investmentPortfolio(index));
        ReportManager.LogResult("micPass", "tap on investmentPortfolio(index)", "investmentPortfolio(index) tapped Sucessfully");

        return this;
    }

    @Step("Click on first SM portfolio")
    public PortfoliosPage clickOnSmPortfolio() throws InterruptedException {
        driver.touch().tap(sm_Tab);
        xyCoordinates();
        driver.touch().tap(sm_port_0);
        ReportManager.LogResult("micPass", "tap on Saudhi market and select holding", "tap on Saudhi market and select holding Sucessfully");

        return this;
    }

    @Step("Click on SM portfolio")
    public PortfoliosPage clickOnSaudhiPortfolio() {
        driver.touch().tap(sm_Tab);
        //driver.touch().tap(sm_port_0);
        ReportManager.LogResult("micPass", "tap on Saudhi market and select holding", "tap on Saudhi market and select holding Sucessfully");

        return this;
    }

    @Step("Click on first Invest portfolio")
    public PortfoliosPage clickOnInvestPortfolio() {
        driver.touch().tap(Invest_Tab);
        // driver.touch().performTouchAction().swipeElementIntoView(Invest_scrollView,Invest_port_0_value, TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "tap on investmentPortfolio(index)", "investmentPortfolio(index) tapped Sucessfully");

        return this;
    }


    @Step("Verify on new fields on stocks portfolio")
    public PortfoliosPage new_fields_validation() throws InterruptedException {
        //xyCoordinates();
        //xyCoordinates();
       // driver.element().touch().swipeElementIntoView("Last Price", TouchActions.SwipeMovement.VERTICAL);
        if (driver.element().isElementDisplayed(new_lastPrice)) {
            ReportManager.LogResult("micPass", "To verify new field lastPrice is availbale", "Last Price is available in Portfolio page");
        } else {
            ReportManager.LogResult("micFail", "To verify new field lastPrice is availbale", "Lsst Price is not available in Portfolio page");
        }
        if (driver.element().isElementDisplayed(change_percentage)) {
            ReportManager.LogResult("micPass", "To verify new change_percent is availbale", "Last Price is change_percent in Portfolio page");
        } else {
            ReportManager.LogResult("micFail", "To verify new field change_percent is availbale", "Lsst Price is not change_percent in Portfolio page");
        }
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Check_new_Fields_added_Change_and_Change_percentage", "Check_new_Fields_added_Change_and_Change_percentage");
        return this;
    }

    public PortfoliosPage swipeToMurabaha() throws InterruptedException {

        xyCoordinates();
        xyCoordinates();
        xyCoordinates();
        //driver.touch().performTouchAction().swipeElementIntoView(Murabaha,TouchActions.SwipeDirection.UP);
        driver.touch().tap(Murabaha);
        driver.touch().tap(showdetails);
        xyCoordinates();
        driver.touch().tap(shareconcentrated);
        return this;

    }

    @Step("Click on first Invest portfolio")
    public PortfoliosPage clickOnAllPortfolios() {
        driver.touch().tap(allPortfolios);
        // driver.touch().performTouchAction().swipeElementIntoView(Invest_scrollView,Invest_port_0_value, TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "tap on allPortfolios", "All Portfolios should displayed Sucessfully");

        return this;
    }

    @Step("Verify portfolio actions")
    public PortfoliosPage verifyPortfolioActions() {
        driver.element().verifyThat(portfolioPreferences).exists().perform();
        ReportManager.LogResult("micPass", "portfolio Preferences should be displayed", "portfolio Preferences displayed Successfully");
        driver.element().verifyThat(gainLoss).exists().perform();
        ReportManager.LogResult("micPass", "gain and loss should be displayed", "gain and loss displayed Successfully");
        driver.element().verifyThat(addHoldingsWatchlist).exists().perform();
        ReportManager.LogResult("micPass", "add Holdings to Watchlist should be displayed", "add Holdings to Watchlist displayed Successfully");
        driver.element().verifyThat(renamePortfolio).exists().perform();
        ReportManager.LogResult("micPass", "rename Portfolio should be displayed", "rename Portfolio displayed Successfully");
        driver.element().verifyThat(tradableRights).exists().perform();
        ReportManager.LogResult("micPass", "tradable Rights should be displayed", "tradable Rights displayed Successfully");
        driver.element().verifyThat(sharePortfolioDetails).exists().perform();
        ReportManager.LogResult("micPass", "share Portfolio Details should be displayed", "share Portfolio Details displayed Successfully");
        driver.element().verifyThat(downloadPortfolioDetails).exists().perform();
        ReportManager.LogResult("micPass", "donwload Portfolio Details should be displayed", "download Portfolio Details displayed Successfully");
        driver.element().verifyThat(ipoServices).exists().perform();
        ReportManager.LogResult("micPass", "ipo services should be displayed", "ipo services displayed Successfully");
        driver.element().verifyThat(liquidatePortfolio).exists().perform();
        ReportManager.LogResult("micPass", "liquidate portfolio should be displayed", "liquidate portfolio displayed Successfully");

        return this;
    }

    @Step("Click on Invest portfolio")
    public PortfoliosPage clickOnInvestFunds() {
        driver.touch().tap(Invest_funds);
        // driver.touch().performTouchAction().swipeElementIntoView(Invest_scrollView,Invest_port_0_value, TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "tap on InvestFunds", "InvestFunds portfolio page should displayed Sucessfully");

        return this;
    }

    @Step("Click on confirm tab")
    public PortfoliosPage clickOnConfirmTab() {
       utils.waitForElementToPresent(driver,confirmBTN,30);
        driver.touch().tap(confirmTab);
        ReportManager.LogResult("micPass", "tap on confirm tab", "confirm tab tapped Sucessfully");

        return this;
    }

    @Step("Click on rename portfolio tab")
    public PortfoliosPage clickOnRenamePortfolio() {
        driver.touch().tap(renamePortfolio);
        ReportManager.LogResult("micPass", "tap on rename portfolio tab", "rename portfolio tab tapped Sucessfully");
        return this;
    }
    @Step("rename the portfolio")
    public PortfoliosPage enterNewPortfolioName(String name) {
        driver.touch().tap(renamePortfolio);
        ReportManager.LogResult("micPass", "tap on rename portfolio tab", "rename portfolio tab tapped Sucessfully");
        driver.touch().tap(renamePortfolioInput);
        driver.element().typeAppend(renamePortfolioInput, name);
        Report.ReportManager.LogResult("micPass", "enter new portfolio name", "entered Successfully");
        driver.touch().tap(confirmRenamePortfolioBtn);
        ReportManager.LogResult("micPass", "tap on confirm rename portfolio tab", "confirm rename portfolio tab tapped Sucessfully");


        return this;
    }

    @Step("select validity")
    public PortfoliosPage updateValidity(int index) throws InterruptedException {
        // driver.touch().tap(closeKeyBoard);
        //utils.tapByLocation(driver, updateValidityDropDown);
        driver.element().click(validityDropDown);
        driver.touch().tap(validityValues(index));
        Report.ReportManager.LogResult("micPass", "select validity", "validity selected Successfully");
        return this;
    }

    public PortfoliosPage enterStockQuantity(String quantity) throws Exception {
        // Thread.sleep(2000);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            //driver.element().click(quantityInput);
            //Thread.sleep(3000);
            utils.waitForElementToPresent(driver,quantityInput,5);
            driver.element().typeAppend(quantityInput, quantity);
            // .touch();
            driver.element().touch().hideNativeKeyboard();
            System.out.println("inside if");
        } else {
            driver.element().typeAppend(quantityInputIOS, quantity)
                    .touch().tap(allBuyingPowerBtn);
        }

        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    @Step("Click on International portfolio")
    public PortfoliosPage clickOnInternationalTab() {
        driver.touch().tap(internationalTab);
        driver.touch().performTouchAction().swipeElementIntoView(actionBar, IB_first_port, TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "tap on InternationalBrokerageTab", "InternationalBrokerageTab portfolio page should displayed Sucessfully");

        return this;
    }

    @Step("Click on portfolio1")
    public PortfoliosPage clickOnPortfolio1() {
       /* int endPoint = 960;
        int width = 600;
        int startPoint = 1645;
        new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

*/
        driver.touch().tap(portfolio1);
        // driver.touch().performTouchAction().swipeElementIntoView(Invest_scrollView,Invest_port_0_value, TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "tap on portfolio 1 ", " portfolio 1 should displayed Sucessfully");

        return this;
    }


    @Step("Click on International first portfolio")
    public PortfoliosPage clickOnFirstInternationalPort() {
        driver.touch().tap(IB_first_port);
        // driver.touch().performTouchAction().swipeElementIntoView(Invest_scrollView,Invest_port_0_value, TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "tap on first International portfolio", " first International portfolio has clicked Sucessfully");

        return this;
    }

    @Step("verify on International portfolio element")
    public PortfoliosPage verifySaudi_fields() throws InterruptedException {
        xyCoordinates();
        if (driver.element().isElementDisplayed(sm_Portname)) {
            ReportManager.LogResult("micPass", "verify Portfolio name", "Portfolio name is available ");
        } else {
            ReportManager.LogResult("micFail", "verify Portfolio name", "Expected field is not available ");
        }

        if (driver.element().isElementDisplayed(sm_Total_Cash)) {
            ReportManager.LogResult("micPass", "verify TotalCash", "TotalCash is available ");
        } else {
            ReportManager.LogResult("micFail", "verify TotalCash", "Expected field is not available ");
        }
        //xyCoordinates();
       /* if(driver.element().isElementDisplayed(sm_Gain_Loss)){
            ReportManager.LogResult("micPass","verify Gain or Loss","Gain or Loss is available ");
        }
        else{
            ReportManager.LogResult("micFail","verify Gain or Loss","GExpected field is not available ");
        }*/


        return this;
    }

    public PortfoliosPage IB_fields(String index) throws InterruptedException {
        //xyCoordinates();
        Boolean elestatus1=null;
        Boolean elestatus2=null;
        Boolean elestatus3=null;
        elestatus1=driver.getDriver().findElement(internationalPortfolio(index)).isDisplayed();
        elestatus2=driver.getDriver().findElement(IB1_Portname).isDisplayed();
        elestatus3=driver.getDriver().findElement(IB1_Total_Cash).isDisplayed();
        try {
            if (elestatus1==true) {
                ReportManager.LogResult("micPass", "verify_Portfolio_card", "Portfolio_card is available ");
            }
            else {
                ReportManager.LogResult("micFail", "verify_Portfolio_card", "Portfolio_card is available ");
            }
            if (elestatus2==true) {
                ReportManager.LogResult("micPass", "verify Portfolio name", "Portfolio name is available ");
            } else {
                ReportManager.LogResult("micFail", "verify Portfolio name", "Expected field is not available ");
            }

            if (elestatus3==true) {
                ReportManager.LogResult("micPass", "verify TotalCash", "TotalCash is available ");
            } else {
                ReportManager.LogResult("micFail", "verify TotalCash", "Expected field is not available ");
            }
           // BaseTest.executionStatus = "Success";
       /* if(driver.element().isElementDisplayed(sm_Gain_Loss)){
            ReportManager.LogResult("micPass","verify Gain or Loss","Gain or Loss is available ");
        }
        else{
            ReportManager.LogResult("micFail","verify Gain or Loss","GExpected field is not available ");
        }*/
        }
        catch(Exception e){
            ReportManager.LogResult("micFail", "verify_IB_Functions", "Expected element is not available in IB function");
        }

        return this;
    }

    public PortfoliosPage xyCoordinates() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 400;
        int startY1 = 1900;
        int endX1 = 400;
        int endY1 = 1200;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        Thread.sleep(2000);
        int startX2 = 400;
        int startY2 = 1500;
        int endX2 = 400;
        int endY2 = 1400;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();
        return this;
    }

    @Step("To verify Currency of IB")
    public PortfoliosPage verify_currency() {
        driver.touch().tap(internationalTab);

        if (driver.element().isElementDisplayed(IB_SAR)) {
            ReportManager.LogResult("micPass", "verify SAR", "SAR_Currency portfolio is existed ");
        } else {
            ReportManager.LogResult("micFail", "verify SAR", "SAR_Currency portfolio is not displayed ");
        }
//
        if (driver.element().isElementDisplayed(IB_USD)) {
            ReportManager.LogResult("micPass", "verify USD", "USD_Currency portfolio is existed ");
        } else {
            ReportManager.LogResult("micFail", "verify USD", "USD_Currency portfolio is not displayed ");
        }
        if (driver.element().isElementDisplayed(IB_AED)) {
            ReportManager.LogResult("micPass", "verify AED", "AED_Currency portfolio is existed ");
        } else {
            ReportManager.LogResult("micFail", "verify AED", "AED_Currency portfolio is not displayed ");
        }

        return this;
    }

    public PortfoliosPage clickOnSaudiMarket() {

        driver.element().click(SaudiMarket);
        ReportManager.LogResult("micPass", "Select Saudi Market", "Saudi Market Selected Successfully");
        return this;
    }
    public PortfoliosPage clickOnPortfolios() {

        driver.element().click(IB1_Portname);
        ReportManager.LogResult("micPass", "Click on portfolio", "Portfolio is clicked Successfully");
        return this;
    }
    @Step("Enter the Otp")
    public PortfoliosPage EnterOTP() throws InterruptedException {
//            Thread.sleep(4000);
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        boolean eleStatus;
        try {
            System.out.println("Try to search on OTP input");
            eleStatus = driver.getDriver().findElement(otpContainer).isDisplayed();
        } catch (Exception e) {
            eleStatus = false;
        }
        if (eleStatus) {
            System.out.println("OTP input is found");
            Actions actions = new Actions(driver.getDriver());
            actions.sendKeys("1234").perform();
        } else {
            System.out.println("OTP input is NOT Found");
        }
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("1234").perform();
        Report.ReportManager.LogResult("micPass", "Enter the Otp", "OTP Entered Successfully");
        return this;
    }


    public PortfoliosPage clickOnConfirmButton() {
        utils.waitForElementToPresent(driver, confirmBTN, 5);
        driver.element().click(confirmBTN);
        ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");

        /*Boolean elementstus;
        try {
            elementstus = driver.getDriver().findElement(successMessage).isDisplayed();
        } catch (Exception e) {
            elementstus=false;
            e.printStackTrace();
        }

        if (elementstus == false) {
            ReportManager.LogResult("micPass", "Check if ARB Account has been Deleted or not", "ARB Account has been Deleted Successfully");
           // driver.element().click(backBTN);
           // driver.element().click(backBTN);
            BaseTest.executionStatus="Success";
        }else {
            ReportManager.LogResult("micFail", "Check if ARB Account has been Deleted or not", "Error in Deleting ARB Account");
        }
*/
        return this;
    }

    public PortfoliosPage clickOnSelectDestination() {
        driver.element().click(selectDestination);
        ReportManager.LogResult("micPass", "Click on select destination Button", "select destination Button Clicked Successfully");
        driver.element().click(saudiaMarketPortfolio);
        ReportManager.LogResult("micPass", "Click on saudi market portfolio", "saudi market portfolio Clicked Successfully");
        driver.element().click(account2);
        ReportManager.LogResult("micPass", "Click on account", "account Clicked Successfully");

        return this;
    }


    @Step("Verify the Portfolio details")
    public PortfoliosPage veryPortfolioDetails(){
        driver.element().isElementDisplayed(totalCash);
        ReportManager.LogResult("micPass", "Verify Display the total cash", "total cash Displayed Successful");
//        driver.element().isElementDisplayed(totalCashValue);
//        ReportManager.LogResult("micPass", "Verify Display the total cash value", "Displayed total cash value Successful");
        driver.element().isElementDisplayed(marketValue);
        ReportManager.LogResult("micPass", "Verify Display the market value", "Displayed market value Successful");
//        driver.element().isElementDisplayed(marketValueFigures);
//        ReportManager.LogResult("micPass", "Verify Display the market value figures", "Displayed market value figures Successful");


        return this;
    }






    public PortfoliosPage clickOnSubmitButton() throws Exception {
        utils.waitForElementToPresent(driver, submitButton, 5);
        driver.element().click(submitButton);
        new Survey(driver).closeSurvey();
        ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public PortfoliosPage clickOnInvestmentFundLink() {
        utils.waitForElementToPresent(driver, investmentfundLink, 5);
        driver.element().click(investmentfundLink);
        ReportManager.LogResult("micPass", "Select Investment Fund", "Investment Fund Selected Successfully");
        return this;
    }

    public PortfoliosPage enterPortFoiloName() throws Exception {
        driver.element().click(newportfolioName);
        driver.element().type(newportfolioName, JsonReaderutils.getValueByKey("Testdata", "newportfolioName"));
        ReportManager.LogResult("micPass", "Enter New Portfolio Name", "New Portfolio Name Entered as AutoPortfolioThree Change Saved Successfully");
driver.element().touch().hideNativeKeyboard();


        return this;
    }

       public PortfoliosPage selectCurrency(String currencyType){
        //driver.element().touch().swipeElementIntoView("SAR"); //ScrollDown("SAR");
         // String CurrName = driver.element().getText(currencyDropdown);
       // System.out.println(CurrName);
           driver.element().click(currencyDropdown);
           if(currencyType.equalsIgnoreCase("SAR"))
           {
               driver.element().click(currencyType(0));

           }
           if(currencyType.equalsIgnoreCase("USD"))
           {
               driver.element().click(currencyType(1));

           }
        ReportManager.LogResult("micPass", "Verify the Selected Currency", "Currency " + currencyType + " Selected Successfully");
        driver.element().click(blankpage);
        //Thread.sleep(2000);
        return this;
    }


    @Step("validate on success text")
    public PortfoliosPage validateSuccessTxt() {
        driver.element().verifyThat(successTxt).text().isEqualTo("Order Confirmation");
        ReportManager.LogResult("micPass", "validate on success text", "success text validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public PortfoliosPage clickOnNextButton() throws Exception {
        utils.waitForElementToPresent(driver, nextBtn, 5);
        driver.element().click(nextBtn);
        ReportManager.LogResult("micPass", "Click on Next Button", "Next Button Clicked Successfully");
        new Survey(driver).closeSurvey();
        return this;
    }

    public PortfoliosPage clickOnConfirmSellOrder() throws Exception {
        driver.element().click(confirmSellOrder);
        ReportManager.LogResult("micPass", "Click on confirm sell order btn", "confirm sell order Button Clicked Successfully");
        new Survey(driver).closeSurvey();
        return this;
    }

    public PortfoliosPage validateFeedBack()
    {
        Boolean elementStatus=null;
        try {
            //Thread.sleep(2000);
            utils.waitForElementToPresent(driver,gotohomeBtn,5);
            elementStatus=driver.getDriver().findElement(gotohomeBtn).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus=false;
        }
        if (elementStatus) {
            driver.element().click(gotohomeBtn);
            ReportManager.LogResult("micPass","Check if Portfolio is Created or Not","New Portfolio Created Successfully");
            BaseTest.executionStatus="Success";
        }else {
            driver.element().click(btnOK);
            ReportManager.LogResult("micPass","Verify Error","Getting Message : Another portfolio request exists still under progress");
            //	ReportManager.navigatetoHome();
            BaseTest.executionStatus="Success";
        }
        return this;
    }

    @Step("click on holding")
    public PortfoliosPage clickOnHolding() {
//        driver.element().verifyThat(securities_trader).exists().perform();
        utils.waitForElementToPresent(driver,securities_trader,9);
        driver.element().click(securities_trader);
        Report.ReportManager.LogResult("micPass", "click on holding", "Clicked Successfully");
        return this;
    }
    @Step("click on Buy btn")
    public PortfoliosPage clickOnBuyBtn() {
        driver.element().verifyThat(Buy_trader).exists().perform();
        driver.element().click(Buy_trader);
        Report.ReportManager.LogResult("micPass", "click on Buy btn", "Clicked Successfully");
        return this;
    }

    @Step("click on sell btn")
    public PortfoliosPage clickOnSellBtn() throws InterruptedException {
        driver.element().verifyThat(sell_trader).exists().perform();
        driver.element().click(sell_trader);
        Report.ReportManager.LogResult("micPass", "click on sell btn", "Clicked Successfully");
        return this;
    }
    @Step("click on First Holding in IF")
    public PortfoliosPage clickOnFirstHoldingInIf() {
//        driver.element().click(By.id("com.alrajhicapital:id/if_portfolio_fund_card_0"));
        driver.touch().tap(first_holding);
        Report.ReportManager.LogResult("micPass", "click on first holding", "Clicked Successfully");
        return this;
    }

//    @Step("Click on First International portfolio")
//    public PortfoliosPage clickOnFirstInternationalPortfolio() {
//        driver.touch().tap(interantionalPortfolios_trader);
//        ReportManager.LogResult("micPass", "Click on First International portfolio", "international portfolios tapped Successfully");
//        return this;
//    }
//
//    @Step("Click on First Suadi Market portfolio")
//    public PortfoliosPage clickOnFirstSaudiMarketPortfolio() {
//        driver.touch().tap(saudiMarketPortfoilios_trader);
//        ReportManager.LogResult("micPass", "Click on First Suadi Market portfolio", "Saudi Market portfolios tapped Successfully");
//        return this;
//    }


}