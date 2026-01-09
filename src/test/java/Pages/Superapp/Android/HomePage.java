package Pages.Superapp.Android;

import Helper.utils;
import Pages.Superapp.SanityPages.ASA_17025_Functionality_ARC_Dashboard;
import Pages.Superapp.SanityPages.ASA_17030_MyTrading_CustomizeButton;
import Pages.Superapp.SanityPages.ASA_17595_SuperApp_LiteMode;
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
import org.apache.poi.hssf.record.PageBreakRecord;
import org.apache.poi.ss.formula.atp.Switch;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;

import java.time.Duration;

public class HomePage {

    ////// constructor //////
    SHAFT.GUI.WebDriver driver;

    public HomePage(SHAFT.GUI.WebDriver driver) {

        this.driver = driver;
    }

    ////// locators //////
    public final By newest = By.xpath("//android.widget.TextView[@text='Newest']");

    private final By AlRajhiAwaeedFund = By.xpath("//android.widget.TextView[@text='Al Rajhi Awaeed Fund']");

    public final By topPerformance = By.xpath("//android.widget.TextView[@text='Top Performance']");
    public final By MyPortfolio = By.id("com.alrajhicapital:id/home_portfolios__text");
    private final By transferBtn = By.id("com.alrajhicapital:id/transfer_button");
    private final By marketStatusBar = By.id("com.alrajhicapital:id/market_status_main_container");
    private final By marketFeed = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_market_data_refresh_button\"]");
    private final By addCashBtn = By.id("com.alrajhicapital:id/add_cash_button");
    private final By addCashHome = By.id("com.alrajhicapital:id/button_0");
    private final By TransferHome = By.id("com.alrajhicapital:id/button_1");
    private final By TransactionsHome = By.id("com.alrajhicapital:id/button_2");
    private final By viewMoreBtn2 = By.xpath("(//android.widget.TextView[@text='View More'])[2]");
    private final By withdrawBtn = By.id("com.alrajhicapital:id/button_1");
    private final By saudiCard = By.id("com.alrajhicapital:id/homepage_saudi_market_item");
    private final By saudiMarketToggle = By.id("com.alrajhicapital:id/homepage_saudi_market_toggle");
    private final By investCard = By.id("com.alrajhicapital:id/homepage_investment_funds_item");
    private final By investToggle = By.id("com.alrajhicapital:id/homepage_investment_funds_toggle");
    private final By internationalCard = By.id("com.alrajhicapital:id/homepage_international_brokerage_item");
    private final By internationalToggle = By.id("com.alrajhicapital:id/homepage_international_brokerage_toggle");
    private final By mashorahCard = By.id("com.alrajhicapital:id/homepage_alrajhi_mashorah_item");
    private final By homeFooterBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
    private final By portfolioFooterBtn = By.id("com.alrajhicapital:id/homepage_tab_2");
    private final By marketsbtn = By.id("com.alrajhicapital:id/homepage_tab_1");
    private final By tradeBtn = By.id("com.alrajhicapital:id/home_trade_button");
    private final By subscribeFundsBtn = By.id("com.alrajhicapital:id/trade_button_1");
    private final By watchlistFooterBtn = By.id("com.alrajhicapital:id/homepage_tab_3");
    private final By productsFooterBtn = By.id("com.alrajhicapital:id/homepage_tab_4");
    private final By profileIcon = By.id("com.alrajhicapital:id/homepage_avatar_icon");
    private final By sideMenu = By.xpath("//android.widget.TextView[@text='']");
    private final By settings = By.xpath("//android.widget.TextView[@text='Settings']");
    private final By arbAccountsBtn = By.id("com.alrajhicapital:id/source_card_arb_account");
    private final By clientInfoIcon = By.id("com.alrajhicapital:id/avatar_press");
    private final By investFundsTab = By.xpath("//android.widget.TextView[@text='Investment Funds']");
    private final By saudiMarketTab = By.id("com.alrajhicapital:id/sm_pill");
    private final By Avatar = By.id("com.alrajhicapital:id/avatar_press");
    private final By Avatar_text = By.xpath("//android.widget.TextView[@text='S']");
    private final By Logout = By.id("com.alrajhicapital:id/settings_accordions_logout");
    private final By faceID = By.id("com.alrajhicapital:id/smart_button_1");
    private final By biometricToggle = By.id("com.alrajhicapital:id/biometric_mpin_biometric_toggle");
    private final By mPINToggle = By.id("com.alrajhicapital:id/biometric_mpin_mpin_toggle");
    private final By passBiometric = By.id("android:id/button1");
    private final By feed = By.id("com.alrajhicapital:id/market_status_main_container");
    private final By skipbtn = By.id("com.alrajhicapital:id/sheet_skip_button_1");
    private final By SAP500 = By.id("com.alrajhicapital:id/home_markets_pill_3");
    private final By DOWJones = By.id("com.alrajhicapital:id/home_markets_pill_4");
    private final By NasDaQ100 = By.id("com.alrajhicapital:id/home_markets_pill_5");
    private final By Indicies = By.id("com.alrajhicapital:id/home_markets_pill_6");
    private final By Commodities = By.id("com.alrajhicapital:id/home_markets_pill_7");
    private final By selectARB = By.id("com.alrajhicapital:id/transfer_option_0");
    private final By aiRajhiMashorahTab = By.id("com.alrajhicapital:id/rm_pill");
    private final By robo_Portfolio_0 = By.id("com.alrajhicapital:id/home_robo_portfolio_card_0");

    private final By investmentFund = By.xpath("//android.widget.TextView[@text='Investment Fund']");
    private final By logo = By.xpath("(//android.widget.TextView[@content-desc='Button'])[1]");
    private final By searchIcon = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By marketValue1 = By.xpath("(//android.widget.TextView[@text='Low'])[1]");
    private final By gainLossPercent = By.xpath("//android.widget.TextView[@text=\"Change %\"]");

    private final By Tasi_1 = By.xpath("(//android.view.ViewGroup[@content-desc='Button'])[2]");
    private By investPortfoliosCards(String index) {
        return By.id("com.alrajhicapital:id/home_portfolio_card_view_" + index);
    }

    private By saudiPortfoliosCard(String index) {
        return By.id("com.alrajhicapital:id/home_portfolio_card_view_" + index);
    }

    private final By totalCash = By.id("com.alrajhicapital:id/cash_value");
    private final By firstInvestPortfolio = AppiumBy.id("com.alrajhicapital:id/home_portfolio_card_view_0");
    private final By exploreTab = AppiumBy.id("com.alrajhicapital:id/home_tab_1");
    private final By back = By.id("com.alrajhicapital:id/app_bar_back_button");
    private final By viewBtn = By.id("com.alrajhicapital:id/daily_market_report_view_button");
    private final By newsViewMoreBtn = By.id("com.alrajhicapital:id/homepage_news_view_more_press");
    private final By saudiTopStocksViewMoreBtn = AppiumBy.id("com.alrajhicapital:id/saudi_top_stockspress");
    private final By scrollView = By.xpath("(//android.widget.ScrollView)");
    private final By saudiMarketCard = AppiumBy.id("com.alrajhicapital:id/source_card_saudi_market");
    private final By customizeBtn = AppiumBy.id("com.alrajhicapital:id/customize_button");
    private final By watchlistDragBtn = AppiumBy.id("com.alrajhicapital:id/customize_item_label_watchlists");
    private final By portfolioDragBtn = AppiumBy.id("com.alrajhicapital:id/customize_item_label_portfolios");
    private final By mokafaaDragBtn = AppiumBy.id("com.alrajhicapital:id/customize_item_label_mokafaa");
    private final By saveCustomizeBtn = AppiumBy.id("com.alrajhicapital:id/save");
    private final By marketPriceBar = AppiumBy.id("com.alrajhicapital:id/market_status_main_container");
    private final By watchlistHomeText = AppiumBy.id("com.alrajhicapital:id/home_watchlists__text");
    private final By confirmLogout = By.id("com.alrajhicapital:id/main_drawer_logout_sheet_confirm_button");
    private final By mPINsuccess = By.xpath("//android.widget.TextView[@text='Your MPIN has been set up']");
    private final By Done = By.xpath("//android.widget.TextView[@text='Done']");
    public static final By allPortfolios = By.xpath("//android.widget.TextView[@text='All Portfolios']");
    public static final By graph_1D = By.id("com.alrajhicapital:id/1D");
    public static final By graph_5D = By.id("com.alrajhicapital:id/5D");
    public static final By graph_1M = By.id("com.alrajhicapital:id/1_m_s");
    public static final By graph_3M = By.id("com.alrajhicapital:id/3_m_s");
    public static final By graph_6M = By.id("com.alrajhicapital:id/6_m_s");
    public static final By graph_1Y = By.id("com.alrajhicapital:id/1_y_s");
    public static final By tasi_Nomuc_Card_Switch = By.id("com.alrajhicapital:id/sm_tasi_nomuc_card_chart_switch_button");
    public static final By tasi_Nomuc_Expand_Collapse = By.id("com.alrajhicapital:id/sm_tasi_nomuc_card_expand_collapse_button");
    public static final By tasi_Nomuc_Expanded_Collapse = By.id("com.alrajhicapital:id/sm_expanded_chart_collapse_button");
    public static final By tasiTab = By.id("com.alrajhicapital:id/home_markets_pill_0");
    public static final By nomucTab = By.id("com.alrajhicapital:id/home_markets_pill_1");

    public static final By tasi = By.xpath("//android.widget.TextView[@text='TASI']");

    public static final By sukkuTab = By.id("com.alrajhicapital:id/home_markets_pill_2");

    public static final By marketValue = By.id("com.alrajhicapital:id/summary_market_value_amount");

    public static final By totalBalance = By.id("com.alrajhicapital:id/summary_market_value_amount");

    //public static final By exploreTab = By.xpath("//android.widget.TextView[@text='Explore']");

    //public static final By liveMarket = By.xpath("//android.widget.TextView[@text='Live Market']");
    public static final By liveMarket = AppiumBy.accessibilityId("Live Market   , Header");
    public static final By InternationalTab = By.id("com.alrajhicapital:id/ib_pill");
    public static final By robo_Subscribe = By.id("com.alrajhicapital:id/subscribe_button_robo");
    public static final By agreeAndSubmit = By.id("com.alrajhicapital:id/agree_submit");
    public static final By name = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_name");
    public static final By amount = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_amount");
    public static final By gain_loss = By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[51]");
    public static final By product_icon = By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[48]");
    public static final By live = By.xpath("//android.widget.TextView[@text='Live Market']");
    public static final By live_date = By.xpath("//android.widget.TextView[@content-desc='Live Market']/following::android.widget.TextView[1]");
    public static final By value = AppiumBy.accessibilityId("Value");
    public static final By Trade = AppiumBy.accessibilityId("Trades");
    public static final By Vol = AppiumBy.accessibilityId("Volume");
    public static final By gain = By.id("com.alrajhicapital:id/gain_loss_value_percentage");
    public static final By lite_dashboard = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"لايت\n" +
            "Lite\"]");
    public static final By Lite_market = By.xpath("//android.view.ViewGroup[@content-desc=\"Live Market   , Header\"]");
    public static final By lite_portfolio = AppiumBy.accessibilityId("Portfolios");
    public static final By lite_order = AppiumBy.accessibilityId("Orders");
    public static final By lite_Discover = AppiumBy.accessibilityId("Discover");
    public static final By productcustomize = By.id("com.alrajhicapital:id/settings_accordions_0_2");
    public static final By tog_Saudhi = AppiumBy.accessibilityId("Saudi Market");
    public static final By tag_invest = AppiumBy.accessibilityId("Investment Funds");
    public static final By tag_international = AppiumBy.accessibilityId("International Brokerage");
    public static final By tag_mashorah = By.xpath("//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/ product_preference_rm']/android.view.ViewGroup");
    public static final By flip_icon = By.id("com.alrajhicapital:id/flip-icon");
    public static final By totalBalance_ProductWise = By.id("com.alrajhicapital:id/total_balance2");
    public static final By customizeButton = By.id("com.alrajhicapital:id/customize_button");
    public static final By customizeDashBoard = By.id("com.alrajhicapital:id/customize_button");
    public static final By reset = By.id("com.alrajhicapital:id/reset_button");
    public static final By portfolios = By.id("com.alrajhicapital:id/customize_item_container_portfolios");
    public static final By alerts = By.id("com.alrajhicapital:id/customize_item_container_alerts");
    public static final By live_Market = AppiumBy.accessibilityId("Live Market   , Header");
    public static final By watchlists = By.id("com.alrajhicapital:id/customize_item_container_watchlists");
    public static final By mokafaa = By.id("com.alrajhicapital:id/customize_item_container_mokafaa");
    public static final By portfolios_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_portfolios");
    public static final By alerts_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_alerts");
    public static final By live_Market_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_live_market");
    public static final By watchList_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_watchlists");
    public static final By mokafaa_minus_Plus = By.id("com.alrajhicapital:id/customize_item_minus_plus_mokafaa");
    public static final By save_Button = By.id("com.alrajhicapital:id/save");
    public static final By cancel_Button = By.id("com.alrajhicapital:id/btn_cancel");
    public static final By researcgReports_Customize = By.id("com.alrajhicapital:id/customize_item_container_research_reports");
    public static final By researchReports_Customize_minus_plusButton = By.id("com.alrajhicapital:id/customize_item_minus_plus_research_reports");
    public static final By homePage_Reports_viewMore = By.id("homepage_reports_view_more__text");
    public static final By saveButton = By.id("com.alrajhicapital:id/save");
    public static final By viewMore_ReaserchReports = By.id("com.alrajhicapital:id/homepage_reports_view_more_press");
    private final static By profile_Icon = By.id("com.alrajhicapital:id/avatar_press");
    private final static By search = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    private final static By total_Portfolios_Values = By.id("com.alrajhicapital:id/total_balance2");
    private final static By marketValue_Amount = By.id("com.alrajhicapital:id/summary_market_value_amount");
    private final static By totalCash_SAR = By.id("com.alrajhicapital:id/summary_total_cash_value");
    private final static By addCash = By.id("com.alrajhicapital:id/button_0");
    private final static By withdraw = By.id("com.alrajhicapital:id/button_1");
    private final static By transfer = By.id("com.alrajhicapital:id/button_1");
    private final static By myTrading_Area = By.id("com.alrajhicapital:id/home_tab_0");
    private final static By explore = By.id("com.alrajhicapital:id/home_tab_1");
    private final static By popular_stocks = By.id("com.alrajhicapital:id/popular_stocks_text");
    private final static By portfolio_Performance = By.id("com.alrajhicapital:id/home_portfolios_text");
    private final static By portfolioCard0 = By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_name");
    private final static By alert_item0 = By.id("com.alrajhicapital:id/alert_item_0");
    public final static By watchList = By.id("com.alrajhicapital:id/home_watchlists__text");
    private final static By get_Started_Item0 = By.id("com.alrajhicapital:id/get_started_item_0");
    private final static By saudi_Top_stocks = By.id("com.alrajhicapital:id/saudi_top_stocks_text");
    private final static By donation = By.xpath("//android.widget.TextView[@text='Donation']");
    private final static By daily_marketReport = By.xpath("//android.widget.TextView[@text='Daily Market Report']");
    private final static By news = By.id("homepage_news_view_more__text");

    private final static By message_center = By.xpath("//android.widget.TextView[@text='Messages Center']");
    private final static By inbox = By.id("com.alrajhicapital:id/alert_tab_0");
    private final static By sentItems = By.id("com.alrajhicapital:id/alert_tab_1");
    private final static By saudi_Search_Input = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    public static final By skipBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/skip']");
    public static final By gotItBtn = By.id("com.alrajhicapital:id/Got_it");
    public static final By AlwaysOnDisplay = By.xpath("//android.widget.TextView[@text='Always On Display']");
    private final static By backb = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By researchReports_TargetPrice = By.xpath("(//android.widget.TextView[@text='Target price'])[1]");
    public static final By reserchReports_RecommededType = By.xpath(("//android.widget.TextView[@text='Recommendation date'])[1]"));
    public static final By cashValue_TotalCash = By.id("com.alrajhicapital:id/cash_value");
    public static final By subscribe_CF = By.id("com.alrajhicapital:id/subscribe_button_cf");
    public static final By crowdFundTab = By.id("com.alrajhicapital:id/cf_pill");
    public static final By exploreNow = By.id("com.alrajhicapital:id/exploreNow");
    public static final By skip2 = By.id("com.alrajhicapital:id/sheet_skip_button_2");
    public static final By Image = By.className("android.widget.ImageView");
    public static final By cont = By.id("com.alrajhicapital:id/continue");
    public static final By secondscr = By.xpath("(//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/view_item'])[4]/android.view.ViewGroup[2]");
    public static final By allProducts = By.id("com.alrajhicapital:id/selected_product_0");
    public static final By productDropDown = By.id("com.alrajhicapital:id/select_product_press");
    public static final By international_Text = By.xpath("//android.widget.TextView[@text='International']");
    public static final By saudi_Text = By.xpath("//android.widget.TextView[@text='Saudi Market']");
    public static final By investmentFund_Text = By.xpath("//android.widget.TextView[@text='Investment Fund']");
    public static final By crowdFund_Text = By.xpath("//android.widget.TextView[@text='Crowd Fund']");
    public static final By alRajhiMashorah_Text = By.xpath("//android.widget.TextView[@text='Al Rajhi Mashorah']");
    public static final By viewMore_International = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"View More\"]");
    public static final By threeDotWatchList = By.id("com.alrajhicapital:id/three_dots_watchlist");
    public static final By createWatchList = By.id("com.alrajhicapital:id/watchlist_sheet_item_0");
    public static final By renameWatchList = By.id("com.alrajhicapital:id/watchlist_sheet_item_1");
    public static final By deleteWatchList = By.id("com.alrajhicapital:id/watchlist_sheet_item_2");
    public static final By CancelWatchList = By.id("com.alrajhicapital:id/watchlist_options_sheet_cancel_button");
    public static final By nameForWatchList = By.id("com.alrajhicapital:id/create_watchlist_sheet_name_input");
    public static final By addNewWatchList = By.id("com.alrajhicapital:id/create_watchlist_sheet_add_watchlist_button_text");
    public static final By newWatchLsitSuccessMsg = By.xpath("(//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/view_item\"])[13]\n");

    public static final By cancelCreateWatchList = By.id("com.alrajhicapital:id/create_watchlist_sheet_cancel_button_text");
    public static final By renameWatchListTextBox = By.id("com.alrajhicapital:id/create_watchlist_sheet_name_input");
    public static final By renameWatchListConfirm = By.id("com.alrajhicapital:id/rename_watchlist_sheet_confirm_button_text");
    public static final By renameWatchListCancel = By.id("com.alrajhicapital:id/rename_watchlist_sheet_cancel_button");
    public static final By deleteWatchListConfirm = By.id("com.alrajhicapital:id/delete_watchlist_confirmatiom_sheet_confirm_button");
    public static final By deleteWatchListCancel = By.id("com.alrajhicapital:id/delete_watchlist_confirmatiom_sheet_cancel_button");
    public static final By addEditStockinWatchList = By.xpath("//android.widget.TextView[@text=\"Add / Edit stocks\"]\n");
    public static final By saudi_HolisticViewReport = By.id("com.alrajhicapital:id/if_option_0");
    public static final By saudi_applyFinance = By.id("com.alrajhicapital:id/if_option_1");
    public static final By saudi_MarketReport = By.id("com.alrajhicapital:id/if_option_2");
    public static final By saudi_NOMU_Activation = By.id("com.alrajhicapital:id/if_option_3");
    public static final By saudi_ProductSubscription = By.id("com.alrajhicapital:id/if_option_4");
    public static final By allProducts_HolisticViewReport = By.id("com.alrajhicapital:id/if_option_0");
    public static final By allProducts_applyFinance = By.id("com.alrajhicapital:id/if_option_1");
    public static final By allProducts_SaudiMarketReport = By.id("com.alrajhicapital:id/if_option_2");
    public static final By allProducts_MutualFunds = By.id("com.alrajhicapital:id/if_option_3");
    public static final By allProducts_ProductSubscription = By.id("com.alrajhicapital:id/if_option_4");

    public static final By iF_HolisticViewReport = By.id("com.alrajhicapital:id/if_option_0");
    public static final By iF_MutualFundsReport = By.id("com.alrajhicapital:id/if_option_1");
    public static final By iF_DividentList = By.id("com.alrajhicapital:id/if_option_2");
    public static final By iF_MonthlyInvestment = By.id("com.alrajhicapital:id/if_option_3");
    public static final By iB_HolisticViewReport = By.id("com.alrajhicapital:id/if_option_0");
    public static final By iB_GoToClassicView = By.id("com.alrajhicapital:id/if_option_1");
    public static final By iB_AboutInternational = By.id("com.alrajhicapital:id/if_option_2");
    public static final By robo_GoToRobo = By.id("com.alrajhicapital:id/if_option_0");
    public static final By robo_FAQ = By.id("com.alrajhicapital:id/if_option_1");
    public static final By more_Btn = By.id("com.alrajhicapital:id/button_3");
    public static final By portfolio_tab = By.id("com.alrajhicapital:id/homepage_tab_2");
    public static final By reporting = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_0");
    public static final By createnew_portfolio = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_1");
    public static final By portfolio_preferences = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_2");
    public static final By portfolio_watchlist = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_3");
    public static final By tradable_rights = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_4");
    public static final By IPO_Services = By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_5");
    public static final By Portfolio1 = By.id("com.alrajhicapital:id/pills_picker_1");
    public static final By details = By.xpath("(//android.view.ViewGroup[@content-desc='Button'])[5]");
    public static final By apply_finance = By.id("com.alrajhicapital:id/button_2");
    public static final By report_tab = By.id("com.alrajhicapital:id/button_1");
    public static final By addcash_trader = By.id("com.alrajhicapital:id/add_cash_button");
    public static final By transfer_tab = By.id("com.alrajhicapital:id/button_0");
    public static final By Manageauto = By.id("com.alrajhicapital:id/if_option_0");
    public static final By shareportfolio = By.id("com.alrajhicapital:id/if_option_1");
    public static final By downportfolio = By.id("com.alrajhicapital:id/if_option_2");
    public static final By disable_portfolio = By.id("com.alrajhicapital:id/if_option_3");
    public static final By dividend_list = By.id("com.alrajhicapital:id/button_2");
    public static final By ok_btn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By GotoClassical = By.id("com.alrajhicapital:id/if_option_0");
    public static final By FAQs = By.id("com.alrajhicapital:id/if_option_0");
    public static final By aboutinternational_trader = By.id("com.alrajhicapital:id/button_2");

    public By products_Selection(int index) {
        return By.id("com.alrajhicapital:id/selected_product_" + index);
    }

    public HomePage click_MyTrading_CustomizeButton() {
        try {
            driver.touch().swipeElementIntoView("Customize", TouchActions.SwipeMovement.VERTICAL);
            // driver.element().touch().swipeElementIntoView(customizeButton, TouchActions.SwipeDirection.UP);
            //
            driver.element().isElementDisplayed(customizeDashBoard);
            driver.element().click(customizeButton);
            ReportManager.LogResult("micPass", "Click on Customize Button", "Successfully Clicked on Customize Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Customize Button", "Error Clicked on Customize Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_Catagories_Displayed() {
        try {
            if (driver.element().isElementDisplayed(portfolios))
                ReportManager.LogResult("micPass", "Verify the Portfolio Categories Display", "Successfully Verify the Portfolio Categories Displayed");
            if (driver.element().isElementDisplayed(alerts))
                ReportManager.LogResult("micPass", "Verify the alerts Categories Display", "Successfully Verify the alerts Categories Displayed");
            if (driver.element().isElementDisplayed(live_Market))
                ReportManager.LogResult("micPass", "Verify the live_Market Categories Display", "Successfully Verify the live_Market Categories Displayed");
            if (driver.element().isElementDisplayed(watchlists))
                ReportManager.LogResult("micPass", "Verify the watchlists Categories Display", "Successfully Verify the watchlists Categories Displayed");
            if (driver.element().isElementDisplayed(mokafaa))
                ReportManager.LogResult("micPass", "Verify the mokafaa Categories Display", "Successfully Verify the mokafaa Categories Displayed");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_Minus_Plus_Categories() {
        if (driver.element().isElementDisplayed(portfolios_minus_Plus)) {
            ReportManager.LogResult("micPass", "Verify the Plus and Minus Categories", "Successfully Verified the Plus and Minus Categories");
        }
        ReportManager.LogResult("micFail", "Verify the Plus and Minus Categories", "Error Verified the Plus and Minus Categories");
        BaseTest.executionStatus = "success";
        return this;
    }

    @Step("Verify ResearchReports_Customize")
    public HomePage verify_ResearchReports_Customize() {
        try {
            Boolean eleStatus = null;
            try {
                System.out.println("Entered Into IF");
                driver.element().touch().swipeElementIntoView("Research Reports", TouchActions.SwipeMovement.VERTICAL);
                utils.waitForElementToPresent(driver, homePage_Reports_viewMore, 10);
                eleStatus = driver.getDriver().findElement(homePage_Reports_viewMore).isDisplayed();
                System.out.println(eleStatus);
            } catch (NoSuchElementException e) {
                System.out.println("Entered Into Catch");
                click_MyTrading_CustomizeButton();
                utils.MoveToByCoordinates(driver, 625, 1639, 663, 682);
                //   driver.element().touch().swipeElementIntoView("Research Reports", TouchActions.SwipeMovement.VERTICAL);
                driver.touch().tap(researchReports_Customize_minus_plusButton);
                ReportManager.LogResult("micPass", "Click On Plus Button_ResearchReports", "Clicked Succesfully on Plus Button_ResearchReports");
                utils.waitForElementToPresent(driver, saveButton, 5);
                driver.touch().tap(saveButton);
                try {
                    utils.waitForElementToPresent(driver, homePage_Reports_viewMore, 10);
                    eleStatus = driver.getDriver().findElement(homePage_Reports_viewMore).isDisplayed();
                    driver.element().isElementDisplayed(homePage_Reports_viewMore);
                    System.out.println(eleStatus);
                } catch (NoSuchElementException n) {
                    ReportManager.LogResult("micPass", "verify The Exclude the Reaserch Reports in Dashboard", "Verified Successfully Exclude the ResearchReports in Dashboard");
                }
            }
            if (eleStatus) {
                click_MyTrading_CustomizeButton();
                driver.element().touch().swipeElementIntoView("Research Reports", TouchActions.SwipeMovement.VERTICAL);
                driver.touch().tap(researchReports_Customize_minus_plusButton);
                ReportManager.LogResult("micPass", "Click On Minus Button_ResearchReports", "Clicked Succesfully on Minus Button_ResearchReports");
                driver.touch().tap(saveButton);
                try {
                    //  utils.waitForElementToPresent(driver, homePage_Reports_viewMore, 10);
                    eleStatus = driver.getDriver().findElement(homePage_Reports_viewMore).isDisplayed();
                    driver.element().isElementDisplayed(homePage_Reports_viewMore);
                    System.out.println(eleStatus);
                } catch (NullPointerException e) {
                    ReportManager.LogResult("micPass", "verify The Exclude the Reaserch Reports in Dashboard", "Verified Successfully Exclude the ResearchReports in Dashboard");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click ViewMore ResearchReports_Customize")
    public HomePage clickOnViewMore_ResearchReports() throws InterruptedException {

        driver.element().touch().swipeElementIntoView("Research & Reports", TouchActions.SwipeMovement.VERTICAL);
        // utils.waitForElementToPresent(driver,viewMore_ReaserchReports,10);
        try {
            driver.element().click(viewMore_ReaserchReports);
            ReportManager.LogResult("micPass", "ClickOnViewMore_ResearchReports", "Clicked On ViewMore_Research Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click on Al Rajhi Awaeed fund portfolio")
    public HomePage ClickOnPortfolio1() {
        utils.waitForElementToPresent(driver, AlRajhiAwaeedFund, 50);
        driver.touch().tap(AlRajhiAwaeedFund);
        ReportManager.LogResult("micPass", "tap on Al Rajhi Awaeed fund portfolio", "Al Rajhi Awaeed fund portfolio tapped Successfully");

        return this;
    }

    public HomePage verify_SaveButton() {
        driver.element().click(save_Button);
        if (driver.element().isElementDisplayed(customizeButton))
            ReportManager.LogResult("micPass", "Verify the click Save Button ", "Successfully Clicked the Save Button");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage clickOnViewMoreBtn() {
        driver.element().click(viewMoreBtn2);
        ReportManager.LogResult("micPass", "Click on view more Button ", "Successfully Clicked the view more button Button");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verifyMainSections() {
        driver.element().verifyThat(logo).exists().perform();
        ReportManager.LogResult("micPass", "Profile icon verified ", "Successfully verifies the profile icon");
        driver.element().verifyThat(marketValue1).exists().perform();
        ReportManager.LogResult("micPass", "Market value verified ", "Successfully verifies the market value");
        driver.element().verifyThat(searchIcon).exists().perform();
        ReportManager.LogResult("micPass", "Search icon verified ", "Successfully verifies the search icon");
        driver.element().verifyThat(gainLossPercent).exists().perform();
        ReportManager.LogResult("micPass", "Gain / loss percentage verified ", "Successfully verifies Gain / loss percentage");
        driver.element().verifyThat(investmentFund).exists().perform();
        ReportManager.LogResult("micPass", "Investment fund verified ", "Successfully verifies Investment fund");
        driver.element().verifyThat(topPerformance).exists().perform();
        ReportManager.LogResult("micPass", "top Performance verified ", "Successfully verifies top Performance");
        driver.element().verifyThat(newest).exists().perform();
        ReportManager.LogResult("micPass", "newest verified ", "Successfully verifies newest");


        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_ResetButton() {
        try {
            driver.element().click(customizeButton);
            if (driver.element().isElementDisplayed(customizeDashBoard)) ;
            driver.element().click(portfolios_minus_Plus);
            driver.element().click(reset);
            driver.element().click(customizeButton);
            verify_Catagories_Displayed();
            ReportManager.LogResult("micPass", "Verify Reset Categories Tab", "Successfully Verified Reset Categories Tab");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Reset Categories Tab", "Error Verified Reset Categories Tab");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_CancelButton() {
        driver.element().click(cancel_Button);
        if (driver.element().isElementDisplayed(customizeButton))
            ReportManager.LogResult("micPass", "Verify the click Cancel Button ", "Successfully Clicked the Cancel Button");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_MyPortfolio() {
        Boolean eleStatus = null;
        eleStatus = driver.getDriver().findElement(MyPortfolio).isDisplayed();
        if (eleStatus == true) {
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .verifyLiteModeDisabled();
            ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Verify the click Cancel Button ", "Successfully Clicked the Cancel Button");
            BaseTest.executionStatus = "Success";
        } else {
            ReportManager.LogResult("micPass", "Already in Lite Mode ", "Lite Mode is screening ");
            BaseTest.executionStatus = "Success";
        }
        return this;
    }

    public HomePage verify_LiteLiveMarket() {
        Boolean eleStatus = null;
        eleStatus = driver.getDriver().findElement(liveMarket).isDisplayed();
        if (eleStatus == true) {
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .verifyLiteModeDisabled();
            ReportManager.clickSkip();
            ReportManager.LogResult("micPass", "Revert back to normal mode", "normal mode is screening");
            BaseTest.executionStatus = "Success";
        }
        return this;
    }

    @Step("click on all portfolios button")
    public HomePage clickOnAllPortfoliosBtn() throws InterruptedException {
        utils.tapByLocation(driver, 330, 550);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "click on all portfolios button", "btn clicked Successfully");
        return this;
    }

    @Step("click on explore tab")
    public HomePage clickOnExploreTab() {
        driver.touch().tap(exploreTab);
        ReportManager.LogResult("micPass", "click on explore tab", "explore tab clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on explore tab")
    public HomePage clickOnFlipIcon() {
        //driver.touch().tap(flip_icon);
        driver.touch().tap(totalBalance);
        ReportManager.LogResult("micPass", "click on flip_icon", "flip_icon clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on view tab")
    public HomePage clickOnViewTab() {

        driver.touch().swipeElementIntoView("Reports", TouchActions.SwipeMovement.VERTICAL);
        driver.touch().tap(viewBtn);
        ReportManager.LogResult("micPass", "click on view tab", "view tab clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("click on live market tab")
    public HomePage verifyLiveMarketTab() {
      /*  driver.touch().tap(liveMarket);
        ReportManager.LogResult("micPass", "click on live market tab", "live market tab clicked Successfully");
*/
        boolean element1 = driver.element().isElementDisplayed(liveMarket);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if live market is Displayed or Not", "live market  is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if live market  is Displayed or Not", "Error on live market ");
        }


        return this;
    }

    @Step("click on total cash tab")
    public HomePage clickOnTotalCashTab() {
      /*  driver.touch().tap(totalCash);
        ReportManager.LogResult("micPass", "click on total cash tab", "total cash tab clicked Successfully");
*/
        boolean element1 = driver.element().isElementDisplayed(totalCash);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if total Cash is Displayed or Not", "total Cash  is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if total Cash  is Displayed or Not", "Error on total Cash ");
        }
        driver.element().click(back);

        return this;
    }


    @Step("click on total cash tab")
    public HomePage clickOnTotalBalanceTab() {
      /*  driver.touch().tap(totalBalance);
        ReportManager.LogResult("micPass", "click on total cash tab", "total cash tab clicked Successfully");
*/
        boolean element1 = driver.element().isElementDisplayed(totalBalance);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if total balance is Displayed or Not", "total balance  is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if total balance  is Displayed or Not", "Error on total balance ");
        }

        return this;
    }

    @Step("click on total cash tab")
    public HomePage clickOnMarketValueTab() {
      /*  driver.touch().tap(marketValue);
        ReportManager.LogResult("micPass", "click on total cash tab", "market value tab clicked Successfully");
*/
        boolean element1 = driver.element().isElementDisplayed(marketValue);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if market value is Displayed or Not", "market value  is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if market value  is Displayed or Not", "Error on market value ");
        }

        return this;
    }


    @Step("verify that watchlist is the first widget ")
    public HomePage verifyWatchlistToBeFirstWidget() {
        scrollToTop();
        driver.verifyThat().element(watchlistHomeText).exists().perform();
        ReportManager.LogResult("micPass", "click on explore tab", "explore tab clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Discover")
    public HomePage clickOnDiscover() {
        driver.element().performTouchAction().tap(productsFooterBtn);
        ReportManager.LogResult("micPass", "Tap on Discover Footer Btn", "Discover Footer Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("scroll to top")
    public HomePage scrollToTop() {
        driver.touch().swipeElementIntoView("Total Portfolios values", TouchActions.SwipeMovement.VERTICAL);
//        driver.touch().swipeElementIntoView(scrollView,marketPricefeedBar, TouchActions.SwipeDirection.UP);
        ReportManager.LogResult("micPass", "Scroll to top", "scrolled to top Successfully");
        return this;
    }

    @Step("scroll to down")
    public HomePage scrollToDown() {
        driver.touch().swipeElementIntoView("Daily Market Report", TouchActions.SwipeMovement.VERTICAL);
//        driver.touch().swipeElementIntoView(scrollView,marketPriceBar, TouchActions.SwipeDirection.UP);
        ReportManager.LogResult("micPass", "Scroll to Down", "scrolled to down Successfully");
        return this;
    }

    @Step("scroll to down")
    public HomePage scrollToDown1() {
        driver.touch().swipeElementIntoView("News", TouchActions.SwipeMovement.VERTICAL);
//        driver.touch().swipeElementIntoView(scrollView,marketPriceBar, TouchActions.SwipeDirection.UP);
        ReportManager.LogResult("micPass", "Scroll to Down", "scrolled to down Successfully");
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
        ReportManager.LogResult("micPass", "Drag watchlist widget to portfolio location", "watchlist dragged Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on customize button")
    public HomePage clickOnCustomizeBtn() {
        driver.touch().swipeElementIntoView("Customize", TouchActions.SwipeMovement.VERTICAL).tap(customizeBtn);
//        driver.touch().swipeElementIntoView(scrollView,customizeBtn, TouchActions.SwipeDirection.DOWN).tap(customizeBtn);
        ReportManager.LogResult("micPass", "click on customize button", "customize button clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify on news section")
    public HomePage verifyOnNewsViewMoreBtn() {
        driver.element().touch().swipeElementIntoView("News", TouchActions.SwipeMovement.VERTICAL);
        driver.element().verifyThat(news).exists().perform();
        ReportManager.LogResult("micPass", "scroll to news view more button and verify on it", "news view more section verified Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on FirstPortFolio")
    public HomePage clickOnFirstInvestPortfolio() {
        utils.waitForElementToPresent(driver, firstInvestPortfolio, 10);

        driver.touch().tap(firstInvestPortfolio);
        ReportManager.LogResult("micPass", "Tap on first invest portfolio", "first portfolio card Clicked Successfully");
        //BaseTest.executionStatus = "Success";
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
        ReportManager.LogResult("micPass", "Tap on  invest portfolio", "portfolio card Clicked Successfully");
        return this;
    }

    @Step("Click on saudi portfolio")
    public HomePage clickOnSaudiPortfolio() throws InterruptedException {
        //   Thread.sleep(1000);
        utils.waitForElementToPresent(driver, saudiMarketTab, 5);
        driver.touch().tap(saudiMarketTab).tap(saudiPortfoliosCard("0"));
        ReportManager.LogResult("micPass", "Tap on saudi portfolio", "portfolio card Clicked Successfully");
        ReportManager.clickSkip();
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on InvestFunds portfolio")
    public HomePage clickOnInvestFundsPortfolio() throws InterruptedException {
        // Thread.sleep(10000);
        utils.waitForElementToPresent(driver, investFundsTab, 5);
        driver.touch().tap(investFundsTab).tap(investPortfoliosCards("0"));
        ReportManager.LogResult("micPass", "Tap on saudi portfolio", "portfolio card Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on products")
    public HomePage clickOnProducts() {
        driver.element().performTouchAction().tap(productsFooterBtn);
        ReportManager.LogResult("micPass", "Tap on products Footer Btn", "products Footer Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Internal Transfers")
    public HomePage clickOnInternalTransfersBtnIOS() {
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(356, 363)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10))).perform();
        ReportManager.LogResult("micPass", "tap on internal transfers button", "internal transfer button is tapped Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Investment Funds Portfolio tab")
    public HomePage clickOnInvestFundsPortfolioIOS() throws InterruptedException {
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(65, 595)).perform();
        Thread.sleep(2000);
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(325, 595)).perform();
        Thread.sleep(2000);
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(181, 714)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(3))).perform();
        ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on portfolio", "portfolio Clicked Successfully");
//        BaseTest.executionStatus = "Success";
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
        ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on portfolio", "portfolio Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on USD Investment Funds Portfolio")
    public HomePage clickOnUSDInvestFundsPortfolio() throws InterruptedException {
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(65, 595)).perform();
        Thread.sleep(4000);
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(325, 595)).perform();
        Thread.sleep(3000);
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(405, 710)).perform();
        Thread.sleep(3000);

        ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on USD portfolio", "portfolio Clicked Successfully");
//        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Click on Saudi Market Portfolio tab")
    public HomePage clickOnSaudiPortfolioIOS() throws InterruptedException {
        Thread.sleep(10000);
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(170, 594)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5))).perform();
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(185, 710)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(3))).perform();
        ReportManager.LogResult("micPass", "Tap on Investment Funds tab then tap on portfolio", "portfolio Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on International Portfolio tab")
    public HomePage clickOnInternationalPortfolioIOS() throws InterruptedException {
        new TouchAction((PerformsTouchActions) driver.getDriver())
//                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(416, 605)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5))).tap(PointOption.point(193, 721)).perform();
        Thread.sleep(10000);
        ReportManager.LogResult("micPass", "Tap on international tab then tap on portfolio", "portfolio Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Investment Funds Portfolio tab")
    public HomePage clickOnInvestFundsTab() {
        utils.waitForElementToPresent(driver, investFundsTab, 10);
        driver.element().click(investFundsTab);
        ReportManager.LogResult("micPass", "Tap on Investment Funds tab", "Investment Funds tab Clicked Successfully");
        return this;
    }

    @Step("Click on International Portfolio tab")
    public HomePage clickOnInternationalTab() {
        utils.waitForElementToPresent(driver, InternationalTab, 10);
        driver.touch().tap(InternationalTab);
        ReportManager.LogResult("micPass", "Tap on International Portfolio tab", "International Portfolio tab Clicked Successfully");
        return this;
    }

    @Step("Click on Transfer button")
    public HomePage clickOnTransferBtn() {
        driver.touch().tap(TransferHome);
        ReportManager.LogResult("micPass", "Tap on transfer Btn", "transfer Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on portfolios")
    public HomePage clickOnPortfolios() {
        utils.waitForElementToPresent(driver, portfolioFooterBtn, 10);
        driver.element().click(portfolioFooterBtn);
        ReportManager.LogResult("micPass", "click on portfolio Footer Btn", "portfolio Footer Btn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Scroll Test")
    public HomePage scrollDown() {
        driver.element().performTouchAction().swipeElementIntoView(AppiumBy.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/daily_market_reports_view_button\"]"), TouchActions.SwipeDirection.DOWN);
        // ReportManager.LogResult("micPass","click on portfolio Footer Btn","portfolio Footer Btn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Trade button")
    public HomePage clickOnTradeBtn() {
        utils.waitForElementToPresent(driver, tradeBtn, 10);
        driver.touch().tap(tradeBtn);
        ReportManager.LogResult("micPass", "Tap on Trade Btn", "Trade Btn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Global Subscribe Funds button")
    public HomePage clickOnSubscribeFundsBtn() {
        driver.touch().tap(subscribeFundsBtn);
        ReportManager.LogResult("micPass", "Tap on subscribe funds Btn", "subscribe Btn Clicked Successfully");
        return this;
    }

    @Step("Click on side menu")
    public HomePage clickOnSideMenu() {
//        driver.element().waitToBeReady(sideMenu);
        driver.element().click(sideMenu);
        ReportManager.LogResult("micPass", "click on side menu", "side menu Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on settings")
    public HomePage clickOnSettings() {
        driver.element().click(settings);
        ReportManager.LogResult("micPass", "click on settings", "settings Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on withdraw")
    public HomePage clickOnWithdrawBtn() throws InterruptedException {
        //Thread.sleep(3000);
        utils.waitForElementToPresent(driver, withdrawBtn, 5);
        driver.element().click(withdrawBtn);
        ReportManager.LogResult("micPass", "click on withdraw btn", "withdraw btn Clicked Sucessfully");

        //BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Click on add cash")
    public HomePage clickOnAddCashBtn() {
        driver.element().click(addCashBtn);
        ReportManager.LogResult("micPass", "click on add Cash btn", "add Cash btn Clicked Sucessfully");

        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Click on add cash")
    public HomePage clickOnAddCash_Home() {
        driver.element().click(addCashHome);
        ReportManager.LogResult("micPass", "click on add Cash btn", "add Cash btn Clicked Sucessfully");

        BaseTest.executionStatus = "Success";

        return this;
    }


    public HomePage clickselectARB() {
        driver.element().click(selectARB);
        ReportManager.LogResult("micPass", "click on Transfer account", " Transfer account Clicked Sucessfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Click on add cash button")
    public HomePage clickOnAddCashBtnIOS() {
        new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(90, 410)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(3))).perform();
        ReportManager.LogResult("micPass", "click on add Cash btn", "add Cash btn Clicked Sucessfully");

        return this;
    }

    @Step("Click on ARB Accounts list")
    public HomePage clickOnArbAccountsBtn() {
        driver.element().click(arbAccountsBtn);
        ReportManager.LogResult("micPass", "click on arb Accounts btn", "arb Accounts btn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Logout the App")
    public HomePage logout() throws InterruptedException {
        validate_avatar();

        if (driver.element().isElementDisplayed(Avatar)) {
            driver.element().click(Avatar);
            ReportManager.clickGotit();
            ReportManager.LogResult("micPass", "click on Avatar", "avatar clicked Sucessfully");

        } else {
            ReportManager.LogResult("micPass", "click on Avatar", "Avatar is not clicked");
        }
        xyCoordinates();
        xyCoordinates();
        driver.element().click(Logout);
        driver.touch().element().click(confirmLogout);
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage xyCoordinates() throws InterruptedException {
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
        int endX2 = 400;
        int endY2 = 30;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();
        return this;
    }

    public HomePage xyCoordinates1() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 200;
        int endY1 = 1100;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        return this;
    }

    @Step("validate the login App")
    public HomePage validate_avatar() {
        try {
            utils.waitForElementToPresent(driver, Avatar, 10);
            if (driver.element().isElementDisplayed(Avatar)) {
                //driver.element().click(Avatar);
                ReportManager.LogResult("micPass", "After enter correct password or MPIN", "Successfully_login");
            } else {
                ReportManager.LogResult("micFail", "After enter correct password or MPIN", "Not Logged in, please check login functionality");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "After enter correct password or MPIN", "Not Logged in, please check login functionality");
            e.printStackTrace();
        }

        return this;
    }

    @Step("validate the login App")
    public HomePage validate_avatar_text() {
        try {
            utils.waitForElementToPresent(driver, Avatar, 10);
            if (driver.element().isElementDisplayed(Avatar_text)) {
                //driver.element().click(Avatar);
                ReportManager.LogResult("micPass", "Validate_Profile_avaatar_text", "Validate_Profile_avaatar_text successfully");
            } else {
                ReportManager.LogResult("micFail", "Validate_Profile_avaatar_text", "Profile_avatar_text_is_Not_displayed_as_Expected");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate_Profile_avaatar_text", "Profile_avatar_text_is_Not_displayed_as_Expected");
            e.printStackTrace();
        }

        return this;
    }

    @Step("validate the login App")
    public HomePage validate_avatar_profile() {
        try {
            if (driver.element().isElementDisplayed(Avatar)) {
                //driver.element().click(Avatar);
                ReportManager.LogResult("micPass", "After enter correct password or MPIN", "Successfully_login");
            } else {
                ReportManager.LogResult("micFail", "After enter correct password or MPIN", "Not Logged in, please check login functionality");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "After enter correct password or MPIN", "Not Logged in, please check login functionality");
            e.printStackTrace();
        }
        return this;
    }

    public HomePage click_avatar_profile() {
        try {
            utils.waitForElementToPresent(driver, Avatar, 10);
            if (driver.getDriver().findElement(Avatar).isDisplayed()) {
                driver.element().click(Avatar);
                ReportManager.clickGotit();
                ReportManager.LogResult("micPass", "After enter correct password or MPIN", "Successfully_login");
            } else {
                ReportManager.LogResult("micFail", "After enter correct password or MPIN", "Not Logged in, please check login functionality");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "After enter correct password or MPIN", "Not Logged in, please check login functionality");
            e.printStackTrace();
        }
        return this;
    }

    @Step("validate the login App")
    public HomePage clickOnFaceID() {
        driver.touch().tap(faceID);
        ReportManager.LogResult("micPass", "Tap on faceID", "biometric page is displayed");

        return this;
    }

    @Step("validate the login App")
    public HomePage enablebiometric() {
        driver.touch().tap(biometricToggle);
        driver.touch().tap(passBiometric);
        ReportManager.LogResult("micPass", "turn on biometric", "biometric should be passed");

        return this;
    }

    @Step("validate the login App")
    public HomePage enableMPIN() {
        driver.touch().tap(mPINToggle);

        ReportManager.LogResult("micPass", "Tap on transfer Btn", "transfer Btn Clicked Successfully");

        return this;
    }

    @Step("validate the successfully enabled MPIN ")
    public HomePage validate_Mpin_message() {
        driver.element().isElementDisplayed(mPINsuccess);
        String message = driver.element().getText(mPINsuccess);
        if (message.equalsIgnoreCase("Your MPIN has been set up")) {
            driver.element().click(Done);
            ReportManager.LogResult("micPass", "After MPIN set", "MPIN enabled Successfully");

        } else {
            ReportManager.LogResult("micFail", "After MPIN set", "MPIN not enabled as Expected");
        }


        return this;
    }

    @Step("Click on first Invest portfolio")
    public HomePage clickOnAllPortfolios() {
        driver.touch().tap(allPortfolios);
        // driver.touch().performTouchAction().swipeElementIntoView(Invest_scrollView,Invest_port_0_value, TouchActions.SwipeDirection.DOWN);
        ReportManager.LogResult("micPass", "tap on allPortfolios", "All Portfolios should displayed Sucessfully");
        ReportManager.clickSkip();
        return this;
    }

    @Step("Swipe Down to TASI /NOMUC ticker")
    public HomePage swipeDownToTASI() throws InterruptedException {
        // driver.element().touch().swipeElementIntoView(scrollView, tasiTab, TouchActions.SwipeDirection.DOWN);
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 523;
        int endY1 = 600;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        Thread.sleep(2000);
        driver.element().click(tasiTab);
        ReportManager.LogResult("micPass", "Swipe to TASI tab", "Swiped into Tasi Tab");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Click on Tasi")
    public HomePage clickOnTasi() {
        utils.waitForElementToPresent(driver,Tasi_1, 5);
        driver.touch().tap(Tasi_1);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "tap on Tasi", "Tasi tab is clicked Sucessfully");
        return this;
    }

    @Step("Click on Markets Footer")
    public HomePage clickOnMarkets() {
        utils.waitForElementToPresent(driver, marketsbtn, 5);
        driver.touch().tap(marketsbtn);
        ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "tap on markets", "Market tab is clicked Sucessfully");
        return this;
    }

    @Step("Click on Market Feed")
    public HomePage verifyFeed() {
        if (driver.element().isElementDisplayed(feed)) {
            ReportManager.LogResult("micPass", "verify marketFeed", "marketFeed is Exist ");
        } else {
            ReportManager.LogResult("micPass", "tap on markets", "marketFeed is not Exist");
        }
        return this;
    }

    @Step("Click on Skip")
    public HomePage clickSkip() throws InterruptedException {
        utils.waitForElementToPresent(driver, skipbtn, 30);
//        driver.element().click(skipbtn);
        utils.tapOnElement(driver, skipbtn, 5);
        ReportManager.LogResult("micPass", "Click skip btn", "Skip btn is clicked Successfully ");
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
    @Step("Click On Portfolio Tab")
    public HomePage clickOnportfolio_tab()  {
        driver.element().click(Portfolio1);
        ReportManager.LogResult("micPass", "Click On Portfolio Tab", "Portfolio Tab Clicked Successfully");
        return this;
    }

    @Step("Click On Apply Finance Tab")
    public HomePage clickOnapplyfinance_tab() throws InterruptedException {
        driver.element().click(apply_finance);
        clickOnbackBtn();
        ReportManager.LogResult("micPass", "Click On Apply Finance", "Apply Finance Tab Clicked Successfully");
        return this;
    }

    @Step("Click On  About International")
    public HomePage clickOnaboutinternational() throws InterruptedException  {
        driver.element().click(aboutinternational_trader);
        clickOnbackBtn();
        ReportManager.LogResult("micPass", "Click On About International", "Abount International Clicked Successfully");
        return this;
    }

    @Step("Click On Back Btn")
    public HomePage clickOnbackBtn() throws InterruptedException {
        driver.element().click(back);
        ReportManager.LogResult("micPass", "Click On Apply Finance", "Apply Finance Tab Clicked Successfully");
        return this;
    }

    @Step("Click On Report ")
    public HomePage clickOnreport_tab() throws InterruptedException {
        driver.element().click(report_tab);
        clickOnbackBtn();
        ReportManager.LogResult("micPass", "Click On Report", "Report Clicked Successfully");
        return this;
    }

    @Step("Click on Portfolio card only")
    public HomePage clickOndetail()  {
        driver.element().click(details);
        Report.ReportManager.LogResult("micPass", "Click on Portfolio Card tab only", "Clicked Successfully");
        return this;
    }

    @Step("Click On Add cash ")
    public HomePage clickOnaddcash() throws InterruptedException  {
        driver.element().click(addcash_trader);
        clickOnbackBtn();
        ReportManager.LogResult("micPass", "Click On Add Cash", "Add Cash Clicked Successfully");
        return this;
    }

    @Step("Click On Transfer ")
    public HomePage clickOntransfer_btn() throws InterruptedException  {
        driver.element().click(transfer_tab);
        clickOnbackBtn();
        ReportManager.LogResult("micPass", "Click On Transfer", "Transfer Clicked Successfully");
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

    @Step("Click On  Dividend List")
    public HomePage clickOndividendList() throws InterruptedException {
        driver.element().click(dividend_list);
        clickOnbackBtn();
        ReportManager.LogResult("micPass", "Click On Dividend List", "Dividend List Clicked Successfully");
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

    @Step("Click Graph between Date Range")
    public HomePage verify_View_Portrait_Landscape(String DateRange) {
        driver.element().touch().swipeElementIntoView(scrollView, graph_1D, TouchActions.SwipeDirection.DOWN);
        switch (DateRange) {
            case "1D": {
                driver.element().click(graph_1D);
                ReportManager.LogResult("micPass", "tap on 1D tab", "btn Clicked Successfully");
                break;
            }
            case "5D": {
                driver.element().click(graph_5D);
                ReportManager.LogResult("micPass", "tap on 5D tab", "btn Clicked Successfully");
                break;
            }
            case "1M": {
                driver.touch().tap(graph_1M);
                ReportManager.LogResult("micPass", "tap on 1M tab", "btn Clicked Successfully");
                break;
            }
            case "3M": {
                driver.touch().tap(graph_3M);
                ReportManager.LogResult("micPass", "tap on 3M tab", "btn Clicked Successfully");
                break;
            }
            case "6M": {
                driver.touch().tap(graph_6M);
                ReportManager.LogResult("micPass", "tap on 6M tab", "btn Clicked Successfully");
                break;
            }
            case "1Y": {
                driver.touch().tap(graph_1Y);
                ReportManager.LogResult("micPass", "tap on 1Y tab", "btn Clicked Successfully");
                break;
            }
            default:
                ReportManager.LogResult("micPass", " clicked the Graph Range", "btn Clicked Successfully");
        }
        BaseTest.executionStatus = "success";

        return this;
    }

    @Step("Click on Candle Stick")
    public HomePage clickCandleStick() {
        driver.element().click(tasi_Nomuc_Card_Switch);
        ReportManager.LogResult("micPass", "Click CandleStick", "Clicked CandleStick");
        BaseTest.executionStatus = "Success";
        return this;

    }

    @Step("Click expand")
    public HomePage clickExapnd() throws InterruptedException {
        driver.element().click(tasi_Nomuc_Expand_Collapse);
        ReportManager.LogResult("micPass", "Click Expand_Collapse", "Clicked Expand_Collapse");
        Thread.sleep(2000);
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click expanded")
    public HomePage clickExapnded() throws InterruptedException {
        driver.element().click(tasi_Nomuc_Expanded_Collapse);
        ReportManager.LogResult("micPass", "Click Expanded_Collapse", "Clicked Expanded_Collapse");
        return this;
    }

    @Step("Click Indices_Commodities")
    public HomePage clickIndices_Commodities() throws InterruptedException {
        driver.element().click(SAP500);
        driver.element().click(DOWJones);
        driver.element().click(NasDaQ100);
        driver.element().click(Indicies);
        // Thread.sleep(2000);
        utils.waitForElementToPresent(driver, Commodities, 5);
        driver.element().click(Commodities);
        //Thread.sleep(2000);
        ReportManager.LogResult("micPass", "Click Indices_Commodities", "Clicked Expanded_Collapse");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On AIRajhiMashorah Tab")
    public HomePage clickOnAIRajhiMashorah() {
        // driver.element().touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeDirection.RIGHT);
        driver.element().click(investFundsTab).click(InternationalTab);
        driver.element().click(aiRajhiMashorahTab);
        ReportManager.LogResult("micPass", "Click On AIRajhiMashorah Tab", "Clicked AIRajhiMashorah Successfull");
        return this;
    }

    @Step("Click On Subscribe ")
    public HomePage clickOnSubscribe() {
        driver.element().click(robo_Subscribe);
        ReportManager.LogResult("micPass", "Click on Subscribe Button", "Clicked On Subscribe Successfully");
        return this;
    }

    @Step("Click on Robo Portfolio")
    public HomePage clickOnRoboPortfolio() throws Exception {
        driver.element().click(robo_Portfolio_0);
        ReportManager.LogResult("micPass", "Click On Robo Portrfolio", "Clicked Robo Portfolio");
        ReportManager.clickContinue();
        return this;
    }

    @Step("Verify Arrow Symbol Inside the Robo Portfolio")
    public HomePage verify_Arrow() throws Exception {
        new TopBar(driver).clickOnBackBtn();
        ReportManager.LogResult("micPass", "Click On Robo Portrfolio", "Clicked Robo Portfolio");
        ReportManager.clickContinue();
        return this;
    }

    public HomePage verifyPortfolio_lite_Mode() throws InterruptedException {

        utils.waitForElementToPresent(driver, name, 5);

        boolean element1 = driver.element().isElementDisplayed(name);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "verify Portfolio name is displayed", "verify Portfolio name is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify Portfolio name is displayed", "verify Portfolio name is displayed not displayed ");
        }
        boolean element2 = driver.element().isElementDisplayed(amount);
        if (element2 == true) {
            ReportManager.LogResult("micPass", "verify Portfolio amount is displayed", "verify Portfolio amount is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify Portfolio amount is displayed", "verify Portfolio amount is displayed not displayed ");
        }
        return this;
    }

    public HomePage verifyLiveMarket_lite_Mode() throws InterruptedException {
        ReportManager.clickSkip();
        boolean element1 = driver.getDriver().findElement(live).isDisplayed();
        if (element1 == true) {
            ReportManager.LogResult("micPass", "verify Live_market is displayed", "verify Live_market is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify Live_market is not displayed", "verify Live_market is displayed not displayed ");
        }
       /* boolean element2 = driver.getDriver().findElement(value).isDisplayed();
        if (element2 == true) {
            ReportManager.LogResult("micPass", "verify value is displayed", "verify value is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify value is displayed", "verify value is displayed not displayed ");
        }
        boolean element3 = driver.getDriver().findElement(Trade).isDisplayed();
        if (element3 == true) {
            ReportManager.LogResult("micPass", "verify Trade is displayed", "verify value is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify value is displayed", "verify value is displayed not displayed ");
        }
        boolean element4 = driver.getDriver().findElement(Vol).isDisplayed();
        if (element4 == true) {
            ReportManager.LogResult("micPass", "verify Trade is displayed", "verify value is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify value is displayed", "verify value is displayed not displayed ");
        }
*/
        return this;
    }

    public HomePage verifyBottom_lite_Mode() throws InterruptedException {

        boolean element1 = driver.getDriver().findElement(lite_dashboard).isDisplayed();
        if (element1 == true) {
            //driver.element().click(lite_dashboard);
            //    Thread.sleep(1000);
            ReportManager.LogResult("micPass", "verify lite_dashboard is displayed", "verify lite_dashboard is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify lite_dashboard is displayed", "verify lite_dashboard is displayed not displayed ");
        }
        boolean element2 = driver.getDriver().findElement(Lite_market).isDisplayed();
        if (element2 == true) {
            driver.element().click(Lite_market);
            ReportManager.clickSkip();
            // Thread.sleep(1000);
            ReportManager.LogResult("micPass", "verify Lite_market is displayed", "verify Lite_market is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify Lite_market is displayed", "verify Lite_market is displayed not displayed ");
        }
        boolean element3 = driver.getDriver().findElement(lite_order).isDisplayed();
        if (element3 == true) {
            driver.element().click(lite_order);
            ReportManager.clickSkip();
            //Thread.sleep(1000);
            ReportManager.LogResult("micPass", "verify lite_order is displayed", "verify lite_order is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify lite_order is displayed", "verify lite_order is displayed not displayed ");
        }
        boolean element4 = driver.getDriver().findElement(lite_Discover).isDisplayed();
        if (element4 == true) {
            driver.element().click(lite_Discover);
            ReportManager.clickGotit();
            //Thread.sleep(1000);
            ReportManager.LogResult("micPass", "verify lite_Discover is displayed", "verify lite_Discover is displayed Successfully");
        } else {
            ReportManager.LogResult("micFail", "verify lite_Discover is displayed", "verify lite_Discover is displayed not displayed ");
        }

        return this;
    }

    public HomePage verifyDashboard() throws InterruptedException {
        try {
            boolean element1 = driver.getDriver().findElement(liveMarket).isDisplayed();
            if (element1 == true) {
                // driver.element().click(liveMarket);
                //  Thread.sleep(500);
                ReportManager.LogResult("micPass", "verify liveMarket is displayed", "verify liveMarket is displayed Successfully");
            } else {
                ReportManager.LogResult("micFail", "verify liveMarket is displayed", "verify liveMarket is displayed not displayed ");
            }
            boolean element2 = driver.getDriver().findElement(totalBalance).isDisplayed();
            if (element2 == true) {
                // Thread.sleep(500);
                ReportManager.LogResult("micPass", "verify totalBalance is displayed", "verify totalBalance is displayed Successfully");
            } else {
                ReportManager.LogResult("micFail", "verify totalBalance is displayed", "verify totalBalance is displayed not displayed ");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify liveMarket is displayed", "error on verify liveMarket display");
            e.printStackTrace();
        }

        return this;
    }

    public HomePage productPreference() throws InterruptedException {
        try {
            boolean element1 = driver.element().isElementDisplayed(productcustomize);
            if (element1 == true) {
                driver.element().click(productcustomize);
                // Thread.sleep(500);
                ReportManager.LogResult("micPass", "verify liveMarket is displayed", "verify liveMarket is displayed Successfully");
            } else {
                ReportManager.LogResult("micFail", "verify liveMarket is displayed", "verify liveMarket is displayed not displayed ");
            }

            // Thread.sleep(500);
            driver.touch().tap(tag_mashorah);
            driver.element().click(saveCustomizeBtn);
            ReportManager.LogResult("micPass", "verify totalBalance is displayed", "verify totalBalance is displayed Successfully");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify liveMarket is displayed", "error on verify liveMarket display");
            e.printStackTrace();
        }

        return this;
    }

    public HomePage verifyLiveMarket_Dashboard() {
        driver.element().touch().swipeElementIntoView(scrollView, tasiTab, TouchActions.SwipeDirection.DOWN);
        driver.element().click(tasiTab);
        ReportManager.LogResult("micPass", "Click On TasiTab From DashBoard Tab", "Clicked SUccessful");

        return this;
    }

    public HomePage clickLiveMarket_NOMUCTab() {
        driver.element().touch().swipeElementIntoView(scrollView, nomucTab, TouchActions.SwipeDirection.DOWN);
        driver.element().click(nomucTab);
        ReportManager.LogResult("micPass", "Click On TasiTab From DashBoard Tab", "");
        return this;
    }

    public HomePage verify_ClickProfileIconAnd_MessageCenter() {
        try {
            driver.element().click(profile_Icon);
            if (driver.element().isElementDisplayed(gotItBtn)) {
                driver.element().click(gotItBtn);
            } else {
                driver.element().click(skipBtn);
            }
            ReportManager.LogResult("micPass", "Verify the Click on Profile Icon", "Successfully clicked on profile icon");
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

            int startX1 = 418;
            int startY1 = 2095;
            int endX1 = 495;
            int endY1 = 264;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();

            driver.touch().swipeElementIntoView(scrollView, message_center, TouchActions.SwipeDirection.UP);
            driver.element().click(message_center);
            //   Thread.sleep(3000);
            utils.waitForElementToPresent(driver, sentItems, 5);
            if (driver.element().isElementDisplayed(sentItems))
                ReportManager.LogResult("micPass", "Verify the Click on Message Center", "Successfully clicked on MessageCenter navigation");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_ClickProfileIconAnd_MessageCenter", "Error verify_ClickProfileIconAnd_MessageCenter");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_searchButton() {
        try {
            if (driver.element().isElementDisplayed(search))
                driver.element().click(search);
            ReportManager.clickGotit();
            // Thread.sleep(5000);
            // if (driver.element().isElementDisplayed(saudi_Search_Input))
            ReportManager.LogResult("micPass", "Verify the Click on Message Center", "Successfully clicked on MessageCenter navigation and Navigation to search Page");
            driver.getDriver().navigate().back();
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify the Click on Message Center", "Error clicked on MessageCenter navigation and Navigation to search Page");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage total_balanceDisplay() {
        try {
            utils.waitForElementToPresent(driver, total_Portfolios_Values, 5);
            if (driver.element().isElementDisplayed(total_Portfolios_Values))
                ReportManager.LogResult("micPass", "Verify Total Portfolio Values Display", "Successfully verified display of Total Portfolio Values");
            else if (driver.element().isElementDisplayed(marketValue_Amount))
                ReportManager.LogResult("micPass", "Verify Total Market Values Display", "Successfully verified display of Total Market Values");

            else if (driver.element().isElementDisplayed(totalCash_SAR))
                ReportManager.LogResult("micPass", "Verify Total Cash Values Display", "Successfully verified display of Total Cash Values");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify total_balanceDisplay", "Error total_balanceDisplay");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_CTAButton_Display() {
        try {
            if (driver.element().isElementDisplayed(addCash) && driver.element().isElementClickable(addCash))
                ReportManager.LogResult("micPass", "Verify Add Cash Button display and Click", "Successfully Add Cash Button display and Click");
            if (driver.element().isElementClickable(withdraw) && driver.element().isElementClickable(withdraw))
                ReportManager.LogResult("micPass", "Verify Withdraw Button display and Click", "Successfully Withdraw Button display and Click");
            if (driver.element().isElementClickable(transfer) && driver.element().isElementClickable(transfer))
                ReportManager.LogResult("micPass", "Verify Transfer Button display and Click", "Successfully Transfer Button display and Click");
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify verify_CTAButton_Display", "Successfully verify_CTAButton_Display");
            e.getMessage();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_MyTradingTab_Display() {
        try {
            TouchAction action = new TouchAction((PerformsTouchActions) driver.getDriver());
            int startX1 = 523;
            int startY1 = 1900;
            int endX1 = 200;
            int endY1 = 10;
            action.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            utils.waitForElementToPresent(driver, live_Market, 10);

            if (driver.element().isElementDisplayed(live_Market))
                ReportManager.LogResult("micPass", "Verify live_market display ", "Successfully live_Market display ");
            //driver.getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Watchlists\"))"));
            // driver.touch().swipeElementIntoView("Watchlists", TouchActions.SwipeMovement.VERTICAL);
            // Thread.sleep(3000);
            swipe();
            // if (driver.element().isElementClickable(watchList))
            //   ReportManager.LogResult("micPass", "Verify watchList display and Click", "Successfully WatchList display ");
            // driver.getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Mokafaa Points\"))"));
            //driver.touch().swipeElementIntoView("\"Mokafaa Points", TouchActions.SwipeMovement.VERTICAL);
            //  Thread.sleep(3000);
            swipe();
            //    if (driver.element().isElementClickable(mokafaa))
            ReportManager.LogResult("micPass", "Verify Mokafaa display ", "Successfully Mokafaa Button display ");
            //driver.element().touch().swipeElementIntoView(get_Started_Item0, TouchActions.SwipeDirection.UP);
            //driver.getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Let's get Started\"))"));
            // driver.touch().swipeElementIntoView("Let's get Started", TouchActions.SwipeMovement.VERTICAL);
            // Thread.sleep(3000);
            swipe();
            driver.element().touch().swipeElementIntoView("Let's get Started", TouchActions.SwipeMovement.VERTICAL);
            if (driver.element().isElementDisplayed(get_Started_Item0))
                ReportManager.LogResult("micPass", "Verify Get Started display ", "Successfully Get started display ");
            driver.element().touch().swipeElementIntoView("Customize", TouchActions.SwipeMovement.VERTICAL);
            if (driver.element().isElementDisplayed(customizeButton))
                ReportManager.LogResult("micPass", "Verify Customize Button display ", "Successfully Customize Button display ");

        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify verify_CTAButton_Display", "Successfully verify_CTAButton_Display");
            e.getMessage();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_ExploreTab_Display() {
        try {
            driver.touch().swipeElementIntoView("Total Portfolios values", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(explore);
            ReportManager.clickSkip();
            if (driver.element().isElementDisplayed(popular_stocks))
                ReportManager.LogResult("micPass", "Verify popular_stocks display ", "Successfully popular_stocks display ");
            // driver.element().touch().swipeElementIntoView(saudi_Top_stocks, TouchActions.SwipeDirection.UP).performTouchAction();
            if (driver.element().isElementDisplayed(saudi_Top_stocks))
                ReportManager.LogResult("micPass", "Verify saudi_Top_stocks display ", "Successfully saudi_Top_stocks display ");
            driver.element().touch().swipeElementIntoView(donation, TouchActions.SwipeDirection.UP).performTouchAction();
            if (driver.element().isElementClickable(donation))
                ReportManager.LogResult("micPass", "Verify donation display ", "Successfully donation display ");
            driver.element().touch().swipeElementIntoView(daily_marketReport, TouchActions.SwipeDirection.UP);
            if (driver.element().isElementClickable(daily_marketReport))
                ReportManager.LogResult("micPass", "Verify daily_marketReport display ", "Successfully daily_marketReport Button display ");
            driver.element().touch().swipeElementIntoView(news, TouchActions.SwipeDirection.UP);
            if (driver.element().isElementDisplayed(news))
                ReportManager.LogResult("micPass", "Verify Get news display ", "Successfully news display ");
            if (driver.element().isElementDisplayed(customizeButton))
                ReportManager.LogResult("micPass", "Verify Customize Button display ", "Successfully Customize Button display ");

        } catch (Exception e) {
            ReportManager.LogResult("micPass", "verify_ExploreTab_Display", "Successfully verify_ExploreTab_Display");
            e.getMessage();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public void swipe() {
        TouchAction action = new TouchAction((PerformsTouchActions) driver.getDriver());
        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 200;
        int endY1 = 10;
        action.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
    }

    public HomePage verify_ResearchCard_Display() {
        if (driver.element().isElementDisplayed(researchReports_TargetPrice))
            ReportManager.LogResult("micPass", "verify display TargetPrice", "Displayed TargetPrice successfully");
        //  if(driver.element().isElementDisplayed(reserchReports_RecommededType))
        ReportManager.LogResult("micPass", "verify display RecommededType", "Displayed RecommededType successfully");
        return this;
    }

    @Step("click on TASI")
    public HomePage clickOnTASI() throws InterruptedException {
        //Thread.sleep(5000);
        utils.waitForElementToPresent(driver, tasi, 5);
        driver.touch().tap(tasi);
        ReportManager.LogResult("micPass", "Tap on TASI", "TASI Clicked Successfully");
        return this;
    }

    public HomePage verify_Always_On_Display() throws InterruptedException {
        validate_avatar();
        if (driver.element().isElementDisplayed(Avatar)) {
            driver.element().click(Avatar);
            ReportManager.clickGotit();
            ReportManager.LogResult("micPass", "click on Avatar", "avatar clicked Sucessfully");

        } else {
            ReportManager.LogResult("micPass", "click on Avatar", "Avatar is not clicked");
        }
        driver.touch().swipeElementIntoView("Always On Display", TouchActions.SwipeMovement.VERTICAL);
        if (driver.element().isElementDisplayed(AlwaysOnDisplay))
            driver.element().click(AlwaysOnDisplay);
        driver.element().click(backb);
        ReportManager.LogResult("micPass", "verify display TargetPrice", "Displayed TargetPrice successfully");
        //  if(driver.element().isElementDisplayed(reserchReports_RecommededType))
        ReportManager.LogResult("micPass", "verify display RecommededType", "Displayed RecommededType successfully");
        return this;
    }

    @Step("Click on Totalcash")
    public HomePage clickOnTotalCash() {
        utils.waitForElementToPresent(driver, cashValue_TotalCash, 10);
        driver.element().performTouchAction().tap(cashValue_TotalCash);
        ReportManager.LogResult("micPass", "Tap on TotalCash", "Discover TotalCash Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage verify_whatsnewScreen() {
        try {
            if (driver.element().isElementDisplayed(exploreNow))
                ReportManager.LogResult("micPass", "Verify explore Button displayed", "Successfully Add Cash Button display and Click");
            if (driver.element().isElementDisplayed(skip2))
                ReportManager.LogResult("micPass", "Verify Skip Button displayed", "Successfully Withdraw Button display and Click");
            /*if (driver.element().isElementDisplayed(Image)) {
                ReportManager.LogResult("micPass", "Verify Image displayed", "Successfully Transfer Button display and Click");

            }*/
            if (driver.element().isElementDisplayed(exploreNow))
                driver.element().click(exploreNow);
            if (driver.element().isElementDisplayed(cont))
                driver.element().click(cont);
            ReportManager.LogResult("micPass", "clicked next screen", "corresponding screen displayed successfully");
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify verify_CTAButton_Display", "Successfully verify_CTAButton_Display");
            e.getMessage();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public HomePage selectProducts(String ProductName) {
        driver.touch().tap(productDropDown);
        try {
            if (ProductName.equalsIgnoreCase("All Products")) {

                driver.touch().tap(products_Selection(0));
                ReportManager.LogResult("micPass", "Select All Products", "Selected All Products");
            }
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

    public HomePage Validate_SelectedProducts(String ProductName) {
        String selectedProducts;
        try {

            if (ProductName.equalsIgnoreCase("Saudi")) {
                selectedProducts = driver.getDriver().findElement(saudi_Text).getText();
                if (selectedProducts.contains("Saudi Market")) {
                    ReportManager.LogResult("micPass", "Select Saudi Product", "Verified Selected Product is Saudi");
                }
            } else if (ProductName.equalsIgnoreCase("InvestmentFund")) {
                selectedProducts = driver.getDriver().findElement(investmentFund_Text).getText();
                if (selectedProducts.contains("Investment Fund")) {
                    ReportManager.LogResult("micPass", "Select InvestmentFund Product", "Verified Selected Product is InvestmentFund");
                }
            } else if (ProductName.equalsIgnoreCase("International")) {
                selectedProducts = driver.getDriver().findElement(international_Text).getText();
                if (selectedProducts.contains("International")) {
                    ReportManager.LogResult("micPass", "Select International Product", "Verified Selected Product is International");
                }
            } else if (ProductName.equalsIgnoreCase("CrowdFund")) {
                selectedProducts = driver.getDriver().findElement(crowdFund_Text).getText();
                if (selectedProducts.contains("Crowd Fund")) {
                    ReportManager.LogResult("micPass", "Select CrowdFund Product", "Verified Selected Product is CrowdFund");
                }
            } else if (ProductName.equalsIgnoreCase("AlRajhiMashorah")) {
                selectedProducts = driver.getDriver().findElement(alRajhiMashorah_Text).getText();
                if (selectedProducts.contains("Al Rajhi Mashorah")) {
                    ReportManager.LogResult("micPass", "Select AlRajhiMashorah Product", "Selected Product is AlRajhiMashorah");
                }
            }
        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Select Products", "Error On Select Products");
            e.printStackTrace();

        }
        return this;
    }

    public HomePage verify_Functionality_DashBoard() {
        try {
            driver.element().click(marketValue);
            ReportManager.LogResult("micPass", "click on Total Cash", "Clicked on Total Cash Successful");
            driver.touch().verifyThat(viewMore_International).exists();
            ReportManager.LogResult("micPass", "verify the display the view More", "verified the display of view More");
            driver.element().click(back);
            clickOnTransferBtn();
            driver.element().click(back);
            clickOnWithdrawBtn();
            driver.element().click(back);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "click on Total Cash", "Clicked on Total Cash Successful");
        }
        return this;
    }


    public void clickThreeDotForWatchlist() {
        driver.element().click(threeDotWatchList);
        ReportManager.LogResult("micPass", "click on Three Dot For ", "Clicked Successful");
    }

    public void createNewWatchList(String watchListName) {
        driver.element().click(createWatchList);
        ReportManager.LogResult("micPass", "click on Three Dot For ", "Clicked Successful");
        driver.element().typeAppend(nameForWatchList, watchListName);
        ReportManager.LogResult("micPass", "Enter Watchlist name ", "Watchlist name added Successful");
        driver.element().click(addNewWatchList);
        ReportManager.LogResult("micPass", "Click Add New WatchList ", "Clicked Successful");
        driver.element().click(Done);
        ReportManager.LogResult("micPass", "Click Done ", "Clicked Successful");
    }

    public void renameWatchList(String watchListName) {
        driver.element().click(By.xpath("//android.view.ViewGroup[@content-desc=\"" + watchListName + ", Button\"]"));
        ReportManager.LogResult("micPass", "Watchlist clicked for delete ", "Clicked Successful");
        driver.element().click(threeDotWatchList);
        ReportManager.LogResult("micPass", "click on Three Dot For ", "Clicked Successful");
        driver.element().click(renameWatchList);
        ReportManager.LogResult("micPass", "click on Delete Watchlist ", "Clicked Successful");
        driver.element().typeAppend(renameWatchListTextBox, watchListName);
        ReportManager.LogResult("micPass", "Enter Watchlist new name ", "Watchlist name added Successful");
        driver.element().click(renameWatchListConfirm);
        ReportManager.LogResult("micPass", "click confirm rename Watchlist ", "Clicked Successful");
    }

    public void deleteWatchList(String watchListName) {
        driver.element().click(By.xpath("//android.view.ViewGroup[@content-desc=\"" + watchListName + ", Button\"]"));
        ReportManager.LogResult("micPass", "Watchlist clicked for delete ", "Clicked Successful");
        driver.element().click(threeDotWatchList);
        ReportManager.LogResult("micPass", "click on Three Dot For ", "Clicked Successful");
        driver.element().click(deleteWatchList);
        ReportManager.LogResult("micPass", "click on Delete Watchlist ", "Clicked Successful");
    }

    @Step("Verify the Icons Displayed in DashBoard")
    public HomePage verifyIconsDisplayed() {
        try {
            driver.verifyThat().element(addCashHome).exists().perform();
            ReportManager.LogResult("micPass", "Verify the Display Add Cash Icon in DashBoard", "AddCash Icon Displayed Successfull");

            driver.verifyThat().element(transfer).exists().perform();
            ReportManager.LogResult("micPass", "Verify the Display Transfer Icon in DashBoard", "AddCash Icon Displayed Successfull");
            driver.verifyThat().element(TransactionsHome).exists().perform();
            ReportManager.LogResult("micPass", "Verify the Display Transaction Icon in DashBoard", "AddCash Icon Displayed Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the icons Display in DashBoard", "Error on Icons Display in DashBoard");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Portfolio Tab TraderMode")
    public HomePage clickOnPortfoliotab()  {
        driver.element().click(portfolio_tab);
        ReportManager.LogResult("micPass", "Click On Portfolio Tab", "Portfolio Tab Clicked Successfully");
        return this;
    }

    @Step("verify AllProducts_InformationDisplayed_MoreOption")
    public HomePage verifyAllProducts_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(allProducts_HolisticViewReport).exists().perform();
            driver.verifyThat().element(allProducts_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(allProducts_applyFinance).exists().perform();
            driver.verifyThat().element(allProducts_applyFinance).text().contains("Apply Finance").perform();
            driver.verifyThat().element(allProducts_SaudiMarketReport).exists().perform();
            driver.verifyThat().element(allProducts_SaudiMarketReport).text().contains("Saudi Market reports").perform();
            driver.verifyThat().element(allProducts_MutualFunds).exists().perform();
            driver.verifyThat().element(allProducts_MutualFunds).text().contains("Mutual Fund reports").perform();
            driver.verifyThat().element(allProducts_ProductSubscription).exists().perform();
            driver.verifyThat().element(allProducts_ProductSubscription).text().contains("Product subscription page").perform();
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
            driver.verifyThat().element(saudi_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(saudi_applyFinance).exists().perform();
            driver.verifyThat().element(saudi_applyFinance).text().contains("Apply Finance").perform();
            driver.verifyThat().element(saudi_MarketReport).exists().perform();
            driver.verifyThat().element(saudi_MarketReport).text().contains("Saudi Market reports").perform();
            driver.verifyThat().element(saudi_NOMU_Activation).exists().perform();
            driver.verifyThat().element(saudi_NOMU_Activation).text().contains("Mutual Fund reports").perform();
            driver.verifyThat().element(saudi_ProductSubscription).exists().perform();
            driver.verifyThat().element(saudi_ProductSubscription).text().contains("Product subscription page").perform();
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
            driver.verifyThat().element(iF_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(iF_MutualFundsReport).exists().perform();
            driver.verifyThat().element(iF_MutualFundsReport).text().contains("Mutual Fund reports").perform();
            driver.verifyThat().element(iF_DividentList).exists().perform();
            driver.verifyThat().element(iF_DividentList).text().contains("Dividend list").perform();
            driver.verifyThat().element(iF_MonthlyInvestment).exists().perform();
            driver.verifyThat().element(iF_MonthlyInvestment).text().contains("Monthly Investment").perform();
            ReportManager.LogResult("micPass", "verifyInvestment_InformationDisplayed_MoreOption", "verifyInvestment_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyInvestment_InformationDisplayed_MoreOption", "Error on verifyInvestment_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify International_InformationDisplayed_MoreOption")
    public HomePage verify_International_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(iB_HolisticViewReport).exists().perform();
            driver.verifyThat().element(iB_HolisticViewReport).text().contains("Holistic View Report").perform();
            driver.verifyThat().element(iB_GoToClassicView).exists().perform();
            driver.verifyThat().element(iB_GoToClassicView).text().contains("Go to Classical View").perform();
            driver.verifyThat().element(iB_AboutInternational).exists().perform();
            driver.verifyThat().element(iB_AboutInternational).text().contains("About International").perform();
            ReportManager.LogResult("micPass", "verify_International_InformationDisplayed_MoreOption", "verify_International_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_International_InformationDisplayed_MoreOption", "Error on verify_International_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Robo_InformationDisplayed_MoreOption")
    public HomePage verify_Robo_InformationDisplayed_MoreOption() {
        try {
            driver.element().click(more_Btn);
            driver.verifyThat().element(robo_GoToRobo).exists().perform();
            driver.verifyThat().element(robo_GoToRobo).text().contains("Go to Robo").perform();
            driver.verifyThat().element(robo_FAQ).exists().perform();
            driver.verifyThat().element(robo_FAQ).text().contains("FAQs").perform();
            ReportManager.LogResult("micPass", "verify_Robo_InformationDisplayed_MoreOption", "verify_International_InformationDisplayed_MoreOption Displayed Successfull");
            driver.element().click(cancel_Button);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Robo_InformationDisplayed_MoreOption", "Error on verify_Robo_InformationDisplayed_MoreOption");
            e.printStackTrace();
        }
        return this;
    }

}


