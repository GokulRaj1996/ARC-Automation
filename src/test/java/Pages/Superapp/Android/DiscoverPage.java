package Pages.Superapp.Android;

import Helper.utils;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import com.shaft.gui.element.TouchActions.SwipeDirection;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class DiscoverPage {

    Report.ReportManager ReportManager;
    SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public DiscoverPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    public static final By exploreMarkets = By.id("com.alrajhicapital:id/sm_explore_market_text");

    private final By gotItBtn = By.id("com.alrajhicapital:id/Got_it");
    public final static By availableCash1 = AppiumBy.accessibilityId("Available Cash");
    private final By searchBar = By.id("com.alrajhicapital:id/saudi_search_bar_press");
    private final By internationalPortfolios = By.id("com.alrajhicapital:id/ib_my_portfolios");
    private final By scrollView = AppiumBy.className("android.widget.ScrollView");
    private final By goToMashoura = By.id("com.alrajhicapital:id/go_to_mashorah");
    private final By localfinance = By.id("com.alrajhicapital:id/pills_picker_6");
    private final By applyLocalBrokerageFinancing = By.id("com.alrajhicapital:id/lbf_apply");
    public static final By giftTab = By.xpath("//android.widget.TextView[@text='Gift']");

    private final By popular_purification = By.id("com.alrajhicapital:id/popular_Purification");
    private final By ib_cashTransferBtn = By.id("com.alrajhicapital:id/popular_cash_transfer");
    private final By internalTransferBtn = By.id("com.alrajhicapital:id/ucm_cash_transfer_sheet_internal_transfer_option");
    private final By myPortfoliosInvestFundBtn = By.id("com.alrajhicapital:id/if_my_portfolios");
    private final By exploreStocksIB = By.id("com.alrajhicapital:id/popular_explore_stocks");
    //private final By exploreFunds = By.id("com.alrajhicapital:id/if_explore_funds");
    //private final By exploreFunds = By.id("com.alrajhicapital:id/if_explore_funds");
    private final By exploreFunds = By.xpath("//android.widget.TextView[@text='Explore Funds']");
    private final By exploreStocksSaudi = By.id("com.alrajhicapital:id/popular_explore_market");
    private final By inviteFriends = AppiumBy.id("com.alrajhicapital:id/popular_invite_friends");
    private final By alertBtn = By.id("com.alrajhicapital:id/popular_Alerts");
    private final By mySuitabilityBtn = By.id("com.alrajhicapital:id/popular_my_suitability");
    private final By donationsBtn = By.id("com.alrajhicapital:id/extras_donations");
    private final By smartInvestBtn = By.id("com.alrajhicapital:id/popular_smart_investment");
    public final static By availableCash = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press' and @text='Available Cash']");
    public final static By scroller = By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[47]/android.widget.ScrollView");
    private final static By IB_port_0 = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0");
    private final static By IB_explore = By.id("com.alrajhicapital:id/popular_explore_stocks");
    //    private final static By IB_explore = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/ib_explore_stocks\"]");
    private final static By sm_nomuc_subscribe = By.id("com.alrajhicapital:id/popular_nomuc_subscription");
    public static final By discoverBtn = By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By searchInput = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    public static final By settings = By.id("com.alrajhicapital:id/avatar_press");
    public final static By donations = By.id("com.alrajhicapital:id/popular_Donations");
    //public final static By purification = By.id("com.alrajhicapital:id/popular_Purification");
    // public final static By aboutUs = By.id("com.alrajhicapital:id/popular_About us");
    public final static By aboutUs = By.id("com.alrajhicapital:id/popular_about_us");
    // public final static By stocks = By.id("com.alrajhicapital:id/discover_stocks");
    public final static By alerts = By.id("com.alrajhicapital:id/popular_Alerts");
    public final static By dividentList = By.id("com.alrajhicapital:id/DividendsList");
    // public final static By myPortfolios = By.id("com.alrajhicapital:id/popular_My portfolios");
    public final static By myPortfolios = By.id("com.alrajhicapital:id/if_my_portfolios_text");
    // public final static By smartInvestmet = By.id("com.alrajhicapital:id/discover_smart_investment");
    //public final static By sm_MyPortfolios = By.id("com.alrajhicapital:id/sm_my_portfolios");
    public final static By sm_MyPortfolios = By.id("com.alrajhicapital:id/sm_my_portfolios");
    public final static By MyPortfoliosButton = By.id("com.alrajhicapital:id/sm_my_portfolios_text");
    public final static By sm_ExploreMarket = By.id("com.alrajhicapital:id/popular_explore_market");
    public final static By Research_reports = By.id("com.alrajhicapital:id/popular_research_reports");
    public final static By sm_stocks_alerts = By.id("com.alrajhicapital:id/popular_stocks_alerts");
    public final static By sm_portfolio_reporting = By.id("com.alrajhicapital:id/popular_portfolio_reporting");
    public final static By sm_tradable_rights = By.id("com.alrajhicapital:id/popular_tradable_rights");
    //  public final static By sm_holdings_transfer = By.id("com.alrajhicapital:id/sm_holdings_transfer");
    public final static By sm_holdings_transfer = By.id("com.alrajhicapital:id/popular_holdings_transfer");
    public final static By sm_zakat_calculator = By.id("com.alrajhicapital:id/popular_zakat_calculator");
    public final static By sm_portfolio_preferences = By.id("com.alrajhicapital:id/popular_portfolio_preferences_3");
    public final static By sm_ipo_poarequest = By.id("com.alrajhicapital:id/popular_ipo_services");
    public final static By if_tab = By.id("com.alrajhicapital:id/discover_pill_if");
    public final static By ib_tab = By.id("com.alrajhicapital:id/discover_pill_ib");
    public final static By if_my_portfolios = By.id("com.alrajhicapital:id/if_my_portfolios");
    public final static By if_explore_funds = By.id("com.alrajhicapital:id/popular_explore_funds");
    public final static By if_auto_subscription = By.id("com.alrajhicapital:id/popular_auto_subscription");
    public final static By if_dividend_list = By.id("com.alrajhicapital:id/popular_dividend_list");
    public final static By if_monthly_investment = By.id("com.alrajhicapital:id/popular_monthly_investment");
    public final static By if_holdings_transfer = By.id("com.alrajhicapital:id/popular_if_holdings_transfer");
    public final static By if_my_suitability = By.id("com.alrajhicapital:id/popular_my_suitability");
    public final static By if_cancel_portfolios = By.id("com.alrajhicapital:id/popular_cancel_portfolios");
    public final static By if_reports = By.id("com.alrajhicapital:id/popular_reporting");
    public final static By go_to_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    public final static By rm_faqs = By.id("com.alrajhicapital:id/rm_faqs");
    public final static By ib_my_portfolios = By.id("com.alrajhicapital:id/popular_my_portfolios");
    public final static By ib_explore_stocks = By.id("com.alrajhicapital:id/popular_explore_stocks");
    public final static By ib_go_to_classical_dashboard = By.id("com.alrajhicapital:id/popular_redirect_to");
    public final static By ib_about_our_brokrage = By.id("com.alrajhicapital:id/popular_about_our_brokerage");
    public final static By lms_apply = By.id("com.alrajhicapital:id/popular_apply");
    public final static By lms_track_my_application = By.id("com.alrajhicapital:id/popular_track_my_application");
    public final static By lms_my_suitability = By.id("com.alrajhicapital:id/popular_my_suitability");
    public final static By extras_purification = By.id("com.alrajhicapital:id/popular_purification");
    public final static By extras_customer_care = By.id("com.alrajhicapital:id/popular_customer_care");
    public final static By extras_family_member = By.id("com.alrajhicapital:id/popular_family_members");
    public final static By extras_about_us = By.id("com.alrajhicapital:id/popular_about_us");
    public final static By extras_shariah_list = By.id("com.alrajhicapital:id/popular_shariah_list");
    public final static By extras_invite_friends = By.id("com.alrajhicapital:id/popular_invite_friends");
    public final static By extras_donations = By.id("com.alrajhicapital:id/popular_donations");
    public final static By extras_HistoricalReport = By.id("com.alrajhicapital:id/popular_historical_view_report");
    public final static By dis_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    public static final By skipBtn = By.id("com.alrajhicapital:id/skip");
    public static final By gotitBTN = By.id("com.alrajhicapital:id/Got_it");
    //    private final static By IB_port_0 = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0");
    //  private final static By IB_explore = By.id("com.alrajhicapital:id/ib_explore_stocks");
    WebDriverWait wait = new WebDriverWait((WebDriver) driver, Duration.ofSeconds(10000));
    private final static By Gotit = By.id("com.alrajhicapital:id/Got_it");
    //private final static By IB_explore = By.id("com.alrajhicapital:id/ib_explore_stocks");
    private final By growth = By.id("com.alrajhicapital:id/if_investment_plan_screen_strategy_radio_0");
    private final By growthAmount = By.id("com.alrajhicapital:id/if_investment_plan_screen_amount_input");
    private final By Proceed = By.id("com.alrajhicapital:id/proceed");
    private final By performanceForcast = AppiumBy.accessibilityId("Performance Forecast");
    private final By next = By.id("com.alrajhicapital:id/next");
    private final By viewMore = AppiumBy.accessibilityId("View More");
    private final By apply = By.id("com.alrajhicapital:id/popular_apply");
    private final By brokeragecontinue = By.id("com.alrajhicapital:id/lms_intro_continue_button");
    private final By brokerageApply = By.id("com.alrajhicapital:id/lms_select_product_apply_button");
    private final By platinumApply = By.id("com.alrajhicapital:id/lms_select_product_apply_button");
    private final By investmentTab = By.id("com.alrajhicapital:id/pills_picker_3");
    private final By viewMore_Investment = By.id("com.alrajhicapital:id/if_view_more_text");
    private final By viewMore_SM = By.id("com.alrajhicapital:id/sm_view_more");
    private final By internationalTab = By.id("com.alrajhicapital:id/pills_picker_4");
    private final By searchButton = By.xpath("//android.widget.TextView[@content-desc=\"Button\" and @resource-id=\"com.alrajhicapital:id/s\"]");
    private final By horizontalView = By.xpath("//android.widget.HorizontalScrollView");
    private final By powerOfAttorney_SM = By.id("com.alrajhicapital:id/popular_po_a_request");
    private final By crowdFundTab = By.id("com.alrajhicapital:id/pills_picker_5");
    private final By viewMore_IF = By.id("com.alrajhicapital:id/if_view_more");
    private final By tickerChart = By.id("com.alrajhicapital:id/popular_ticker_chart");
    private final By localBrokearegTab = By.id("com.alrajhicapital:id/pills_picker_3");
    public final static By ib_Tab = By.id("com.alrajhicapital:id/pills_picker_4");
    public final static By sm_Tab = By.id("com.alrajhicapital:id/pills_picker_2");
    public final static By Stock_Dividend = By.id("com.alrajhicapital:id/popular_stocks_dividend");

    public final static By lfs_Tab = By.id("com.alrajhicapital:id/pills_picker_6");
    //  private final By saudi_ViewMoreBtn =By.xpath("(//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/view_item\"])[29]");
    public final static By if_Tab = By.id("com.alrajhicapital:id/pills_picker_3");
    public final By extras = By.id("com.alrajhicapital:id/pills_picker_7");

    public By Discover_Product(int index) {
        return By.id("com.alrajhicapital:id/pills_picker_" + index);
    }

    public final By cf_Portfolio = By.id("com.alrajhicapital:id/popular_my_portfolio");
    public final By cf_explore_fund = By.id("com.alrajhicapital:id/popular_explore_funds");

    public final By viewMore_Extras = By.id("com.alrajhicapital:id/e_view_more");
    public final By discover_Searchbar = By.id("com.alrajhicapital:id/app_bar_search");
    public final By discover_title = By.id("com.alrajhicapital:id/app_bar_title");
    public final By discover_product = By.id("com.alrajhicapital:id/discover-section-title-Products");
    public final By discover_divlist = By.id("com.alrajhicapital:id/popular_dividend_list_text");
    public final By discover_donation = By.id("com.alrajhicapital:id/popular_donations_text");
    public final By discover_alert = By.id("com.alrajhicapital:id/popular_alerts_text");
    public final By discover_sm_port = By.id("com.alrajhicapital:id/sm_my_portfolios_text");

    private final By cancel = By.xpath("//android.widget.TextView[@content-desc=\"Button\" and @text=\"\uE930\"]");
//    private static final By saudi_AllStocksTab = By.id("com.alrajhicapital:id/pills_picker_0");
    private static final By saudiMarketTab = By.id("com.alrajhicapital:id/pills_picker_2");
    public static final By investmentCalculatorText = By.id("com.alrajhicapital:id/popular_investment_calculator_text");
    public static final By initialInvestmentButton = By.xpath("(//android.widget.TextView[@content-desc='Button'])[6]");
    public static final By additiveButton = By.xpath("(//android.widget.TextView[@content-desc='Button'])[8]");
    public static final By downloadIcon = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    /// Actions ///
    ///
    ///
    @Step("Click on Saudi Market Tab")
    public DiscoverPage clickOnSaudiMarketTab() {
        utils.waitForElementToPresent(driver, saudiMarketTab, 10);
        driver.element().click(saudiMarketTab);
        ReportManager.LogResult("micPass", "Click on Saudi Market Tab", "Clicked Successfully");
        return this;
    }
    /// ////////////////////////////
    @Step("Click on invite friends")
    public DiscoverPage clickOnInviteFriends() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().performTouchAction().swipeElementIntoView(scrollView, inviteFriends, SwipeDirection.DOWN)
                    .tap(inviteFriends);
        } else {
            driver.touch().tap(inviteFriends);
        }
        Report.ReportManager.LogResult("micPass", "click on invite friends", "invite friends Clicked Successfully");
        return this;
    }

    @Step("Click on Saudi Market nomuc")
    public DiscoverPage clickOnSaudiNOMUC() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(sm_nomuc_subscribe);
        } else {
            driver.touch().tap(sm_nomuc_subscribe);
        }
        Report.ReportManager.LogResult("micPass", "Click on Saudi Market nomuc", "Click on Saudi Market nomuc Clicked Successfully");
        return this;
    }

