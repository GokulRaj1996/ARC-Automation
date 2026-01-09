package Pages.Superapp.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.sl.In;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import Report.ReportManager;
import org.openqa.selenium.Dimension;
import org.testng.Assert;

import java.time.Duration;

public class HomePage {

    ////// constructor //////
    SHAFT.GUI.WebDriver driver;

    public HomePage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    public static Double Total_PortFolio_Value_Normal;
    public static double Total_PortFolio_Value_Trader;
    ////// locators //////
    private final By totalCash = AppiumBy.accessibilityId("com.alrajhicapital:id/summary_total_cash_value");
    private final By marketValue = AppiumBy.accessibilityId("com.alrajhicapital:id/summary_market_value_amount");
    private final By totalPortfolioValue = AppiumBy.accessibilityId("com.alrajhicapital:id/summary_total_portfolios_value_container");
    private final By TotalTraderPortfolioValue = AppiumBy.accessibilityId("com.alrajhicapital:id/summary_total_portfolios_value_container");
    public static final By productDropDown = By.id("com.alrajhicapital:id/select_product_press");
    private final By transferBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");
    private final By transactionsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_2");
    private final By more_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_3");
    private final By allProducts_HolisticViewReport = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_0");
    private final By allProducts_applyFinance = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_1");
    private final By allProducts_SaudiMarketReport = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_2");
    private final By allProducts_MutualFunds = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_3");
    private final By allProducts_ProductSubscription = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_4");
    private final By cancel_Button = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_cancel");
    private final By saudi_HolisticViewReport = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_0");
    private final By saudi_applyFinance = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_1");
    private final By saudi_MarketReport = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_2");
    private final By saudi_NOMU_Activation = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_3");
    private final By saudi_ProductSubscription = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_4");
    private final By iF_HolisticViewReport = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_0");
    private final By iF_MutualFundsReport = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_1");
    private final By iF_DividentList = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_2");
    private final By iF_MonthlyInvestment = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_3");
    private final By iB_HolisticViewReport = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_0");
    private final By iB_GoToClassicView = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_1");
    private final By iB_AboutInternational = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_2");
    private final By robo_GoToRobo = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_0");
    private final By robo_FAQ = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_1");
    private final By portfolio_report = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_1");
    private final By portfolio_Preferences = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_1");
    private final By portfolio_gainloss = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_2");
    private final By portfolio_watchlist = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_3");
    private final By portfolio_rename = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_4");
    private final By portfolio_tradable = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_5");
    private final By portfolio_sharedetails = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_6");
    private final By portfolio_download = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_7");
    private final By portfolio_IPO = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_8");
    private final By portfolio_liquidate = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_9");