//    @Step("Click on Saudi Market Tab")
//    public DiscoverPage clickOnSaudiMarketTab() throws InterruptedException {
//        utils.waitForElementToPresent(driver,sm_Tab,10);
//        driver.element().verifyThat(sm_Tab).exists().perform();
//        driver.touch().tap(sm_Tab);
//        Report.ReportManager.LogResult("micPass", "Click on Saudi Market Tab", "Clicked Successfully");
//        return this;
//    }
//    @Step("Click on Saudi Market Tab")
//    public DiscoverPage clickOnSaudiMarketTab() throws InterruptedException {
//        // Dismiss overlays if present
//        if (driver.element().isElementDisplayed(gotItBtn)) {
//            driver.touch().tap(gotItBtn);
//        }
//        // Optionally swipe to bring the tab into view
//        // utils.MoveToByCoordinates(driver, ...); // if needed
//
//        // Wait for the tab to be present
//        utils.waitForElementToPresent(driver, sm_Tab, 20);
//        driver.element().verifyThat(sm_Tab).exists().perform();
//        driver.touch().tap(sm_Tab);
//        Report.ReportManager.LogResult("micPass", "Click on Saudi Market Tab", "Clicked Successfully");
//        return this;
//    }

    @Step("Click on Saudi Market nomuc")
    public DiscoverPage clickOnSaudiNOMUCSubscribe() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(sm_nomuc_subscribe);
        } else {
            driver.touch().tap(sm_nomuc_subscribe);
        }
        Report.ReportManager.LogResult("micPass", "Click on Saudi Market nomuc", "Click on Saudi Market nomuc Clicked Successfully");
        return this;
    }

    @Step("Click on Tradable Rights")
    public DiscoverPage clickOnTradableRights() {
        driver.touch().tap(sm_tradable_rights);
        Report.ReportManager.LogResult("micPass", "click on Alert button", "Alert button Clicked Successfully");
        return this;
    }

    @Step("Click on ViewMore on Investment Tab")
    public DiscoverPage clickOnViewMore_Product() {
        driver.touch().tap(viewMore_Investment);
        Report.ReportManager.LogResult("micPass", "click on Alert button", "Alert button Clicked Successfully");
        return this;
    }

    @Step("Click on trader mode alert button")
    public DiscoverPage clickOnDiscoverAlert() {
        driver.touch().tap(discover_alert);
        Report.ReportManager.LogResult("micPass", "click on Alert button", "Alert button Clicked Successfully");
        return this;
    }

    @Step("Click on My portfolios")
    public DiscoverPage clickOnMyPortfoliosBtn() {
        driver.touch().tap(MyPortfoliosButton);
        Report.ReportManager.LogResult("micPass", "click on My portfolios button", "My portfolios button Clicked Successfully");
        return this;
    }