    private final By marketStatusBar = AppiumBy.accessibilityId("com.alrajhicapital:id/market_status_main_container");
    private final By marketFeed = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_market_data_refresh_button\"]");
    private final By addCashBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_0");
    private final By saudhiMarket = AppiumBy.accessibilityId("Saudi Market");
    private final By withdrawBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");
    private final By saudiCard = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_saudi_market_item");
    private final By saudiMarketToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_saudi_market_toggle");
    private final By investCard = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_investment_funds_item");
    private final By investToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_investment_funds_toggle");
    private final By internationalCard = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_international_brokerage_item");
    private final By internationalToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_international_brokerage_toggle");
    private final By mashorahCard = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_alrajhi_mashorah_item");
    private final By homeFooterBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
    private final By portfolioFooterBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_1");
    private final By tasiTab = AppiumBy.xpath("//XCUIElementTypeStaticText[@label='TASI']");
    private final By numacab = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"NOMUC\"]");
    private final By tradeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/home_trade_button");
    private final By subscribeFundsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_button_1");
    private final By watchlistFooterBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_3");
    private final By productsFooterBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    private final By profileIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_avatar_icon");
    private final By sideMenu = By.xpath("//android.widget.TextView[@text='']");
    private final By settings = By.xpath("//android.widget.TextView[@text='Settings']");
    private final By arbAccountsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account");
    private final By clientInfoIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/avatar_press");
    private final By investFundsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/if_pill");
    private final By saudiMarketTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_pill");
    private final By portfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_0");
    private final By Avatar = AppiumBy.accessibilityId("com.alrajhicapital:id/avatar_press");
    private final By Logout = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_logout");
    private final By confirmLogout = AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_logout_sheet_confirm_button");
    private final By viewResearchReports_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_reports_view_more_press");
    private final By allPortfolios_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolios_press");
    private final By viewPDFBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/view_pdf_0");
    private final By totalBalance_Txt = AppiumBy.accessibilityId("com.alrajhicapital:id/total_balance2");
    private final By totalBalance_value = AppiumBy.accessibilityId("com.alrajhicapital:id/summary_total_portfolios_value_container");
    private final By marketValue_value = AppiumBy.accessibilityId("com.alrajhicapital:id/summary_market_value_amount");
    private final By goToMashorah_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/go_to_mashorah");
    private final By canelMashorah_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_cancel");
    private final By Done_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolios_done_btn");
    private By investPortfoliosCards(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/home_if_portfolio_card_" + index);
    }
    private By fundsList(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/product_item_" + index);
    }

    private By saudiPortfoliosCard(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/home_sm_portfolio_card_" + index);

    }

    private By selectPortfolioCard(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/home_portfolio_card_view_" + index);
    }

    private final By firstInvestPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/home_if_portfolio_card_0");
    private final By exploreTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
    private final By newsViewMoreBtn = AppiumBy.accessibilityId("homepage_news_view_more_press");
    private final By saudiTopStocksViewMoreBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_top_stockspress");
    private final By scrollView = By.xpath("//android.widget.ScrollView");
    private final By saudiMarketCard = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
    private final By customizeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/customize_button");
    private final By watchlistDragBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/customize_item_label_watchlists");
    private final By portfolioDragBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/customize_item_label_portfolios");
    private final By mokafaaDragBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/customize_item_label_mokafaa");
    private final By saveCustomizeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/save");
    private final By marketPriceBar = AppiumBy.accessibilityId("com.alrajhicapital:id/market_status_main_container");
    private final By watchlistHomeText = AppiumBy.accessibilityId("com.alrajhicapital:id/home_watchlists__text");
    private final By subscriptionPlan = AppiumBy.accessibilityId("com.alrajhicapital:id/subscription_bar_container");
    private final By internationalTab = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_pill");
    public static final By robo_Subscribe = AppiumBy.accessibilityId("com.alrajhicapital:id/subscribe_button_robo");
    private final By aiRajhiMashorahTab = AppiumBy.accessibilityId("com.alrajhicapital:id/rm_pill");
    private final By crowdFundPortfolio_name = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_card_pressable");
    private final By totalCash_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/cash_value");
    private final By viewMoreMarketNews_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_news_view_more_press");
    private final By appbarTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");
    private final By threeDot_trader_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/three_dots_watchlist");
    private final By portfolio_tab= AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_2");
    private final By reporting= AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_0");
    private final By createnew_portfolio= AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_1");
    private final By portfolio_preferences= AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_2");
    private final By tradable_rights= AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_4");
    private final By IPO_Services= AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_three_dots_button_5");
    private final By Portfolio1= AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_1");
    private final By apply_finance= AppiumBy.accessibilityId("com.alrajhicapital:id/button_2");
    private final By back_barbtn= AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    private final By report_tab= AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");
    private final By transfer_tab= AppiumBy.accessibilityId("com.alrajhicapital:id/button_0");
    private final By addcash_trader= AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_button");
    private final By Manageauto= AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_0");
    private final By shareportfolio= AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_1");
    private final By downportfolio= AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_2");
    private final By disable_portfolio= AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_3");
    private final By dividend_list= AppiumBy.accessibilityId("com.alrajhicapital:id/button_2");
    private final By ok_btn= AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By GotoClassical= AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_0");
    private final By aboutinternational_trader= AppiumBy.accessibilityId("com.alrajhicapital:id/button_2");
    private final By FAQs= AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_0");
    private final By dots = By.xpath("(//XCUIElementTypeOther[@name='com.alrajhicapital:id/pressable_item'])[5]");
    private final By graph= AppiumBy.accessibilityId("com.alrajhicapital:id/l");
    private final By plchart= AppiumBy.accessibilityId("com.alrajhicapital:id/sm_p_l_chart");
    private final By month1= AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_1");
    private final By month2= AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_2");
    private final By month3= AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_3");
    private final By wide= AppiumBy.accessibilityId("com.alrajhicapital:id/e");

    ///////////  Actions /////////


    public By products_Selection(int index) {
        return By.id("com.alrajhicapital:id/selected_product_" + index);
    }

    @Step("click on view more market news button")
    public HomePage clickOnViewMoreMarketNews() {
        driver.element().verifyThat(viewMoreMarketNews_btn).exists().perform();
        driver.element().click(viewMoreMarketNews_btn);
        Report.ReportManager.LogResult("micPass", "click on view more market news button", "btn clicked Successfully");
        return this;
    }
    @Step("click on watch list 3 dot button")
    public HomePage clickOnWatchlist3Dots() {
        driver.element().verifyThat(threeDot_trader_btn).exists().perform();
        driver.element().click(threeDot_trader_btn);
        Report.ReportManager.LogResult("micPass", "click on watch list 3 dot button", "btn clicked Successfully");
        return this;
    }
    @Step("compare portfolio value in normal and trader modes")
    public HomePage comparePortfolioValue_TraderNormal() {
        Assert.assertEquals(BaseTest.proValue,BaseTest.traderValue);
        Report.ReportManager.LogResult("micPass", "compare portfolio value in normal and trader modes", "compared Successfully");
        return this;
    }

    @Step("click on all portfolios button")
    public HomePage clickOnAllPortfoliosBtn() {
        driver.element().verifyThat(allPortfolios_Btn).exists().perform();
        driver.element().click(allPortfolios_Btn);
        ReportManager.clickSkip();
        Report.ReportManager.LogResult("micPass", "click on all portfolios button", "btn clicked Successfully");
        return this;
    }

    @Step("Scroll Down")
    public HomePage scrollDown() throws InterruptedException {
        utils.swipeIOS(driver, "Down");
        Report.ReportManager.LogResult("micPass", "Scroll Down", "Scrolled Successfully");
        return this;
    }
    @Step("verify mashorah list btns")
    public HomePage verifyMashorahBtns() throws InterruptedException {
        driver.element().verifyThat(goToMashorah_btn).exists().perform();
        //driver.element().verifyThat(canelMashorah_btn).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify mashorah list btns", "verified Successfully");
        return this;
    }
    @Step("click on cancel mashorah")
    public HomePage clickOnCancelMashorah() throws InterruptedException {
        driver.element().verifyThat(canelMashorah_btn).exists().perform();
        driver.element().click(canelMashorah_btn);
        Report.ReportManager.LogResult("micPass", "click on cancel mashorah", "clicked Successfully");
        return this;
    }

    @Step("verify on total market value")
    public HomePage verifyOnMarketValue() {
        driver.element().verifyThat(marketValue_value).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on market value", "verified Successfully");
        return this;
    }

    @Step("Get PortFolio_value_Normal value")
    public HomePage verifyPortfolioValueNormal() {
        driver.element().verifyThat(totalCash).exists().perform();
        String totalCashTxt = driver.element().get().text(totalCash).split(" ")[0].replace(",", "");
        double totalCashDouble = Double.parseDouble(totalCashTxt);
        System.out.println("Normal total cash: "+totalCashDouble);
        String marketValueTxt = driver.element().get().text(marketValue).split(" ")[0].replace(",", "");
        double marketValueDouble = Double.parseDouble(marketValueTxt);
        System.out.println("Normal market value: "+marketValueDouble);
        String portfolioValueTxt = driver.element().get().text(totalPortfolioValue).split(" ")[0].replace(",", "");
        double portfolioValueDouble = Double.parseDouble(portfolioValueTxt);
        System.out.println("Normal portfolio value: "+portfolioValueDouble);
        BaseTest.proValue =totalCashDouble+marketValueDouble;
        System.out.println("sum: "+BaseTest.proValue);
//        Assert.assertEquals(BaseTest.proValue,portfolioValueDouble);
        Report.ReportManager.LogResult("micPass", "Get PortFolio_value_Normal value", "Got PortFolio_value_Normal Successfully");
        return this;
    }

    @Step("verify on PortFolio_value_Trader value")
    public HomePage getValuesofTotalTraderPortFolioValue() {
        driver.element().verifyThat(TotalTraderPortfolioValue).exists().perform();
        String walletCash1 = driver.element().getText(TotalTraderPortfolioValue).split(" ")[0].replace(",", "");
        Total_PortFolio_Value_Trader = Double.parseDouble(walletCash1);
        System.out.println(Total_PortFolio_Value_Trader);
        Report.ReportManager.LogResult("micPass", "Get PortFolio_value_Trader value", "Got PortFolio_value_Trader Successfully");
        return this;
    }

    @Step("verify on PortFolio_value_Trader value")
    public HomePage verify_Normal_Trader_Mode_value() {
        System.out.println(Total_PortFolio_Value_Normal);
        System.out.println(Total_PortFolio_Value_Trader);
        if(Total_PortFolio_Value_Normal==Total_PortFolio_Value_Trader){
            Report.ReportManager.LogResult("micPass", "To verify PortFolio_value_Trader and PortFolio_value_Trader values are same", "Both Portfolio values are same");
        }
        else{
            Report.ReportManager.LogResult("micFail", "To verify PortFolio_value_Trader and PortFolio_value_Trader values are same", "Both Portfolio values are not same");
        }
        Report.ReportManager.LogResult("micPass", "Get PortFolio_value_Trader value", "Got PortFolio_value_Trader Successfully");
        return this;
    }


    @Step("verify on total balance value")
    public HomePage verifyOnTotalBalance() {
        driver.element().verifyThat(totalBalance_value).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on total balance value", "verified Successfully");
        return this;
    }

    @Step("click on explore tab")
    public HomePage clickOnExploreTab() {
        driver.touch().tap(exploreTab);
        Report.ReportManager.LogResult("micPass", "click on explore tab", "explore tab clicked Successfully");
        return this;
    }

    @Step("click on crowd fund portfolio card")
    public HomePage clickOnCrowdFundPortfolioCard() {
        driver.element().verifyThat(crowdFundPortfolio_name).exists().perform();
        driver.touch().tap(crowdFundPortfolio_name);
        Report.ReportManager.LogResult("micPass", "click on crowd fund portfolio card", "clicked Successfully");
        return this;
    }

    @Step("verify that watchlist is the first widget ")
    public HomePage verifyWatchlistToBeFirstWidget() {
        scrollToTop();
        driver.verifyThat().element(watchlistHomeText).exists().perform();
        Report.ReportManager.LogResult("micPass", "click on explore tab", "explore tab clicked Successfully");
        return this;
    }

    @Step("scroll to top")
    public HomePage scrollToTop() {
        driver.touch().swipeElementIntoView("Total Portfolios values", TouchActions.SwipeMovement.VERTICAL);
//        driver.touch().swipeElementIntoView(scrollView,marketPriceBar, TouchActions.SwipeDirection.UP);
        Report.ReportManager.LogResult("micPass", "Scroll to top", "scrolled to top Successfully");
        return this;
    }

    @Step("Drag watchlist widget to portfolio location")
    public HomePage dragWatchlistToPortfolioLoc() throws InterruptedException {

        TouchAction action = new TouchAction((PerformsTouchActions) driver.getDriver());
        action.longPress(PointOption.point(driver.getDriver().findElement(watchlistDragBtn).getLocation().x, driver.getDriver().findElement(watchlistDragBtn).getLocation().y)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1))).moveTo(PointOption.point(driver.getDriver().findElement(portfolioDragBtn).getLocation().x, driver.getDriver().findElement(portfolioDragBtn).getLocation().y)).release().perform();