//need
    @Step("Click on Investement Tab")
    public DiscoverPage clickOnInvestmentTab() throws InterruptedException {
//        driver.element().touch().swipeElementIntoView(sm_Tab, investmentTab, SwipeDirection.LEFT);
//        driver.touch().performTouchAction().swipeElementIntoView("Investment Funds", TouchActions.SwipeMovement.HORIZONTAL);
        utils.MoveToByCoordinates(driver,833, 289,154, 299);
        driver.touch().tap(investmentTab);
        utils.MoveToByCoordinates(driver,159, 299,987, 299);
        Report.ReportManager.LogResult("micPass", "click on InvestmentTab button", "InvestmentTab button Clicked Successfully");
        return this;
    }

    @Step("Click on CrowdFund Tab")
    public DiscoverPage clickOnCrowdFundTab() throws InterruptedException {
//        new SettingsPage(driver).clickOnProfileBtn();
//        Thread.sleep(2000);
//        new TopBar(driver).clickOnBackBtn();
//        Thread.sleep(2000);
        utils.MoveToByCoordinates(driver,924, 289,48, 270);
        utils.MoveToByCoordinates(driver,977, 294,154, 294);
        utils.waitForElementToPresent(driver, crowdFundTab, 10);
        driver.touch().tap(crowdFundTab);
        utils.MoveToByCoordinates(driver,106, 299,987, 303);
        utils.MoveToByCoordinates(driver,135, 299,982, 303);
        Report.ReportManager.LogResult("micPass", "click on CrowdFund Tab button", "CrowdFund Tab button Clicked Successfully");
        return this;
    }

    @Step("Click on Gift tab")
    public DiscoverPage clickOnGiftTab() {
        driver.touch().tap(giftTab);
        Report.ReportManager.LogResult("micPass", "tap on gift tab", "gift tab Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


//    @Step("Click on LocalBrokerage Tab")
//    public DiscoverPage clickOnLocalBrokerageTab() throws InterruptedException {
////        driver.element().touch().swipeElementIntoView(horizontalView, localBrokearegTab, SwipeDirection.RIGHT);
//        utils.MoveToByCoordinates(driver,924, 289,48, 270);
//        utils.MoveToByCoordinates(driver,977, 294,154, 294);
//
//        utils.waitForElementToPresent(driver, localBrokearegTab, 10);
//        driver.touch().tap(localBrokearegTab);
//
//        utils.MoveToByCoordinates(driver,106, 299,987, 303);
//        utils.MoveToByCoordinates(driver,135, 299,982, 303);
//
//        Report.ReportManager.LogResult("micPass", "click on LocalBrokerageTab button", "LocalBrokerageTab button Clicked Successfully");
//        return this;
//    }
    @Step("Click on LocalBrokerage Tab")
    public DiscoverPage clickOnLocalBrokerageTab() throws InterruptedException {
        int maxSwipes = 5;
        int swipeCount = 0;
        boolean isTabVisible = false;

        while (swipeCount < maxSwipes) {
            try {
                if (driver.element().isElementDisplayed(localBrokearegTab)) {
                    isTabVisible = true;
                    break;
                }
            } catch (Exception e) {
            }
            utils.MoveToByCoordinates(driver, 924, 289, 48, 270);
            Thread.sleep(500);
            swipeCount++;
        }

        if (isTabVisible) {
            utils.waitForElementToPresent(driver, localBrokearegTab, 10);
            driver.touch().tap(localBrokearegTab);
            Report.ReportManager.LogResult("micPass", "click on LocalBrokerageTab button", "LocalBrokerageTab button Clicked Successfully");
        } else {
            Report.ReportManager.LogResult("micFail", "click on LocalBrokerageTab button", "LocalBrokerageTab button NOT found after swiping");
            throw new RuntimeException("LocalBrokerageTab not found after swiping");
        }
        return this;
    }
//    @Step("Click on LocalBrokerage Tab")
//    public DiscoverPage clickOnLocalBrokerageTab() {
//        utils.waitForElementToPresent(driver, localBrokearegTab, 10);
//        driver.element().click(localBrokearegTab);
//        ReportManager.LogResult("micPass", "click on LocalBrokerageTab button", "Clicked Successfully");
//        return this;
//    }
    @Step("Click on International Tab Tab")
    public DiscoverPage clickOnInternationalTab() throws InterruptedException {
        try {
//            driver.element().touch().swipeElementIntoView(horizontalView, internationalTab, SwipeDirection.RIGHT);
            utils.MoveToByCoordinates(driver,833, 289,154, 299);

        } catch (Exception e) {
            driver.element().click(investmentTab);
            utils.MoveToByCoordinates(driver,159, 299,987, 299);

        }
        driver.touch().tap(internationalTab);
        utils.MoveToByCoordinates(driver,159, 299,987, 299);
        Report.ReportManager.LogResult("micPass", "click on InternationalTab button", "InternationalTab button Clicked Successfully");
        return this;
    }

    public DiscoverPage clickOnInternational() throws InterruptedException {
        Boolean elementStatus = null;
        try {

            utils.MoveToByCoordinates(driver,833, 289,154, 299);
            utils.waitForElementToPresent(driver, ib_Tab, 5);
            elementStatus = driver.getDriver().findElement(ib_Tab).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;

        }
        if (elementStatus == false) {
            System.out.println("Entered into IF statment, SearchInput Not display click on Search Button ");

            driver.element().click(ib_Tab);
            utils.MoveToByCoordinates(driver,159, 299,987, 299);
        } else {
            driver.element().click(ib_Tab);
            utils.MoveToByCoordinates(driver,159, 299,987, 299);
        }
        return this;
    }

    @Step("Click on brokerageContinue ")
    public DiscoverPage brokerageContinue() throws InterruptedException {
        Thread.sleep(3000);
//        utils.waitForElementToPresent(driver, brokeragecontinue, 10);
        driver.element().click(brokeragecontinue);
//        driver.touch().tap(brokeragecontinue);
        Report.ReportManager.LogResult("micPass", "click on brokerageContinue", "brokerageContinue button Clicked Successfully");
        return this;
    }

    @Step("Click on Saudi Holding Transfer ")
    public DiscoverPage clickOnSaudiHoldingTransfer() {
        driver.touch().tap(sm_holdings_transfer);
        Report.ReportManager.LogResult("micPass", "click on Saudi Holding Transfer", "Saudi Holding Transfer button Clicked Successfully");
        return this;
    }

    @Step("Click on CF Portfolio ")
    public DiscoverPage clickOnCFPortfolio() {
        // driver.touch().tap(cf_Portfolio);
        Report.ReportManager.LogResult("micPass", "click on cf_Portfolio", "cf_Portfolio  Clicked Successfully");
        return this;
    }

    @Step("Click on brokerageApply ")
    public DiscoverPage brokerageApply() {
        driver.touch().tap(brokerageApply);
        Report.ReportManager.LogResult("micPass", "click on brokerageContinue", "brokerageContinue button Clicked Successfully");
        return this;
    }

    @Step("Click on platinumApply ")
    public DiscoverPage platinumApply() {
        utils.waitForElementToPresent(driver, platinumApply, 10);
        driver.touch().tap(platinumApply);
        Report.ReportManager.LogResult("micPass", "click on brokerageContinue", "brokerageContinue button Clicked Successfully");
        return this;
    }


    @Step("Click on Alert button")
    public DiscoverPage clickOnAlertBtn() {
        utils.waitForElementToPresent(driver, alertBtn, 50);
        driver.touch().tap(alertBtn);
        Report.ReportManager.LogResult("micPass", "click on Alert button", "Alert button Clicked Successfully");
        return this;
    }

    @Step("Click on smart invest button")
    public DiscoverPage clickOnSmartInvestBtn() throws InterruptedException {
        utils.MoveToByCoordinates(driver,958,886,96,867);
        driver.touch().tap(smartInvestBtn);
        Report.ReportManager.LogResult("micPass", "Click on smart invest button", "Smart invest button Clicked Successfully");
        return this;
    }
    @Step("Click on Stock_Dividend button")
    public DiscoverPage clickOnStockDividend() throws InterruptedException {
        utils.MoveToByCoordinates(driver,958,886,96,867);
        driver.touch().tap(Stock_Dividend);
        Report.ReportManager.LogResult("micPass", "Click on Stock_Dividend button", "Stock_Dividend button Clicked Successfully");
        return this;
    }
    @Step("Click On Investment Calculator Text")
    public DiscoverPage clickOnInvestmentCalculatorText() throws InterruptedException {
        utils.MoveToByCoordinates(driver,958,886,96,867);
        driver.touch().tap(investmentCalculatorText);
        Report.ReportManager.LogResult("micPass", "Click on Investment Calculator button", "Investment Calculator button Clicked Successfully");
        return this;
    }
    @Step("Click the first button for Initial Investment")
    public DiscoverPage clickInitialInvestmentButton() {
        utils.waitForElementToPresent(driver, initialInvestmentButton, 10);
        driver.element().click(initialInvestmentButton);
        Report.ReportManager.LogResult("micPass", "Click Initial Investment Button", "Initial Investment clicked successfully");
        return this;
    }
    @Step("Click the Additive Button")
    public DiscoverPage clickAdditiveButton() {
        utils.waitForElementToPresent(driver, additiveButton, 10);
        driver.element().click(additiveButton);
        Report.ReportManager.LogResult("micPass", "Click Additive Button", "Additive Button clicked successfully");
        return this;
    }
    @Step("Click the download/save icon")
    public DiscoverPage clickDownloadIcon() {
        utils.waitForElementToPresent(driver, downloadIcon, 10);
        driver.element().click(downloadIcon);
        Report.ReportManager.LogResult("micPass", "Click Download Icon", "Download icon clicked successfully");
        return this;
    }

    @Step("Click on donations button")
    public DiscoverPage clickOnDonationsBtn() {
        driver.touch().tap(donationsBtn);
        Report.ReportManager.LogResult("micPass", "Click on donations button", "donations button Clicked Successfully");
        return this;
    }

    @Step("Click on My Suitability button")
    public DiscoverPage clickOnMySuitabilityBtn() {
        driver.touch().tap(mySuitabilityBtn);
        Report.ReportManager.LogResult("micPass", "Click on My Suitability button", "My Suitability button Clicked Successfully");
        return this;
    }

    @Step("Click on explore stocks Saudi Market")
    public DiscoverPage clickOnExploreSaudiStocksIOS() throws InterruptedException {
        driver.touch().tap(exploreStocksSaudi);
        Report.ReportManager.LogResult("micPass", "click on explore stocks", "explore stocks Btn Clicked Successfully");
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("Click on explore stocks Saudi Market")
    public DiscoverPage clickOnExploreSaudiStocks() throws InterruptedException {
        utils.MoveToByCoordinates(driver,958,886,96,867);
        driver.element().click(exploreStocksSaudi);
        Report.ReportManager.LogResult("micPass", "click on explore stocks", "explore stocks Btn Clicked Successfully");
        Report.ReportManager.clickSkip();
        return this;
    }


    @Step("Click on explore stocks international")
    public DiscoverPage clickOnExploreStocksBtn() {
        driver.element().click(exploreStocksIB);
        Report.ReportManager.LogResult("micPass", "click on explore stocks", "explore stocks Btn Clicked Successfully");
        return this;
    }

    @Step("Click on explore funds")
    public DiscoverPage clickOnExploreFundsBtn() throws InterruptedException {
        driver.element().click(exploreFunds);
      //  ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on explore funds", "explore funds Btn Clicked Successfully");
        return this;
    }

    public DiscoverPage clickOnMySuitablityBtn() throws InterruptedException {
        driver.touch().tap(if_my_suitability);
        Report.ReportManager.clickSkip();
        Report.ReportManager.LogResult("micPass", "click on explore funds", "explore funds Btn Clicked Successfully");
        return this;
    }

    @Step("Click on explore stocks international")
    public DiscoverPage clickOnExploreStocksBtnIOS() throws InterruptedException {
        driver.touch().tap(exploreStocksIB);
        Report.ReportManager.LogResult("micPass", "click on explore stocks", "explore stocks Btn Clicked Successfully");
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("Click on My investment portfolios")
    public DiscoverPage clickOnMyInvestmentPortfoliosBtn() {
        driver.touch().tap(myPortfoliosInvestFundBtn);
        Report.ReportManager.LogResult("micPass", "click on my portfolios", "my portfolios Btn Clicked Successfully");
        return this;
    }

    @Step("Click on Got it button")
    public DiscoverPage clickOnGotItBtn() {
        driver.touch().tap(gotItBtn);
        Report.ReportManager.LogResult("micPass", "tap on got it Btn", "got it Btn Clicked Successfully");
        return this;
    }

    @Step("Click on Internal Transfers")
    public DiscoverPage clickOnInternalCTransfersBtn() {
        driver.touch().tap(internalTransferBtn);
        Report.ReportManager.LogResult("micPass", "tap on internal transfers button", "internal transfer button is tapped Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }
//doubt
    @Step("Click on apply local finance button")
    public DiscoverPage scrollAndClickOnApplyLocalFinanceBtn() throws InterruptedException {

        driver.element().click(applyLocalBrokerageFinancing);
        Report.ReportManager.LogResult("micPass", "tap on apply local finance Btn", "apply local finance Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on apply local finance button")
    public DiscoverPage clickOnApplyLocalFinanceBtn() throws InterruptedException {
        clickOnLocalBrokerageTab();
        driver.touch().tap(applyLocalBrokerageFinancing);
        Report.ReportManager.LogResult("micPass", "tap on apply local finance Btn", "apply local finance Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on apply local finance button")
    public DiscoverPage clickOnGotit() {
        driver.touch().tap(Gotit);
        Report.ReportManager.LogResult("micPass", "tap on Gotit", "Gotit button Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on My international portfolios")
    public DiscoverPage scrollAndClickOnMyIntPortfolios() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().performTouchAction().swipeElementIntoView(scrollView, internationalPortfolios, SwipeDirection.RIGHT)
                    .tap(internationalPortfolios);
            driver.touch().performTouchAction().swipeElementIntoView("International Brokerage", TouchActions.SwipeMovement.HORIZONTAL);
        } else {
            driver.touch().tap(internationalPortfolios);
        }
        Report.ReportManager.LogResult("micPass", "tap on my international portfolios Btn", "my international portfolios Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Click on Murabha portfolios")
    public DiscoverPage scrollAndClickOnApply() throws InterruptedException {
        driver.touch().performTouchAction().swipeElementIntoView(scrollView, apply, SwipeDirection.DOWN)
                .tap(apply);
        Report.ReportManager.LogResult("micPass", "tap on my Murabha portfolios Btn", "Murabha portfolios Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    public DiscoverPage click_SM_Portfolio() {
        try {
            driver.element().click(sm_MyPortfolios);
            ReportManager.LogResult("micPass", "Click the Portfolio", "Sm_Portfolio is displayed");
            Report.ReportManager.clickSkip();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public DiscoverPage Click_DiscoverTab() {
        try {
            driver.element().click(discoverBtn);
            ReportManager.clickGotit();
            ReportManager.LogResult("micPass", "Verify Click on DiscoverTab from Home", "Successfully Clicked on DiscoverTab from Home");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click on DiscoverTab from Home", "Error Clicked on DiscoverTab from Home");
        }
        return this;
    }

    public DiscoverPage verify_SearchBarPresent() {
        try {
            Boolean elementStatus = null;
            try {
                //Thread.sleep(5000);
                utils.waitForElementToPresent(driver, searchBar, 5);
                elementStatus = driver.getDriver().findElement(searchBar).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                elementStatus = false;

            }
            if (elementStatus == false) {
                System.out.println("Entered into IF statment, SearchInput Not display click on Search Button ");
                driver.element().click(searchButton);
            }
            if (driver.element().isElementDisplayed(searchInput)) {
                if (driver.element().isElementClickable(searchInput))
                    ReportManager.LogResult("micPass", "Verify Display the SearchBar and Clickable", "Successfully Display the Search Bar and its Clickable");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the SearchBar and Clickable", "Error Display the Search Bar and its Clickable");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public DiscoverPage verify_DisplayRequiredTabs_Discover() {
        try {
            if (driver.element().isElementDisplayed(settings))
                ReportManager.LogResult("micPass", "Verify Display the Settings Button Under Discover", "Successfully Display the Settings Button Under Discover");
            if (driver.element().isElementDisplayed(donations))
                ReportManager.LogResult("micPass", "Verify Display the Donation Button Under Discover", "Successfully Display  the Donation Button Under Discover");
            if (driver.element().isElementDisplayed(alerts))
                ReportManager.LogResult("micPass", "Verify Display the Stock Alerts Button Under Discover", "Successfully Display the Stock Alerts Button Under Discover");
            if (driver.element().isElementDisplayed(popular_purification))
                ReportManager.LogResult("micPass", "Verify Display the Purification Button Under Discover", "Successfully Display the Purification Button Under Discover");
            utils.waitForElementToPresent(driver, aboutUs, 5);
            if (driver.element().isElementDisplayed(aboutUs))
                ReportManager.LogResult("micPass", "Verify Display the ABoutUs Button Under Discover", "Successfully Display the AboutUs Button Under Discover");
            if (driver.element().isElementDisplayed(dividentList))
                ReportManager.LogResult("micPass", "Verify Display the DividentList Button Under Discover", "Successfully Display  the DividentList Button Under Discover");

            if (driver.element().isElementDisplayed(myPortfolios))
                ReportManager.LogResult("micPass", "Verify Display the MyPortfolios Button Under Discover", "Successfully Display  the MyPortfolios Button Under Discover");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under Discover", "Error Display RequiredTabs Under Discover");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public DiscoverPage verify_DisplayRequiredTabs_SaudiMarket() {
        try {

//            if (driver.element().isElementDisplayed(sm_MyPortfolios))
//                ReportManager.LogResult("micPass", "Verify Display the sm_MyPortfolios Button Under SaudiMarket", "Successfully Display the sm_MyPortfolios Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_holdings_transfer))
                ReportManager.LogResult("micPass", "Verify Display the sm_holdings_transfer Button Under SaudiMarket", "Successfully Display the sm_holdings_transfer Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_stocks_alerts))
                ReportManager.LogResult("micPass", "Verify Display the sm_stocks_alerts Button Under SaudiMarket", "Successfully Display the sm_stocks_alerts Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_portfolio_reporting))
                ReportManager.LogResult("micPass", "Verify Display the sm_portfolio_reporting Button Under SaudiMarket", "Successfully Display the sm_portfolio_reporting Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_tradable_rights))
                ReportManager.LogResult("micPass", "Verify Display the sm_tradable_rights Button Under SaudiMarket", "Successfully Display the AboutUs Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_ipo_poarequest))
                ReportManager.LogResult("micPass", "Verify Display the sm_ipo_poarequest Button Under SaudiMarket", "Successfully Display  the sm_ipo_poarequest Button Under SaudiMarket");
            utils.MoveToByCoordinates(driver,958,886,96,867);
            if (driver.element().isElementDisplayed(sm_portfolio_preferences))
                ReportManager.LogResult("micPass", "Verify Display the sm_portfolio_preferences Button Under SaudiMarket", "Successfully Display  the sm_portfolio_preferences Button Under SaudiMarket");
            if (driver.element().isElementDisplayed(sm_ExploreMarket)) ;
            ReportManager.LogResult("micPass", "Verify Display the sm_ExploreMarket Button Under SaudiMarket", "Successfully Display  the sm_ExploreMarket Button Under SaudiMarket");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under SaudiMarket", "Error Display RequiredTabs Under SaudiMarket");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public DiscoverPage verify_DisplayRequiredTabs_InvestmentFunds() {
        try {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            if (driver.element().isElementDisplayed(if_my_portfolios))
                ReportManager.LogResult("micPass", "Verify Display the if_my_portfolios Button Under InvestmentFunds", "Successfully Display the if_my_portfolios Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_explore_funds)) ;
            ReportManager.LogResult("micPass", "Verify Display the if_explore_funds Button Under InvestmentFunds", "Successfully Display  the if_explore_funds Button Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_auto_subscription))
                ReportManager.LogResult("micPass", "Verify Display the if_auto_subscription Button Under InvestmentFunds", "Successfully Display the if_auto_subscription Button Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_dividend_list))
                ReportManager.LogResult("micPass", "Verify Display the if_dividend_list Button Under InvestmentFunds", "Successfully Display the if_dividend_list Button Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_holdings_transfer))
                ReportManager.LogResult("micPass", "Verify Display the if_holdings_transfer Button Under InvestmentFunds", "Successfully Display the if_holdings_transfer Button Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_my_suitability))
                ReportManager.LogResult("micPass", "Verify Display the if_my_suitability Button Under InvestmentFunds", "Successfully Display the if_my_suitability Button Under InvestmentFunds");
            if (driver.element().isElementDisplayed(if_cancel_portfolios))
                ReportManager.LogResult("micPass", "Verify Display the if_cancel_portfolios Button Under InvestmentFunds", "Successfully Display  the if_cancel_portfolios Button Under InvestmentFunds");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under InvestmentFunds", "Error Display RequiredTabs Under InvestmentFunds");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public DiscoverPage verify_DisplayRequiredTabs_Al_Rajhi_Mashorah() {
        try {
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1 = 530;
            int startY1 = 1869;
            int endX1 = 552;
            int endY1 = 900;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            if (driver.element().isElementDisplayed(go_to_mashorah))
                ReportManager.LogResult("micPass", "Verify Display the go_to_mashorah Button Under Al_Rajhi_Mashorah ", "Successfully Display the go_to_mashorah Under Al_Rajhi_Mashorah ");
            if (driver.element().isElementDisplayed(rm_faqs)) ;
            ReportManager.LogResult("micPass", "Verify Display the rm_faqs Button Under Al_Rajhi_Mashorah ", "Successfully Display  the if_explore_funds Button Under rm_faqs ");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under Al_Rajhi_Mashorah ", "Error Display RequiredTabs Under Al_Rajhi_Mashorah ");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public DiscoverPage verify_DisplayRequiredTabs_IB() {
        try {
//            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
//            driver.element().touch().swipeElementIntoView("About our Brokerage", TouchActions.SwipeMovement.VERTICAL);
            if (driver.element().isElementDisplayed(ib_my_portfolios))
                ReportManager.LogResult("micPass", "Verify Display the ib_my_portfolios Button Under IB", "Successfully Display the ib_my_portfolios Under IB");
            if (driver.element().isElementDisplayed(ib_explore_stocks)) ;
            ReportManager.LogResult("micPass", "Verify Display the ib_explore_stocks Button Under IB", "Successfully Display  the ib_explore_stocks Button Under IB");
            if (driver.element().isElementDisplayed(ib_go_to_classical_dashboard))
                ReportManager.LogResult("micPass", "Verify Display the ib_go_to_classical_dashboard Button Under IB", "Successfully Display the ib_go_to_classical_dashboard Button Under IB");
            if (driver.element().isElementDisplayed(ib_about_our_brokrage))
                ReportManager.LogResult("micPass", "Verify Display the ib_about_our_brokrage Button Under IB", "Successfully Display the ib_about_our_brokrage Button Under IB");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under IB", "Error Display RequiredTabs Under IB");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public DiscoverPage verify_DisplayRequiredTabs_LocalBrokerage() {
        try {
//            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

//            driver.element().touch().swipeElementIntoView("Apply", TouchActions.SwipeMovement.VERTICAL);
            if (driver.element().isElementDisplayed(lms_apply))
                ReportManager.LogResult("micPass", "Verify Display the lms_apply Button Under LocalBrokerage", "Successfully Display the lms_apply Under LocalBrokerage");
            if (driver.element().isElementDisplayed(lms_track_my_application)) ;
            ReportManager.LogResult("micPass", "Verify Display the lms_track_my_application Button Under LocalBrokerage", "Successfully Display  the lms_track_my_application Button Under LocalBrokerage");
            if (driver.element().isElementDisplayed(lms_my_suitability))
                ReportManager.LogResult("micPass", "Verify Display the lms_my_suitability Button Under LocalBrokerage", "Successfully Display the lms_my_suitability Button Under LocalBrokerage");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under LocalBrokerage", "Error Display RequiredTabs Under LocalBrokerage");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public DiscoverPage verify_DisplayRequiredTabs_Extras() {
        try {

            driver.element().touch().swipeElementIntoView("Holistic View Report", TouchActions.SwipeMovement.VERTICAL);
            if (driver.element().isElementDisplayed(extras_purification))
                ReportManager.LogResult("micPass", "Verify Display the extras_purification Button Under Extras", "Successfully Display the extras_purification Under Extras");
            if (driver.element().isElementDisplayed(extras_about_us)) ;
            ReportManager.LogResult("micPass", "Verify Display the extras_about_us Button Under Extras", "Successfully Display  the extras_about_us Button Under Extras");
            if (driver.element().isElementDisplayed(extras_customer_care))
                ReportManager.LogResult("micPass", "Verify Display the extras_customer_care Button Under Extras", "Successfully Display the extras_customer_care Button Under Extras");
            if (driver.element().isElementDisplayed(extras_invite_friends))
                ReportManager.LogResult("micPass", "Verify Display the extras_invite_friends Button Under Extras", "Successfully Display the extras_invite_friends Button Under Extras");
            if (driver.element().isElementDisplayed(extras_shariah_list))
                ReportManager.LogResult("micPass", "Verify Display the extras_shariah_list Button Under Extras", "Successfully Display the extras_shariah_list Button Under Extras");
          /*  driver.element().touch().swipeElementIntoView("Donations", TouchActions.SwipeMovement.VERTICAL);
            if (driver.element().isElementDisplayed(extras_donations))*/
            ReportManager.LogResult("micPass", "Verify Display the extras_donations Button Under Extras", "Successfully Display the extras_donations Button Under Extras");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the RequiredTabs Under Extras", "Error Display RequiredTabs Under Extras");
        }
        BaseTest.executionStatus = "success";
        return this;
    }

    public DiscoverPage clickOnShariahList() {
        // driver.element().touch().swipeElementIntoView("Shariah List", TouchActions.SwipeMovement.VERTICAL);
        driver.element().click(extras_shariah_list);
        ReportManager.LogResult("micPass", "Click On Shariah List", "Clicked On Shariah List Successfull");
        return this;
    }

    public DiscoverPage clickOnIBMyPortfolio() {
        try {
            driver.element().click(internationalPortfolios);
            ReportManager.LogResult("micPass", "Click on Internation Portfolio", "International Portfolio page is displayed");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public DiscoverPage xyCoordinates() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 200;
        int endY1 = 10;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        Thread.sleep(2000);
        int startX2 = 523;
        int startY2 = 1900;
        int endX2 = 500;
        int endY2 = 15;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();
        return this;
    }

    public DiscoverPage xyCoordinates_IF() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 200;
        int endY1 = 10;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        return this;
    }
    public DiscoverPage xyCoordinates_Up() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());


        int startX1 = 200;
        int startY1 = 10;
        int endX1 = 523;
        int endY1 = 1900;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        driver.element().click(cancel);
        return this;
    }
    public DiscoverPage click_IB_row0() {
        try {
            driver.element().click(IB_port_0);
            ReportManager.LogResult("micPass", "Click the Portfolio", "row0 has selected ");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public DiscoverPage click_IB_explore_stocks() {
        try {
            //Thread.sleep(2000);
            //xyCoordinates();
            driver.element().performTouchAction().swipeElementIntoView(scrollView, IB_explore, SwipeDirection.DOWN);
            driver.element().click(IB_explore);
            ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Click explore_stocks", "explore stock has clicked");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click explore_stocks", "explore stock is not clicked");
            e.printStackTrace();
        }
        return this;
    }

    public DiscoverPage click_sm_explore_stocks() {
        try {
            //xyCoordinates();
            driver.element().click(viewMore_SM);
            driver.element().click(sm_ExploreMarket);
            ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Click explore_stocks", "explore stock has clicked");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click explore_stocks", "explore stock is not clicked");
            e.printStackTrace();
        }
        return this;
    }

    public DiscoverPage clickGotit() throws InterruptedException {
        Thread.sleep(3000);
        //final By gotitBTN = By.id("com.alrajhicapital:id/Got_it");
        driver.element().click(gotitBTN);
        return this;
    }

    public DiscoverPage clickMyPortfolios() throws InterruptedException {
        utils.waitForElementToPresent(driver, myPortfolios, 20);
        driver.element().click(myPortfolios);
        return this;


    }

    public DiscoverPage clickonMyPortfolio() throws InterruptedException {
//        driver.touch().tap(viewMore_SM);
        driver.element().click(sm_MyPortfolios);
        ReportManager.LogResult("micPass", "Click My portfolios", "Portfolio page should be displayed");
        Thread.sleep(3000);
        ReportManager.clickSkip();
        return this;
    }

    public DiscoverPage clickonSaudiMarketViewMoreBtn(){
        driver.touch().tap(viewMore_SM);
        ReportManager.LogResult("micPass", "Click on saudi market view more btn", "saudi market view more btn clicked successfully");
        return this;
    }

    @Step("Click on explore markets under saudi market view more btn")
    public DiscoverPage clickOnExploreMarket() {
        driver.element().click(exploreMarkets);
        ReportManager.LogResult("micPass", "Click on explore market btn", "Clicked the explore market successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    public DiscoverPage xyCoordinates1() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 200;
        int endY1 = 10;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        Thread.sleep(2000);
        int startX2 = 523;
        int startY2 = 1900;
        int endX2 = 500;
        int endY2 = 15;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();
        int startX3 = 523;
        int startY3 = 1900;
        int endX3 = 500;
        int endY3 = 15;
        touchAction.longPress(PointOption.point(startX3, startY3))
                .moveTo(PointOption.point(endX3, endY3))
                .release()
                .perform();
        return this;
    }

    @Step("Click on Investment Reports")
    public DiscoverPage clickOnReports_InvestmendFund() throws InterruptedException {

        driver.touch().swipeElementIntoView(if_reports, SwipeDirection.UP);
        driver.element().click(if_reports);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on if_reports", "if_reports Btn Clicked Successfully");
        return this;
    }

    @Step("Click on Hisyorical View Reports")
    public DiscoverPage clickOnHistoricalViewReports() throws InterruptedException {
        driver.touch().swipeElementIntoView("Historical View Repor", TouchActions.SwipeMovement.VERTICAL);
        driver.element().click(extras_HistoricalReport);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on extras_HistoricalReport", "extras_HistoricalReport Btn Clicked Successfully");
        return this;
    }

    @Step("Move to Top of the DiscoverPage")
    public DiscoverPage moveToTop() {
        driver.element().touch().swipeElementIntoView("Popular", TouchActions.SwipeMovement.VERTICAL);
        System.out.println("Moved to Top");
        return this;
    }

    @Step("Click on My investment portfolios")
    public DiscoverPage performanceChart() throws InterruptedException {
        Thread.sleep(500);
        driver.element().click(growth);
        Thread.sleep(500);
        driver.element().click(growthAmount);
        driver.touch().hideNativeKeyboard();
        driver.element().typeAppend(growthAmount, "1000");
        Thread.sleep(500);
        // driver.element().click(growth);
        driver.element().click(Proceed);


        if (driver.element().isElementDisplayed(next)) {
            Report.ReportManager.LogResult("micPass", "verify Performance forcast", "Performance forcast is displayed successfully");
        } else {
            Report.ReportManager.LogResult("micFail", "verify Performance forcast", "Performance forcast is Not displayed");
        }

        return this;
    }

    @Step("Click on smart invest button")
    public DiscoverPage clickOnSmartInvest() throws InterruptedException {
        // Thread.sleep(2000);
        //xyCoordinates();
        //  Thread.sleep(4000);
        driver.element().touch().swipeElementIntoView(scrollView, smartInvestBtn, SwipeDirection.DOWN);
        utils.waitForElementToPresent(driver, smartInvestBtn, 5);
        driver.element().verifyThat(smartInvestBtn).exists().perform();
        driver.touch().tap(smartInvestBtn);
        Report.ReportManager.LogResult("micPass", "Click on smart invest button", "Smart invest button Clicked Successfully");
        return this;
    }

    @Step("Click on my saudi portfolios")
    public DiscoverPage clickOnMySaudiPortfolios() {
        driver.element().verifyThat(sm_MyPortfolios).exists().perform();
        driver.touch().tap(sm_MyPortfolios);
        Report.ReportManager.LogResult("micPass", "Click on my saudi portfolios", "Clicked Successfully");
        return this;
    }

    @Step("Click on Product btn")
    public DiscoverPage clickOnProduct(String product) throws Exception {
        utils.waitForElementToPresent(driver, Discover_Product(0), 20);
        switch (product) {
            case "Saudi": {
                utils.waitForElementToPresent(driver, Discover_Product(0), 10);
                driver.touch().tap(Discover_Product(0));
                Report.ReportManager.LogResult("micPass", "tap on Saudi btn", "btn Clicked Successfully");
                break;
            }
            case "Robo": {
                utils.waitForElementToPresent(driver, Discover_Product(1), 10);
                driver.touch().tap(Discover_Product(1));
                Report.ReportManager.LogResult("micPass", "tap on Robo btn", "btn Clicked Successfully");
                break;
            }
            case "International": {
                utils.waitForElementToPresent(driver, Discover_Product(2), 10);
                driver.touch().tap(Discover_Product(2));
                Report.ReportManager.LogResult("micPass", "tap on International btn", "btn Clicked Successfully");
                break;
            }

            case "LocalBrokerage": {
                driver.touch().tap(Discover_Product(2));
                utils.waitForElementToPresent(driver, Discover_Product(3), 10);

                driver.touch().tap(Discover_Product(3));
                Report.ReportManager.LogResult("micPass", "tap on Local Brokerage btn", "btn Clicked Successfully");
                break;
            }
            default:
                Report.ReportManager.LogResult("micPass", "tap on footer trade btn", "btn Clicked Successfully");
        }
        return this;
    }

    public DiscoverPage click_SM_Report() {
        try {
            driver.element().click(sm_portfolio_reporting);
            ReportManager.LogResult("micPass", "Click the SM_Reporting", "Sm_Reporting page is displayed");
            Report.ReportManager.clickSkip();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public DiscoverPage clickOnExtras() {
        try {

//            driver.element().touch().swipeElementIntoView(horizontalView, extras, SwipeDirection.RIGHT);
            utils.MoveToByCoordinates(driver,944, 299,77, 299);
            utils.MoveToByCoordinates(driver,958, 308,91, 299);
            utils.MoveToByCoordinates(driver,953, 299,77, 303);
            driver.element().click(extras);
            utils.MoveToByCoordinates(driver,106, 303,973, 299);
            utils.MoveToByCoordinates(driver,91, 308,963, 308);
            utils.MoveToByCoordinates(driver,144, 299,963, 294);
//            driver.element().click(viewMore_Extras);
            ReportManager.LogResult("micPass", "Click the SM_Reporting", "Sm_Reporting page is displayed");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public DiscoverPage verifydiscoverscreen() {
        try {
            //driver.element().touch().swipeElementIntoView(horizontalView,extras,SwipeDirection.RIGHT);
            driver.element().verifyThat(discover_Searchbar).exists();
            driver.element().verifyThat(discover_title).exists();
            driver.element().verifyThat(discover_product).exists();
            driver.element().verifyThat(discover_sm_port).exists();
            driver.element().verifyThat(discover_divlist).exists();
            driver.element().verifyThat(discover_alert).exists();
            driver.element().verifyThat(discover_donation).exists();
            driver.element().verifyThat(sm_Tab).exists();
            driver.element().verifyThat(if_Tab).exists();
            driver.element().verifyThat(ib_Tab).exists();
            ReportManager.LogResult("micPass", "Click the SM_Reporting", "Sm_Reporting page is displayed");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }
}