//        driver.element().dragAndDrop(watchlistDragBtn,portfolioDragBtn);
        Thread.sleep(5000);
        driver.touch().tap(saveCustomizeBtn);
        Thread.sleep(3000);
        Report.ReportManager.LogResult("micPass", "Drag watchlist widget to portfolio location", "watchlist dragged Successfully");
        return this;
    }
    @Step("Trader : click on Keyboard Done button")
    public HomePage clickOnDone_btn() {
        driver.element().verifyThat(Done_Btn).exists().perform();
        driver.element().click(Done_Btn);
        Report.ReportManager.LogResult("micPass", "click on Transfer button", "Transfer button Clicked Successfully");
        return this;
    }

    @Step("click on customize button")
    public HomePage clickOnCustomizeBtn() {
        driver.touch().swipeElementIntoView("Customize", TouchActions.SwipeMovement.VERTICAL).tap(customizeBtn);
//        driver.touch().swipeElementIntoView(scrollView,customizeBtn, TouchActions.SwipeDirection.DOWN).tap(customizeBtn);
        Report.ReportManager.LogResult("micPass", "click on customize button", "customize button clicked Successfully");
        return this;
    }

    @Step("Verify on news section")
    public HomePage verifyOnNewsViewMoreBtn() {
        driver.touch().swipeElementIntoView(scrollView, newsViewMoreBtn, TouchActions.SwipeDirection.DOWN).verifyThat(newsViewMoreBtn).exists();
        Report.ReportManager.LogResult("micPass", "scroll to news view more button and verify on it", "news view more section verified Successfully");
        return this;
    }

    @Step("Click on products")
    public HomePage clickOnFirstInvestPortfolio() {
        driver.touch().tap(firstInvestPortfolio);
        Report.ReportManager.LogResult("micPass", "Tap on first invest portfolio", "first portfolio card Clicked Successfully");
        return this;
    }

    @Step("Click on total cash")
    public HomePage clickOnTotalCash() throws InterruptedException {
        driver.element().verifyThat(totalCash_btn).exists().perform();
        driver.element().click(totalCash_btn);
        Report.ReportManager.LogResult("micPass", "Click on total cash", "Clicked Successfully");
        return this;
    }

    @Step("Click on Investment Funds tab only")
    public HomePage clickOnInvestTab() throws InterruptedException {
        utils.tapByLocation(driver, 332, 638);
        Report.ReportManager.LogResult("micPass", "Click on Investment Funds tab only", "Clicked Successfully");
        return this;
    }


    @Step("Click on invest portfolio")
    public HomePage clickOnInvestPortfolio() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(investPortfoliosCards("0"));
        } else {
            utils.tapByLocation(driver, 65, 595);
            utils.tapByLocation(driver, 325, 595);
            utils.tapByLocation(driver, 181, 714);
        }
        Report.ReportManager.LogResult("micPass", "Tap on  invest portfolio", "portfolio card Clicked Successfully");
        return this;
    }

    public Pages.Superapp.IOS.HomePage selectProducts(String ProductName) {
        driver.touch().tap(productDropDown);
        try {
            if (ProductName.equalsIgnoreCase("Saudi")) {

                driver.touch().tap(products_Selection(1));
                ReportManager.LogResult("micPass", "Select Saudi Product", "Selected Product is Saudi");
            }
            if (ProductName.equalsIgnoreCase("InvestmentFund")) {

                driver.touch().tap(products_Selection(2));
                ReportManager.LogResult("micPass", "Select InvestmentFund Product", "Selected Product is InvestmentFund");
            }
            if (ProductName.equalsIgnoreCase("International")) {

                driver.touch().tap(products_Selection(3));
                ReportManager.LogResult("micPass", "Select International Product", "Selected Product is International");
            }
            if (ProductName.equalsIgnoreCase("CrowdFund")) {

                driver.touch().tap(products_Selection(4));
                ReportManager.LogResult("micPass", "Select CrowdFund Product", "Selected Product is CrowdFund");
            }
            if (ProductName.equalsIgnoreCase("Al Rajhi Mashorah")) {

                driver.touch().tap(products_Selection(5));
                ReportManager.LogResult("micPass", "Select AlRajhiMashorah Product", "Selected Product is AlRajhiMashorah");
            }

        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Select Products", "Error On Select Products");
            e.printStackTrace();

        }
        return this;
    }

    @Step("Click on saudi portfolio")
    public HomePage clickOnSaudiPortfolio() throws InterruptedException {
        Thread.sleep(1000);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(saudiMarketTab).tap(saudiPortfoliosCard("0"));
        } else {
            driver.element().click(saudiMarketTab).click(selectPortfolioCard(0));
        }
        Report.ReportManager.LogResult("micPass", "Tap on saudi portfolio", "portfolio card Clicked Successfully");
        return this;
    }

    @Step("Click on saudi portfolio")
    public HomePage clickOnPortfolio() throws InterruptedException {
        Thread.sleep(1000);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(portfolio).tap(saudiPortfoliosCard("0"));
        } else {
            driver.element().click(portfolio).click(selectPortfolioCard(0));
        }
        Report.ReportManager.LogResult("micPass", "Tap on saudi portfolio", "portfolio card Clicked Successfully");
        return this;
    }

    @Step("Click on saudi portfolio")
    public HomePage clickOnportfolio() throws InterruptedException {
        Thread.sleep(1000);
            driver.element().click(portfolio);
        Report.ReportManager.LogResult("micPass", "Tap on saudi portfolio", "portfolio card Clicked Successfully");
        return this;
    }

    @Step("Click on products")
    public HomePage clickOnProducts() {
        driver.element().performTouchAction().tap(productsFooterBtn);
        Report.ReportManager.LogResult("micPass", "Tap on products Footer Btn", "products Footer Btn Clicked Successfully");
        return this;
    }

    @Step("Click on portfolio card")
    public HomePage selectPortfolio(int index) {
        driver.element().verifyThat(selectPortfolioCard(index)).exists().perform();
        driver.element().click(selectPortfolioCard(index));
        Report.ReportManager.LogResult("micPass", "Click on portfolio card", "Clicked Successfully");
        return this;
    }

    @Step("Verify IB Portfolios Currency")
    public HomePage validateIBPortfoliosCurrency() throws InterruptedException {
        driver.element().verifyThat(selectPortfolioCard(0)).exists().perform();
        String actualUSDText = utils.getElementAttribute(driver, selectPortfolioCard(0), "label", 5);
        System.out.println("The USd Text IS : " + actualUSDText);
        Assert.assertTrue(actualUSDText.contains("$"), "Text does not contain 'American dollar'");

        utils.MoveToByCoordinates(driver,396,725,52,730);
//        utils.MoveToByCoordinates(driver,396,725,52,730);
        String actualSARText = utils.getElementAttribute(driver, selectPortfolioCard(1), "label", 5);
        System.out.println("The SAR Text IS : " + actualSARText);
        Assert.assertTrue(actualSARText.contains("﷼"), "Text does not contain '﷼'");

        utils.MoveToByCoordinates(driver,396,725,52,730);
        String actualAEDText = utils.getElementAttribute(driver, selectPortfolioCard(3), "label", 5);
        System.out.println("The AED Text IS : " + actualAEDText);
        Assert.assertTrue(actualAEDText.contains("AED"), "Text does not contain 'Emirati Dirham'");

        Report.ReportManager.LogResult("micPass", "Verify IB Portfolios Currency", "Validated Successfully");
        return this;
    }


    @Step("Click on Internal Transfers")
    public HomePage clickOnInternalTransfersBtnIOS() throws InterruptedException {
        System.out.println("Now trying to tap on Int.Transfer");
//        utils.tapByLocation(driver, 345, 371);
        driver.element().verifyThat(transferBtn).exists().perform();
        driver.element().click(transferBtn);
        Report.ReportManager.LogResult("micPass", "tap on internal transfers button", "internal transfer button is tapped Successfully");
        return this;
    }

    @Step("Click on Investment Funds Portfolio tab")
    public HomePage clickOnInvestFundsPortfolioIOS() throws InterruptedException {
        utils.tapByLocation(driver, 65, 595);
        utils.tapByLocation(driver, 325, 595);
        utils.tapByLocation(driver, 181, 714);
        Report.ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on portfolio", "portfolio Clicked Successfully");
        return this;
    }

    @Step("Click on second Investment Funds Portfolio")
    public HomePage clickOn2ndInvestFundsPortfolio() throws InterruptedException {
        if (driver.element().isElementDisplayed(marketStatusBar)) {
            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(320, 635)).perform();
        } else {
            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(320, 590)).perform();
        }
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(405, 650)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(3))).perform();
        Report.ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on portfolio", "portfolio Clicked Successfully");
        return this;
    }

    @Step("Click on USD Investment Funds Portfolio")
    public HomePage clickOnUSDInvestFundsPortfolio() throws InterruptedException {
        utils.tapByLocation(driver, 65, 595);
        utils.tapByLocation(driver, 325, 595);
        utils.tapByLocation(driver, 405, 710);
        Report.ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on USD portfolio", "portfolio Clicked Successfully");
        return this;
    }


    @Step("Click on Saudi Market Portfolio tab")
    public HomePage clickOnSaudiPortfolioIOS() throws InterruptedException {
        utils.tapByLocation(driver, 170, 594);
        utils.tapByLocation(driver, 185, 710);
        Report.ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on portfolio", "portfolio Clicked Successfully");
        return this;
    }

    @Step("Click on International Portfolio tab")
    public HomePage clickOnInternationalPortfolioIOS() throws InterruptedException {
        utils.tapByLocation(driver, 416, 605);
        utils.tapByLocation(driver, 193, 721);
        Report.ReportManager.LogResult("micPass", "Tap on international tab then tap on portfolio", "portfolio Clicked Successfully");
        return this;
    }

    @Step("Click on Investment Funds Portfolio tab")
    public HomePage clickOnInternationalTab() {
        driver.element().verifyThat(internationalTab).exists().perform();
        driver.touch().tap(internationalTab);
        Report.ReportManager.LogResult("micPass", "Tap on Investment Funds tab", "Investment Funds tab Clicked Successfully");
        return this;
    }

    @Step("Click on Global Subscribe international button")
    public HomePage clickOnSubscribeInternaionalBtn(int index) {
        driver.element().verifyThat(selectPortfolioCard(index)).exists().perform();
        utils.tapAtOffset(driver,selectPortfolioCard(0),67,117);
        ReportManager.LogResult("micPass", "Tap on subscribe international Btn", "subscribe Btn Clicked Successfully");
        return this;
    }

    @Step("Click on Investment Funds Portfolio tab")
    public HomePage clickOnInvestFundsTab() {
        driver.element().verifyThat(investFundsTab).exists().perform();
        driver.touch().tap(investFundsTab);
        Report.ReportManager.LogResult("micPass", "Tap on Investment Funds tab", "Investment Funds tab Clicked Successfully");
        return this;
    }

    @Step("Click on Transfer button")
    public HomePage clickOnTransferBtn() {
        driver.touch().tap(transferBtn);
        ReportManager.LogResult("micPass", "Tap on transfer Btn", "transfer Btn Clicked Successfully");
        return this;
    }

    @Step("Click on portfolios")
    public HomePage clickOnPortfolios() {
        driver.element().click(portfolioFooterBtn);
        ReportManager.LogResult("micPass", "click on portfolio Footer Btn", "portfolio Footer Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on Trade button")
    public HomePage clickOnTradeBtn() {
        driver.touch().tap(tradeBtn);
        ReportManager.LogResult("micPass", "Tap on Trade Btn", "Trade Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on Global Subscribe Funds button")
    public HomePage clickOnSubscribeFundsBtn() {
        driver.touch().tap(subscribeFundsBtn);
        ReportManager.LogResult("micPass", "Tap on subscribe funds Btn", "subscribe Btn Clicked Successfully");
        return this;
    }

    @Step("Scroll to the Markets")
    public HomePage scrollToMarkets() throws InterruptedException {
        Thread.sleep(5000);
        utils.MoveToByCoordinates(driver, 184, 692, 200, 487);
        ReportManager.LogResult("micPass", "Scroll to the Markets", "Scrolled Successfully");
        return this;
    }

    @Step("swipe till NewPortfolio btn")
    public HomePage swipeTillNewPortfolioBTN() throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            System.out.println("Try #" + i);
            utils.MoveToByCoordinates(driver, 386, 573, 35, 564);

        }
        ReportManager.LogResult("micPass", "swipe till NewPortfolio bt", "swiped Successfully");
        return this;
    }


    @Step("Click on New Portfolio Btn")
    public HomePage clickOnNewPortfolio() throws InterruptedException {
        Thread.sleep(5000);
        utils.MoveToByCoordinates(driver, 184, 692, 200, 487);
        ReportManager.LogResult("micPass", "Scroll to the Markets", "Scrolled Successfully");
        return this;
    }

    @Step("Validate that Home scr is displayed")
    public HomePage validateOnHomeScrExist() {
        driver.verifyThat().element(homeFooterBtn).exists().perform();
        ReportManager.LogResult("micPass", "Verify  on home Footer Btn", "home Footer Btn exist");
        return this;
    }

    public HomePage validateOnHomeScrNotExist() {
        driver.verifyThat().element(homeFooterBtn).doesNotExist().perform();
        ReportManager.LogResult("micPass", "Verify  on home Footer Btn", "home Footer Btn Not exist");
        return this;
    }


    @Step("Click on side menu")
    public HomePage clickOnSideMenu() {
//        driver.element().waitToBeReady(sideMenu);
        driver.element().click(sideMenu);
        ReportManager.LogResult("micPass", "click on side menu", "side menu Clicked Sucessfully");
        return this;
    }

    @Step("Click on settings")
    public HomePage clickOnSettings() {
        driver.element().click(settings);
        ReportManager.LogResult("micPass", "click on settings", "settings Clicked Sucessfully");
        return this;
    }

    @Step("Click on add cash")
    public HomePage clickOnAddCashBtn() {
        driver.element().verifyThat(addCashBtn).exists().perform();
        driver.element().click(addCashBtn);
        ReportManager.LogResult("micPass", "click on add Cash btn", "add Cash btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on add cash")
    public HomePage Toverify_SM_selected() {
        driver.element().verifyThat(saudhiMarket).exists().perform();
        ReportManager.LogResult("micPass", "click on add Cash btn", "add Cash btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on add cash button")
    public HomePage clickOnAddCashBtnIOS() throws InterruptedException {
        utils.tapByLocation(driver, 80, 355);
        ReportManager.LogResult("micPass", "click on add Cash btn", "add Cash btn Clicked Sucessfully");

        return this;
    }

    @Step("Click on ARB Accounts list")
    public HomePage clickOnArbAccountsBtn() {
        driver.element().click(arbAccountsBtn);
        ReportManager.LogResult("micPass", "click on arb Accounts btn", "arb Accounts btn Clicked Successfully");
        return this;
    }

    @Step("Click On Three Dots")
    public HomePage clickOndots() throws InterruptedException {
        utils.MoveToByCoordinates(driver, 401, 498, 401, 462);
        driver.element().click(dots);
        ReportManager.LogResult("micPass", "Click On Three Dots", "Clicked Successfully");
        return this;
    }

    @Step("Click on Sell Captial ")
    public HomePage Verifygraph() throws InterruptedException {
        Thread.sleep(1000);
        driver.element().click(graph);
        driver.element().click(month1);
        driver.element().click(month2);
        Thread.sleep(3000);
        driver.element().click(wide);
        driver.element().click(month3);
        Thread.sleep(3000);
        driver.element().click(wide);
        ReportManager.LogResult("micPass", "Verify Graph", "Verifyed Successfully");
        return this;
    }

  @Step("Verify the P/L Chart ")
    public HomePage Verifyplchart() throws InterruptedException {
        driver.element().click(plchart);
        driver.element().click(month1);
        driver.element().click(month2);
        Thread.sleep(3000);
        driver.element().click(wide);
        Thread.sleep(3000);
        driver.element().click(month3);
        driver.element().click(wide);
        Thread.sleep(3000);
        driver.element().click(back_barbtn);
        ReportManager.LogResult("micPass", "Verify P/L Chart ", "Verifyed Successfully");
        return this;
    }

    @Step("Validate Home Page not Loaded")
    public HomePage ValidateHomePageNotLoaded() {
        driver.element().verifyThat(homeFooterBtn).doesNotExist().perform();
        ReportManager.LogResult("micPass", "Validate Home Page not Loaded", "Validated Successfully");
        return this;
    }

    @Step("Validate TASI_NUMAC are clickable")
    public HomePage validate_Tasi_Numac_exist() {
        driver.element().verifyThat(tasiTab).exists().perform();
        ReportManager.LogResult("micPass", "Validate TASI button is displayed", "TASI button is displayed Successfully");
        driver.element().verifyThat(numacab).exists().perform();
        ReportManager.LogResult("micPass", "Validate NUMAC button is displayed", "NUMAC button is displayed Successfully");
        return this;
    }

    @Step("Validate TASI_NUMAC are clickable")
    public HomePage click_Tasi_Numac() throws InterruptedException {
        driver.element().verifyThat(tasiTab).exists().perform();
        utils.tapByLocation(driver,tasiTab);
        ReportManager.LogResult("micPass", "check TASI button is click", "TASI button is clicked Successfully");
        new TopBar(driver).clickOnBackBtn();
        driver.element().verifyThat(tasiTab).exists().perform();
        utils.tapByLocation(driver,numacab);
        new TopBar(driver).clickOnBackBtn();
        ReportManager.LogResult("micPass", "check NUMAC button is click", "NUMAC button is clicked Successfully");
        return this;
    }

    @Step("Click on avatar English circle")
    public HomePage ClickOnAvatarEN() throws InterruptedException {
        utils.tapByLocation(driver, 54, 89);
        ReportManager.LogResult("micPass", "Click on avatar English circle", "Avatar clicked Successfully");
        return this;
    }

    @Step("Click on avatar Arabic circle")
    public HomePage ClickOnAvatarAR() throws InterruptedException {
//       Thread.sleep(4000);
        driver.element().verifyThat(homeFooterBtn).exists().perform();
        utils.tapByLocation(driver, 360, 158);
        utils.tapByLocation(driver, 360, 158);
        System.out.println("Avatar icon clicked");
        ReportManager.LogResult("micPass", "Click on avatar Arabic circle", "Avatar clicked Successfully");
        return this;
    }


    @Step("Logout the App")
    public HomePage logout() throws InterruptedException {

        ReportManager.clickSkip();
        Thread.sleep(13000);
        new TopBar(driver).clickOnProfileIcon();
//        utils.tapByLocation(driver, 54, 89);
        ReportManager.clickGotit();
        //ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on Avatar", "avatar clicked Successfully");
//        driver.element().performTouchAction().swipeElementIntoView(scrollView,Logout, TouchActions.SwipeDirection.DOWN)
//        .tap(Logout);

        //driver.element().performTouchAction().swipeElementIntoView(scrollView,Logout, TouchActions.SwipeDirection.DOWN);
        // driver.element().click(Logout);
        driver.element().click(Logout);
        driver.touch().element().click(confirmLogout);
        return this;
    }

    @Step("click on Explore")
    public HomePage clickOnExplore() throws InterruptedException {
        utils.tapByLocation(driver, 302, 506);
        return this;
    }

    @Step("scrollToResearchReports")
    public HomePage scrollToResearchReports() throws InterruptedException {
        for (int i = 1; i <= 3; i++) {
            utils.MoveToByCoordinates(driver, 210, 784, 202, 139);

        }
//        utils.MoveToByCoordinates(driver, 205, 785, 204, 135);
//        utils.MoveToByCoordinates(driver, 136, 804, 143, 137);
//        utils.tapByLocation(driver, 358, 201);
        ReportManager.LogResult("micPass", "Scroll to Research Reports - View More", "Clicked Successfully");

        return this;
    }

    @Step("click on Research Reports - View More")
    public HomePage clcikOnViewResearchReports() throws InterruptedException {
        driver.element().verifyThat(viewResearchReports_BTN).exists().perform();
        driver.touch().tap(viewResearchReports_BTN);
        ReportManager.LogResult("micPass", "click on Research Reports - View More", "Clicked Successfully");

        return this;
    }

    @Step("Validate that research card exist in the dashboard")
    public HomePage ValidateResearchCardExistInDashboard() throws InterruptedException {
        // will be replaced with the id of the card when added
        driver.element().verifyThat(viewPDFBTN).exists().perform();
        driver.element().click(viewPDFBTN);
        ReportManager.LogResult("micPass", "Validate that research card exist in the dashboard", "Validated Successfully");
        return this;
    }

    @Step("Click On Portfolio Tab TraderMode")
    public HomePage clickOnPortfoliotab()  {
        driver.element().click(portfolio_tab);
        ReportManager.LogResult("micPass", "Click On Portfolio Tab", "Portfolio Tab Clicked Successfully");
        return this;
    }

    @Step("Click On Apply Finance Tab")
    public HomePage clickOnapplyfinance_tab() throws InterruptedException  {
        driver.element().click(apply_finance);
        Thread.sleep(3000);
        driver.element().click(back_barbtn);
        ReportManager.LogResult("micPass", "Click On Apply Finance", "Apply Finance Tab Clicked Successfully");
        return this;
    }

    @Step("Click On Portfolio Tab")
    public HomePage clickOnportfolio_tab()  {
        driver.element().click(Portfolio1);
        ReportManager.LogResult("micPass", "Click On Portfolio Tab", "Portfolio Tab Clicked Successfully");
        return this;
    }

    @Step("Click On Report ")
    public HomePage clickOnreport_tab() throws InterruptedException  {
        driver.element().click(report_tab);
        Thread.sleep(3000);
        driver.element().click(back_barbtn);
        ReportManager.LogResult("micPass", "Click On Report", "Report Clicked Successfully");
        return this;
    }
    @Step("Click On Transfer ")
    public HomePage clickOntransfer_btn() throws InterruptedException  {
        driver.element().click(transfer_tab);
        Thread.sleep(3000);
        driver.element().click(back_barbtn);
        ReportManager.LogResult("micPass", "Click On Transfer", "Transfer Clicked Successfully");
        return this;
    }
    @Step("Click On Add cash ")
    public HomePage clickOnaddcash() throws InterruptedException  {
        driver.element().click(addcash_trader);
        Thread.sleep(3000);
        driver.element().click(back_barbtn);
        ReportManager.LogResult("micPass", "Click On Add Cash", "Add Cash Clicked Successfully");
        return this;
    }
    @Step("Click On  Dividend List")
    public HomePage clickOndividendList() throws InterruptedException  {
        driver.element().click(dividend_list);
        Thread.sleep(3000);
        driver.element().click(ok_btn);
        driver.element().click(back_barbtn);
        ReportManager.LogResult("micPass", "Click On Dividend List", "Dividend List Clicked Successfully");
        return this;
    }

    @Step("Click On  About International")
    public HomePage clickOnaboutinternational() throws InterruptedException  {
        driver.element().click(aboutinternational_trader);
        Thread.sleep(3000);
        driver.element().click(back_barbtn);
        ReportManager.LogResult("micPass", "Click On About International", "Abount International Clicked Successfully");
        return this;
    }

    @Step("Click on Portfolio card only")
    public HomePage clickOnporfoliocard() throws InterruptedException {
        utils.tapByLocation(driver, 341, 365);
        Report.ReportManager.LogResult("micPass", "Click on Portfolio Card tab only", "Clicked Successfully");
        return this;
    }

    @Step("Verify the Icons Displayed in DashBoard")
    public HomePage verifyIconsDisplayed() {
        try {
            driver.verifyThat().element(addCashBtn).exists().perform();
            ReportManager.LogResult("micPass", "Verify the Display Add Cash Icon in DashBoard", "AddCash Icon Displayed Successfull");

            driver.verifyThat().element(transferBtn).exists().perform();
            ReportManager.LogResult("micPass", "Verify the Display Transfer Icon in DashBoard", "AddCash Icon Displayed Successfull");
            driver.verifyThat().element(transactionsBtn).exists().perform();
            ReportManager.LogResult("micPass", "Verify the Display Transaction Icon in DashBoard", "AddCash Icon Displayed Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the icons Display in DashBoard", "Error on Icons Display in DashBoard");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Saudi_Market_InformationDisplayed_MoreOption")
    public HomePage clickOnMoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(reporting).exists().perform();
//            driver.verifyThat().element(saudi_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(createnew_portfolio).exists().perform();
//            driver.verifyThat().element(saudi_applyFinance).text().contains("Apply Finance").perform();
            driver.verifyThat().element(portfolio_preferences).exists().perform();
//            driver.verifyThat().element(saudi_MarketReport).text().contains("Saudi Market reports").perform();
            driver.verifyThat().element(portfolio_watchlist).exists().perform();
//            driver.verifyThat().element(saudi_NOMU_Activation).text().contains("Mutual Fund reports").perform();
            driver.verifyThat().element(tradable_rights).exists().perform();
//            driver.verifyThat().element(saudi_ProductSubscription).text().contains("Product subscription page").perform();
            driver.verifyThat().element(IPO_Services).exists().perform();
            ReportManager.LogResult("micPass", "verifySaudi_Market_InformationDisplayed_MoreOption", "verifySaudi_Market_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifySaudi_Market_InformationDisplayed_MoreOption", "Error on verifySaudi_Market_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

@Step("verify AllProducts_InformationDisplayed_MoreOption")
    public HomePage verifyAllProducts_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(allProducts_HolisticViewReport).exists().perform();
//            driver.verifyThat().element(allProducts_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(allProducts_applyFinance).exists().perform();
//            driver.verifyThat().element(allProducts_applyFinance).text().contains("Apply Finance").perform();
            driver.verifyThat().element(allProducts_SaudiMarketReport).exists().perform();
//            driver.verifyThat().element(allProducts_SaudiMarketReport).text().contains("Saudi Market reports").perform();
            driver.verifyThat().element(allProducts_MutualFunds).exists().perform();
//            driver.verifyThat().element(allProducts_MutualFunds).text().contains("Mutual Fund reports").perform();
            driver.verifyThat().element(allProducts_ProductSubscription).exists().perform();
//            driver.verifyThat().element(allProducts_ProductSubscription).text().contains("Product subscription page").perform();
            ReportManager.LogResult("micPass", "verifyAllProducts_InformationDisplayed_MoreOption", "verifyAllProducts_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyAllProducts_InformationDisplayed_MoreOption", "Error on verifyAllProducts_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Saudi_InformationDisplayed_MoreOption")
    public HomePage verifySaudiMarket_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(saudi_HolisticViewReport).exists().perform();
//            driver.verifyThat().element(saudi_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(saudi_applyFinance).exists().perform();
//            driver.verifyThat().element(saudi_applyFinance).text().contains("Apply Finance").perform();
            driver.verifyThat().element(saudi_MarketReport).exists().perform();
//            driver.verifyThat().element(saudi_MarketReport).text().contains("Saudi Market reports").perform();
            driver.verifyThat().element(saudi_NOMU_Activation).exists().perform();
//            driver.verifyThat().element(saudi_NOMU_Activation).text().contains("Mutual Fund reports").perform();
            driver.verifyThat().element(saudi_ProductSubscription).exists().perform();
//            driver.verifyThat().element(saudi_ProductSubscription).text().contains("Product subscription page").perform();
            ReportManager.LogResult("micPass", "verifyAllProducts_InformationDisplayed_MoreOption", "verifyAllProducts_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyAllProducts_InformationDisplayed_MoreOption", "Error on verifyAllProducts_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Investement_InformationDisplayed_MoreOption")
    public HomePage verifyInvestment_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(iF_HolisticViewReport).exists().perform();
//            driver.verifyThat().element(iF_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(iF_MutualFundsReport).exists().perform();
//            driver.verifyThat().element(iF_MutualFundsReport).text().contains("Mutual Fund reports").perform();
            driver.verifyThat().element(iF_DividentList).exists().perform();
//            driver.verifyThat().element(iF_DividentList).text().contains("Dividend list").perform();
            driver.verifyThat().element(iF_MonthlyInvestment).exists().perform();
//            driver.verifyThat().element(iF_MonthlyInvestment).text().contains("Monthly Investment").perform();
            ReportManager.LogResult("micPass", "verifyInvestment_InformationDisplayed_MoreOption", "verifyInvestment_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyInvestment_InformationDisplayed_MoreOption", "Error on verifyInvestment_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Investement_InformationDisplayed_MoreOption")
    public HomePage Investement_MoreOptiontradermode() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(Manageauto).exists().perform();
            driver.verifyThat().element(shareportfolio).exists().perform();
            driver.verifyThat().element(downportfolio).exists().perform();
            driver.verifyThat().element(disable_portfolio).exists().perform();
            ReportManager.LogResult("micPass", "verifyInvestement_InformationDisplayed_MoreOption", "verifyInvestement_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyInvestement_InformationDisplayed_MoreOption", "Error on verifyInvestement_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify International_InformationDisplayed_MoreOption")
    public HomePage verify_International_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(iB_HolisticViewReport).exists().perform();
//            driver.verifyThat().element(iB_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(iB_GoToClassicView).exists().perform();
//            driver.verifyThat().element(iB_GoToClassicView).text().contains("Go to Classical View").perform();
            driver.verifyThat().element(iB_AboutInternational).exists().perform();
//            driver.verifyThat().element(iB_AboutInternational).text().contains("About International").perform();
            ReportManager.LogResult("micPass", "verify_International_InformationDisplayed_MoreOption", "verify_International_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_International_InformationDisplayed_MoreOption", "Error on verify_International_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify International_InformationDisplayed_MoreOption")
    public HomePage International_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(GotoClassical).exists().perform();
            ReportManager.LogResult("micPass", "verify_International_InformationDisplayed_MoreOption", "verify_International_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_International_InformationDisplayed_MoreOption", "Error on verify_International_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Alrajhi_MoreOption")
    public HomePage Al_rajhi_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(FAQs).exists().perform();
            ReportManager.LogResult("micPass", "verify_Al_Rajhi_InformationDisplayed_MoreOption", "verify_International_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Al_Rajhi_InformationDisplayed_MoreOption", "Error on verify_International_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Robo_InformationDisplayed_MoreOption")
    public HomePage verify_Robo_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(robo_GoToRobo).exists().perform();
//            driver.verifyThat().element(robo_GoToRobo).text().contains("Go to Robo").perform();
            driver.verifyThat().element(robo_FAQ).exists().perform();
//            driver.verifyThat().element(robo_FAQ).text().contains("FAQs").perform();
            ReportManager.LogResult("micPass", "verify_Robo_InformationDisplayed_MoreOption", "verify_International_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Robo_InformationDisplayed_MoreOption", "Error on verify_Robo_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Saudi_InformationDisplayed_MoreOption")
    public HomePage verifySaudiMarketPortfolio_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(portfolio_report).exists().perform();
            driver.verifyThat().element(portfolio_Preferences).exists().perform();
            driver.verifyThat().element(portfolio_gainloss).exists().perform();
            driver.verifyThat().element(portfolio_watchlist).exists().perform();
            driver.verifyThat().element(portfolio_rename).exists().perform();
            driver.verifyThat().element(portfolio_tradable).exists().perform();
            driver.verifyThat().element(portfolio_sharedetails).exists().perform();
            driver.verifyThat().element(portfolio_download).exists().perform();
            driver.verifyThat().element(portfolio_IPO).exists().perform();
            driver.verifyThat().element(portfolio_liquidate).exists().perform();
            driver.element().click(cancel_Button);
//            driver.verifyThat().element(saudi_ProductSubscription).text().contains("Product subscription page").perform();
            ReportManager.LogResult("micPass", "verifyAllProducts_InformationDisplayed_MoreOption", "verifyAllProducts_InformationDisplayed_MoreOption Displayed Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyAllProducts_InformationDisplayed_MoreOption", "Error on verifyAllProducts_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    public HomePage xyCoordinates() throws InterruptedException {
//        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
//
//        int startX1 = 523;
//        int startY1 = 1900;
//        int endX1 = 200;
//        int endY1 = 10;
//        touchAction.longPress(PointOption.point(startX1, startY1)).moveTo(PointOption.point(endX1, endY1)).release().perform();
//        Thread.sleep(2000);
//        int startX2 = 523;
//        int startY2 = 1900;
//        int endX2 = 500;
//        int endY2 = 20;
//        touchAction.longPress(PointOption.point(startX2, startY2)).moveTo(PointOption.point(endX2, endY2)).release().perform();
//        return this;

        // Get the Appium driver instance
        AppiumDriver appiumDriver = (AppiumDriver) driver.getDriver();

        // Initialize TouchAction
        TouchAction<?> touchAction = new TouchAction<>((PerformsTouchActions) appiumDriver);

        // Coordinates for the first touch action
        int startX1 = 523, startY1 = 1900;
        int endX1 = 200, endY1 = 10;

        // Perform first touch action
        touchAction
                .longPress(LongPressOptions.longPressOptions()
                        .withPosition(PointOption.point(startX1, startY1))
                        .withDuration(Duration.ofSeconds(1))) // Long press for 1 second
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();

        // Wait for the next action
        Thread.sleep(2000);

        // Coordinates for the second touch action
        int startX2 = 523, startY2 = 1900;
        int endX2 = 500, endY2 = 20;

        // Perform second touch action
        touchAction
                .longPress(LongPressOptions.longPressOptions()
                        .withPosition(PointOption.point(startX2, startY2))
                        .withDuration(Duration.ofSeconds(1))) // Long press for 1 second
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();
        return this;

    }

    @Step("Click On AIRajhiMashorah Tab")
    public HomePage clickOnAIRajhiMashorah() {
        // driver.element().touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeDirection.RIGHT);
        driver.element().click(investFundsTab).click(internationalTab);
        driver.element().click(aiRajhiMashorahTab);
        ReportManager.LogResult("micPass", "Click On AIRajhiMashorah Tab", "Clicked AIRajhiMashorah Successfull");
        return this;
    }

    public HomePage clickOnSubscribe() {
        driver.element().scrollToElement(robo_Subscribe);
        driver.element().click(robo_Subscribe);
        ReportManager.LogResult("micPass", "Click on Subscribe Button", "Clicked On Subscribe Successfully");
        return this;
    }

    public HomePage ScrollToTheTop() throws InterruptedException {
        // Get screen size to calculate swipe coordinates
        Dimension screenSize = driver.getDriver().manage().window().getSize();
        int screenWidth = screenSize.getWidth();
        int screenHeight = screenSize.getHeight();

// Define swipe start and end points
        int startX = screenWidth / 2; // Middle of the screen horizontally
        int startY = screenHeight / 4; // Near the top
        int endY = screenHeight * 3 / 4; // Near the bottom
        for (int i = 1; i <= 4; i++) {
            utils.MoveToByCoordinates(driver, startX, startY, startX, endY);
        }
        ReportManager.LogResult("micPass", "Click on Subscribe Button", "Clicked On Subscribe Successfully");
        return this;
    }


}
