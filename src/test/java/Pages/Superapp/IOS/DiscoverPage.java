package Pages.Superapp.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import com.shaft.gui.element.internal.Actions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DiscoverPage extends BaseTest {

    Report.ReportManager ReportManager;
    private final SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public DiscoverPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///

    // saudi market //
    private final By saudiMarketTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_2");
    private final By myPortfoliosSaudi = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_my_portfolios");
    private final By exploreStocksSaudi = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_explore_market");
    private final By stockAlert = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_stocks_alerts");
    private final By reporting = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_portfolio_reporting_text");
    private final By tradableRights = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_tradable_rights");
    private final By holdingsTransfer = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_holdings_transfer");
    private final By portfoliosPreferences = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolios_preferences");
    private final By ipoServices = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_ipo_services");
    private final By ipoServices0 = AppiumBy.accessibilityId("com.alrajhicapital:id/ipo_service_0");
    private final By ipoCompany = AppiumBy.accessibilityId("com.alrajhicapital:id/ipo_company_pressable_item_3");
    private final By ipoSource = AppiumBy.accessibilityId("Select source");
    private final By ipoARB = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_0");
    private final By ipoARBacc = AppiumBy.accessibilityId("com.alrajhicapital:id/selected_arb_acc_0");
    private final By ipoTarget = AppiumBy.accessibilityId("Select target portfolio");
    private final By ipoTargetARB = AppiumBy.accessibilityId("com.alrajhicapital:id/selected_arb_acc_0");
    private final By ipobox1 = AppiumBy.accessibilityId("com.alrajhicapital:id/ipo_accept_company_check_box");
    private final By ipobox2 = AppiumBy.accessibilityId("com.alrajhicapital:id/ipo_accept_terms_check_box");
    private final By ipobox3 = AppiumBy.accessibilityId("com.alrajhicapital:id/ipo_accept_responsibility_check_box");
    private final By iponext = AppiumBy.accessibilityId("com.alrajhicapital:id/next_button");
    private final By ipocorfirm = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
    private final By powerOfAttorney = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_po_a_request");
    private final By researchReports = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_research_reports");
    private final By nomucActivation = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_nomuc_subscription");
    private final By viewMore_SM_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_view_more_text");
    private final By zakathCalculator = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/popular_zakat_calculator_text\"])[2]");
    private final By selectPortZakath = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolio_dropdown_dropdown");
    private final By selectPortradiobtn= AppiumBy.accessibilityId("com.alrajhicapital:id/radio_button");
    private final By selectPortbutton = AppiumBy.accessibilityId("com.alrajhicapital:id/select");
    private final By zakathamount = AppiumBy.accessibilityId("Cash amount");
    private final By gregorein = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\" and @label=\"Gregorian\"]");
    private final By zakathdate = AppiumBy.accessibilityId("com.alrajhicapital:id/zakat_gregorian_date_dropdown");
    private final By zakathdatesave = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    private final By zakathconfirm = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By zakathcontinue = AppiumBy.accessibilityId("com.alrajhicapital:id/continue");
    private final By zakathsuccess = AppiumBy.accessibilityId("com.alrajhicapital:id/zakat_success_show_details");
    private final By zakathdownload = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By zakathdownloadPDF = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By zakathdownloadExcel = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_1");
    private final By tatolzakathamount = AppiumBy.xpath("//XCUIElementTypeStaticText[@name='com.alrajhicapital:id/text_press' and @label='Total Zakat amount']");
    private final By zakathcash = AppiumBy.xpath("//XCUIElementTypeStaticText[@name='com.alrajhicapital:id/text_press' and @label='Zakat amount for cash']");
    private final By zakathshare = AppiumBy.xpath("//XCUIElementTypeStaticText[@name='com.alrajhicapital:id/text_press' and @label='Zakat amount on shares']");
    private final By zakathperiod = AppiumBy.xpath("//XCUIElementTypeStaticText[@name='com.alrajhicapital:id/text_press' and @label='Zakat calculation period']");
    private final By zakathshowdetails = AppiumBy.xpath("//XCUIElementTypeStaticText[@name='com.alrajhicapital:id/text_press' and @label='Show details']");
    private final By zakathEnteredcash = AppiumBy.xpath("//XCUIElementTypeStaticText[@name='com.alrajhicapital:id/text_press' and @label='Entered Cash']");
    private final By dependentNames = AppiumBy.accessibilityId("Dependent names");
    private final By manageDependentBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/manage_dependents_button");
    private final By fetchDependentBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/update_dependents_button");
    private final By shareNumber = AppiumBy.accessibilityId("com.alrajhicapital:id/number_of_shares_input_0");
    // Crowd Fund //
    private final By crowdFundTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_5");
    private final By myPortfolioCrowd = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_my_portfolio");
    private final By exploreFundsCrowd = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_explore_funds");
    // investment funds //
    private final By investmentFundTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_5");
    private final By myPortfoliosInvestFund = AppiumBy.accessibilityId("com.alrajhicapital:id/if_my_portfolios");
    private final By exploreFunds = AppiumBy.accessibilityId("com.alrajhicapital:id/if_explore_funds");
    private final By autoSubscription = AppiumBy.accessibilityId("com.alrajhicapital:id/if_auto_subscription");
    private final By dividendList = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/popular_dividend_list\"])[2]");
    private final By reportingInvest = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_reporting");
    private final By holdingsTransfer_switch = AppiumBy.accessibilityId("com.alrajhicapital:id/if_holdings_transfer");
    private final By smartInvestBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_smart_investment");
    private final By mySuitabilityBtn = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/popular_my_suitability\"])[1]");
    private final By cancelPortfolios = AppiumBy.accessibilityId("com.alrajhicapital:id/if_cancel_portfolios");
    private final By smart_continue = AppiumBy.accessibilityId("com.alrajhicapital:id/if_continue_smart_investment");
    private final By growth = AppiumBy.accessibilityId("Growth");
    private final By growthAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/if_investment_plan_screen_amount_input");
    private final By Proceed = AppiumBy.accessibilityId("com.alrajhicapital:id/proceed");
    private final By performanceForcast = AppiumBy.accessibilityId("Performance Forecast");
    private final By cashFund = AppiumBy.accessibilityId("Cash Markets Fund");
    private final By investFund = AppiumBy.accessibilityId("Investment Fund");
    private final By suskukFund = AppiumBy.accessibilityId("Sukuk Fund");
    private final By sharesFund = AppiumBy.accessibilityId("Shares Fund");
    private final By viewMore_if_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_view_more");


    // mashorah //
    private final By alRajhiMashoraTab = AppiumBy.accessibilityId("com.alrajhicapital:id/discover_pill_arm");
    private final By goToMashoura = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/go_to_mashorah\"])[2]");
    private final By faqs = AppiumBy.accessibilityId("com.alrajhicapital:id/rm_faqs");
    // international //
    private final By internationalTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_4");
    private final By myPortfoliosInt = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_my_portfolios_international_brokerage");
    private final By exploreStocksIB = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_explore_stocks");
    private final By cashTransferBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_cash_transfer");

    private final By redirectToClassic = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_redirect_to_classical_platform");
    private final By aboutOurBrok = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_about_our_brokerage_international_brokerage");
    // local financing //
    private final By lBFTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_3");
    private final By applyLocalBrokerageFinancing = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_apply");
    private final By trackMyApplication = AppiumBy.accessibilityId("com.alrajhicapital:id/lbf_track_my_application");
    private final By MySuitabilityLMS = AppiumBy.accessibilityId("com.alrajhicapital:id/lbf_my_suitability");
    // extras //
    private final By familyMembers = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_family_members_extras");
    private final By extrasTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_7");
    private final By holisticView = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_historical_view_report_text");
    private final By purification = AppiumBy.accessibilityId("com.alrajhicapital:id/e_purification");
    private final By customerCare = AppiumBy.accessibilityId("com.alrajhicapital:id/e_customer_care");
    private final By aboutUs = AppiumBy.accessibilityId("com.alrajhicapital:id/e_about_us");
    private final By shariahList = AppiumBy.accessibilityId("com.alrajhicapital:id/e_shariah_list");
    private final By inviteFriends = AppiumBy.accessibilityId("com.alrajhicapital:id/e_invite_friends");
    private final By donationsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_donations_extras");
    private final By viewMore_extras_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/e_view_more");
    private final By AvgCostCalcu = AppiumBy.accessibilityId("com.alrajhicapital:id/e_avg_cost_calculator");
    private final By Quantity = By.xpath("(//XCUIElementTypeOther[@name='input_item'])[1]");
    private final By BuyPrice = By.xpath("(//XCUIElementTypeOther[@name='input_item'])[2]");
    private final By done_btn = AppiumBy.accessibilityId("Horizontal scroll bar, 1 page");
    private final By SelectOption=By.xpath("(//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item'])[14]/XCUIElementTypeOther[2]");
    private final By Addportfolio= By.xpath("//XCUIElementTypeStaticText[@name='com.alrajhicapital:id/text_press' and @label='Add Holdings from Portfolio']");
    private final By Selectportfolio=By.xpath("(//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item'])[13]/XCUIElementTypeOther[2]");
    private final By Portfolio=AppiumBy.accessibilityId("com.alrajhicapital:id/portfolios_sheet_item_0");
    private final By Select=AppiumBy.accessibilityId("com.alrajhicapital:id/select");
    private final By SelectStock=By.xpath("(//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item'])[18]/XCUIElementTypeOther[2]");
    private final By ARAMCO=By.xpath("(//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item'])[24]");
    private final By confirmBtn=AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By SaveBtn=AppiumBy.accessibilityId("com.alrajhicapital:id/save");
    private final By CalculatorBtn=AppiumBy.accessibilityId("com.alrajhicapital:id/calculate");
    // general //
    private final By gotItBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
    private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By scrollView = AppiumBy.className("android.widget.ScrollView");
    // Settings //
    private final By settingsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/discover_pill_s");

    // popular//
    private final By mutualFund = AppiumBy.accessibilityId("com.alrajhicapital:id/investmentFunds");
    private final By alertBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_Alerts");
    public final static By availableCash = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press' and @text='Available Cash']");
    public final static By scroller = By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[47]/android.widget.ScrollView");
    public final static By aboutBrokTitle = AppiumBy.xpath("//*[@label=\"About International Brokerage\"]");
    private final By gift_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_gift");
    private final By sm_div_list = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_dividend_list_text");
    private final By sm_div_search = AppiumBy.accessibilityId("com.alrajhicapital:id/s");
    private final By Investment_Calculator = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_investment_calculator");
    private final By Additive_amount = By.xpath("(//XCUIElementTypeOther[@name='input_item'])[3]");
    private final By Returns = By.xpath("(//XCUIElementTypeOther[@name='input_item'])[5]");
    private final By Duration = By.xpath("(//XCUIElementTypeOther[@name='input_item'])[6]");
    private final By downloadsheet = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By piechart = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By backbar = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");

    /// Actions ///
    @Step("verify on saudi features")
    public DiscoverPage verifyOnSaudiTab() throws InterruptedException {
        clickOnSaudiMarketTab();
        clickOnSMViewMore();
        driver.element().verifyThat(myPortfoliosSaudi).exists().perform();
        driver.element().verifyThat(exploreStocksSaudi).exists().perform();
        driver.element().verifyThat(stockAlert).exists().perform();
        driver.element().verifyThat(reporting).exists().perform();
        driver.element().verifyThat(tradableRights).exists().perform();
        driver.element().verifyThat(holdingsTransfer).exists().perform();
        driver.element().verifyThat(portfoliosPreferences).exists().perform();
        driver.element().verifyThat(ipoServices).exists().perform();
        driver.element().verifyThat(powerOfAttorney).exists().perform();
        driver.element().verifyThat(researchReports).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on saudi features", "verified Successfully");

        return this;
    }

    @Step("verify on Zakath Calculation")
    public DiscoverPage clickOnZakatCalculation() throws InterruptedException {
        clickOnSaudiMarketTab();
        clickOnSMViewMore();
        driver.element().verifyThat(myPortfoliosSaudi).exists().perform();
        Report.ReportManager.LogResult("micPass", "Click on Zakath Calculation", "Zakath Calculation clicked Successfully");
        return this;
    }


    @Step("verify on crowd fund features")
    public DiscoverPage verifyOnCrowdTab() {
        clickOnCrowdFundTab();
        driver.element().verifyThat(myPortfolioCrowd).exists().perform();
        driver.element().verifyThat(exploreFundsCrowd).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on crowd fund features", "verified Successfully");

        return this;
    }
    @Step("click on holistic view report")
    public DiscoverPage clickOnHolisticViewReport() {
        driver.element().verifyThat(holisticView).exists().perform();
        driver.element().click(holisticView);
        Report.ReportManager.LogResult("micPass", "click on holistic view report", "clicked Successfully");

        return this;
    }

    @Step("verify on crowd fund features")
    public DiscoverPage verifyOnInvestTab() throws InterruptedException {
        clickOnInvestmentFundTab();
        clickOnInvestViewMore();
        driver.element().verifyThat(myPortfoliosInvestFund).exists().perform();
        driver.element().verifyThat(exploreFunds).exists().perform();
        driver.element().verifyThat(autoSubscription).exists().perform();
        driver.element().verifyThat(dividendList).exists().perform();
        driver.element().verifyThat(reportingInvest).exists().perform();
        driver.element().verifyThat(holdingsTransfer_switch).exists().perform();
        driver.element().verifyThat(smartInvestBtn).exists().perform();
        driver.element().verifyThat(mySuitabilityBtn).exists().perform();
        driver.element().verifyThat(cancelPortfolios).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on invest features", "verified Successfully");

        return this;
    }

    @Step("verify on international features")
    public DiscoverPage verifyOnInternationalTab() {
        driver.element().verifyThat(myPortfoliosInt).exists().perform();
        driver.element().verifyThat(exploreStocksIB).exists().perform();
        driver.element().verifyThat(cashTransferBtn).exists().perform();
        driver.element().verifyThat(redirectToClassic).exists().perform();
        driver.element().verifyThat(aboutOurBrok).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on international features", "verified Successfully");

        return this;
    }

    @Step("verify on LMS features")
    public DiscoverPage verifyOnLmsTab() throws InterruptedException {
        clickOnLocalBrokerageFinanceTab();
        driver.element().verifyThat(applyLocalBrokerageFinancing).exists().perform();
        driver.element().verifyThat(trackMyApplication).exists().perform();
        driver.element().verifyThat(MySuitabilityLMS).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on LMS features", "verified Successfully");

        return this;
    }

    @Step("verify on LMS features")
    public DiscoverPage verifyOnExtrasTab() throws InterruptedException {
        clickOnExtrasTab();
        clickOnExtrasViewMore();
        driver.element().verifyThat(holisticView).exists().perform();
        driver.element().verifyThat(purification).exists().perform();
        driver.element().verifyThat(customerCare).exists().perform();
        driver.element().verifyThat(aboutUs).exists().perform();
        driver.element().verifyThat(shariahList).exists().perform();
        driver.element().verifyThat(inviteFriends).exists().perform();
        driver.element().verifyThat(donationsBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on Extras features", "verified Successfully");

        return this;
    }

    @Step("verify on existing all modules features")
    public DiscoverPage verifyOnAllBtn() {
        // saudi //

        // crowd fund //

        // invest //

        // robo //
        driver.element().verifyThat(goToMashoura).exists().perform();
        driver.element().verifyThat(faqs).exists().perform();
        // international //

        // LMS //

        // extras //

        Report.ReportManager.LogResult("micPass", "verify on existing all modules features", "verified Successfully");
        return this;
    }

    @Step("Click on invite friends")
    public DiscoverPage clickOnInviteFriends() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().performTouchAction().swipeElementIntoView(scrollView, inviteFriends, TouchActions.SwipeDirection.DOWN)
                    .tap(inviteFriends);
        } else {
            driver.touch().tap(inviteFriends);
        }
        Report.ReportManager.LogResult("micPass", "click on invite friends", "invite friends Clicked Successfully");
        return this;
    }

    @Step("Click on view more btn")
    public DiscoverPage clickOnExtrasViewMore() {
        driver.element().verifyThat(viewMore_extras_Btn).exists().perform();
        driver.touch().tap(viewMore_extras_Btn);
        Report.ReportManager.LogResult("micPass", "Click on view more btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on view more btn")
    public DiscoverPage clickOnInvestViewMore() {
        driver.element().verifyThat(viewMore_if_Btn).exists().perform();
        driver.touch().tap(viewMore_if_Btn);
        Report.ReportManager.LogResult("micPass", "Click on view more btn", "Clicked Successfully");
        return this;
    }
    @Step("Click on gift btn")
    public DiscoverPage clickOnGiftBtn() {
        driver.element().verifyThat(gift_btn).exists().perform();
        driver.touch().tap(gift_btn);
        Report.ReportManager.LogResult("micPass", "Click on gift btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on divident List")
    public DiscoverPage clickOndivident() {
        driver.element().verifyThat(sm_div_list).exists().perform();
        driver.touch().tap(sm_div_list);
        Report.ReportManager.LogResult("micPass", "Click on divident list", "Clicked Successfully");
        return this;
    }

    @Step("Click on divident List")
    public DiscoverPage clickOndivi_search() {
        driver.element().verifyThat(sm_div_search).exists().perform();
        //driver.touch().tap(sm_div_list);
        Report.ReportManager.LogResult("micPass", "Click on divident list search", "search existed Successfully");
        return this;
    }

    @Step("Click on auto subscription btn")
    public DiscoverPage clickOnAutoSubscription() {
        driver.element().verifyThat(autoSubscription).exists().perform();
        driver.touch().tap(autoSubscription);
        Report.ReportManager.LogResult("micPass", "Click on auto subscription btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on family members btn")
    public DiscoverPage clickOnFamilyMembers() {
        driver.touch().tap(familyMembers);
        Report.ReportManager.LogResult("micPass", "Click on family members btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on my crowd portfolio")
    public DiscoverPage clickOnMyPortfolioCrowd() {
        driver.touch().tap(myPortfolioCrowd);
        Report.ReportManager.LogResult("micPass", "Click on my crowd portfolio", "button Clicked Successfully");
        return this;
    }

    @Step("Click on Saudi Market Tab")
    public DiscoverPage clickOnSaudiMarketTab() throws InterruptedException {
        utils.waitForElementToPresent(driver,saudiMarketTab,10);
        driver.element().verifyThat(saudiMarketTab).exists().perform();
        utils.tapOnElement(driver,saudiMarketTab,2);
        Report.ReportManager.LogResult("micPass", "Click on Saudi Market Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on Crowd Fund Tab")
    public DiscoverPage clickOnCrowdFundTab() {
        driver.element().verifyThat(crowdFundTab).exists().perform();
        driver.touch().tap(crowdFundTab);
        Report.ReportManager.LogResult("micPass", "Click on Crowd Fund Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on Investment Fund Tab")
    public DiscoverPage clickOnInvestmentFundTab() throws InterruptedException {
        utils.MoveToByCoordinates(driver,376,149,82,149);
        try {
            driver.element().verifyThat(investmentFundTab).exists().perform();
            driver.touch().tap(investmentFundTab);
            Report.ReportManager.LogResult("micPass", "Click on Investment Fund Tab", "Clicked Successfully");
        }
        catch(Exception e){
            utils.MoveToByCoordinates(driver,376,149,82,149);
            driver.element().verifyThat(investmentFundTab).exists().perform();
            driver.touch().tap(investmentFundTab);
        }
        return this;
    }

    @Step("Click on AlRajhi Mashoura Tab")
    public DiscoverPage clickOnAlRajhiMashouraTab() {
        driver.element().verifyThat(alRajhiMashoraTab).exists().perform();
        driver.touch().tap(alRajhiMashoraTab);
        Report.ReportManager.LogResult("micPass", "Click on AlRajhi Mashoura Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on View more in saudi market tab")
    public DiscoverPage clickOnSMViewMore() throws InterruptedException {
        utils.MoveToByCoordinates(driver,381,381,68,375);
       /* driver.element().verifyThat(viewMore_SM_BTN).exists().perform();
        driver.touch().tap(viewMore_SM_BTN);*/
        Report.ReportManager.LogResult("micPass", "Click on View more in saudi market tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on zakathCalculator in saudi market tab")
    public DiscoverPage clickOnZakathCal() {
        driver.element().verifyThat(zakathCalculator).exists().perform();
        driver.touch().tap(zakathCalculator);
        Report.ReportManager.LogResult("micPass", "Click on zakathCalculator in saudi market tab", "zakathCalculator Clicked Successfully");
        return this;
    }

    @Step("Click on zakathCalculator features")
    public DiscoverPage clickOnZakathfeatures(String downloadFormat) throws InterruptedException {
        /*driver.element().verifyThat(selectPortZakath).exists().perform();
        driver.touch().tap(selectPortZakath);*/
        utils.tapByLocation(driver,199,217);
        //need to add radio button portfolio, as of now it is not available
        driver.element().verifyThat(selectPortradiobtn).exists().perform();
        driver.touch().tap(selectPortradiobtn);
        driver.element().verifyThat(selectPortbutton).exists().perform();
        driver.touch().tap(selectPortbutton);
        driver.element().verifyThat(zakathamount).exists().perform();
        driver.element().typeAppend(zakathamount,"10");
        /*utils.tapOnElement(driver,zakathdate,2);
        driver.element().verifyThat(gregorein).exists().perform();
        driver.touch().tap(gregorein);*/
        utils.tapByLocation(driver,315,276);
        utils.tapByLocation(driver,300,554);
        utils.tapOnElement(driver,zakathdate,5);
        driver.element().verifyThat(zakathdate).exists().perform();
        driver.touch().tap(zakathdate);
        driver.element().verifyThat(zakathdatesave).exists().perform();
        driver.touch().tap(zakathdatesave);
        driver.element().verifyThat(zakathcontinue).exists().perform();
        driver.touch().tap(zakathcontinue);
        driver.element().verifyThat(zakathsuccess).exists().perform();
        driver.touch().tap(zakathsuccess);
        driver.element().verifyThat(tatolzakathamount).exists().perform();
        driver.element().verifyThat(zakathcash).exists().perform();
        driver.element().verifyThat(zakathshare).exists().perform();
        driver.element().verifyThat(zakathperiod).exists().perform();
        driver.element().verifyThat(zakathshowdetails).exists().perform();
        driver.touch().tap(zakathsuccess);
        driver.element().verifyThat(zakathEnteredcash).exists().perform();
        driver.element().verifyThat(zakathdownload).exists().perform();
        driver.touch().tap(zakathdownload);
        if(downloadFormat.equalsIgnoreCase("Excel")) {
            driver.element().verifyThat(zakathdownloadExcel).exists().perform();
            driver.touch().tap(zakathdownloadExcel);
        }
        else{
            driver.element().verifyThat(zakathdownloadPDF).exists().perform();
            driver.touch().tap(zakathdownloadPDF);
            }
        Report.ReportManager.LogResult("micPass", "Verify zakathCalculator Features", "zakathCalculator Verified Successfully");
        return this;
    }

    @Step("Click on zakathCalculator features")
    public DiscoverPage zakathcal_withoutcash() throws InterruptedException {
        /*driver.element().verifyThat(selectPortZakath).exists().perform();
        driver.touch().tap(selectPortZakath);*/
        utils.tapByLocation(driver,199,217);
        //need to add radio button portfolio, as of now it is not available
        driver.element().verifyThat(selectPortradiobtn).exists().perform();
        driver.touch().tap(selectPortradiobtn);
        driver.element().verifyThat(selectPortbutton).exists().perform();
        driver.touch().tap(selectPortbutton);
        utils.tapByLocation(driver,300,554);
        utils.tapOnElement(driver,zakathdate,5);
        driver.element().verifyThat(zakathdate).exists().perform();
        driver.touch().tap(zakathdate);
        driver.element().verifyThat(zakathdatesave).exists().perform();
        driver.touch().tap(zakathdatesave);
        driver.element().verifyThat(zakathcontinue).exists().perform();
        driver.touch().tap(zakathcontinue);
        driver.element().verifyThat(zakathsuccess).exists().perform();
        driver.touch().tap(zakathsuccess);
        driver.element().verifyThat(zakathdownload).exists().perform();
        driver.touch().tap(zakathdownload);
        driver.element().verifyThat(zakathdownloadPDF).exists().perform();
        driver.touch().tap(zakathdownloadPDF);
        Report.ReportManager.LogResult("micPass", "Verify zakathCalculator Features", "zakathCalculator Verified Successfully");
        return this;
    }
    @Step("Click on IPO Services")
    public DiscoverPage clickOnIpoServicesBtn() {
        driver.element().verifyThat(ipoServices).exists().perform();
        driver.touch().tap(ipoServices);
        Report.ReportManager.LogResult("micPass", "Click on IPO Services", "Clicked Successfully");
        return this;
    }
    @Step("Click on IPO Company")
    public DiscoverPage clickOnIpocompany() {
        driver.element().verifyThat(ipoServices0).exists().perform();
        driver.touch().tap(ipoServices0);
        driver.element().verifyThat(ipoCompany).exists().perform();
        driver.touch().tap(ipoCompany);
        Report.ReportManager.LogResult("micPass", "Click on IPO Services", "Clicked Successfully");
        return this;
    }

    @Step("Click on IPO Source")
    public DiscoverPage clickOnIpoSource() throws InterruptedException {
        driver.element().verifyThat(ipoSource).exists().perform();
        utils.tapByLocation(driver,ipoSource);
        driver.element().verifyThat(ipoARB).exists().perform();
        driver.touch().tap(ipoARB);
        driver.element().verifyThat(ipoARBacc).exists().perform();
        driver.touch().tap(ipoARBacc);
        Report.ReportManager.LogResult("micPass", "Click on IPO Source", "Clicked Successfully");
        return this;
    }

    @Step("Click on IPO Destination")
    public DiscoverPage clickOnIpoDest() throws InterruptedException {
        driver.element().verifyThat(ipoTarget).exists().perform();
        utils.tapByLocation(driver,ipoTarget);
        driver.element().verifyThat(ipoTargetARB).exists().perform();
        driver.element().click(ipoTargetARB);
        Report.ReportManager.LogResult("micPass", "Click on IPO Source", "Clicked Successfully");
        return this;
    }

    @Step("Click on IPO Destination")
    public DiscoverPage clickOnGoHome() throws InterruptedException {
       utils.tapByLocation(driver,214,803);
        return this;
    }
    @Step("Click on IPO Destination")
    public DiscoverPage clickOnCheckBox() {
        //As of now No xpath and No id so used co ordinates
        driver.element().verifyThat(ipobox1).exists().perform();
        driver.touch().tap(ipobox1);
        driver.touch().tap(ipobox2);
        driver.touch().tap(ipobox3);
        Report.ReportManager.LogResult("micPass", "Click on IPO checkBox", "Clicked Successfully");
        return this;
    }

    @Step("Click on IPO Confirm")
    public DiscoverPage clickOnconfirmIPO() {
        driver.element().verifyThat(iponext).exists().perform();
        driver.touch().tap(iponext);
        driver.element().verifyThat(ipocorfirm).exists().perform();
        driver.touch().tap(ipocorfirm);
        Report.ReportManager.LogResult("micPass", "Click on IPO confirm", "Clicked Successfully");
        return this;
    }

    @Step("Click on International Tab")
    public DiscoverPage clickOnInternationalTab() throws InterruptedException {
        utils.MoveToByCoordinates(driver,376,149,82,149);
        utils.MoveToByCoordinates(driver,376,149,82,149);
        driver.element().verifyThat(internationalTab).exists().perform();
        driver.touch().tap(internationalTab);
        Report.ReportManager.LogResult("micPass", "Click on International Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on Local Brokerage Finance Tab")
    public DiscoverPage clickOnLocalBrokerageFinanceTab() throws InterruptedException {
        try{
            driver.element().verifyThat(lBFTab).exists().perform();
            driver.touch().tap(lBFTab);
        }
        catch (Exception e) {
            utils.MoveToByCoordinates(driver, 376, 149, 82, 149);
            utils.MoveToByCoordinates(driver, 376, 149, 82, 149);
            driver.element().verifyThat(lBFTab).exists().perform();
            driver.touch().tap(lBFTab);
        }
        Report.ReportManager.LogResult("micPass", "Click on Local Brokerage Finance Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on Extras Tab")
    public DiscoverPage clickOnExtrasTab() throws InterruptedException {
        utils.MoveToByCoordinates(driver,364,150,97,150);
        utils.MoveToByCoordinates(driver,349,154,65,150);
        utils.MoveToByCoordinates(driver,364,150,65,149);
        driver.element().verifyThat(extrasTab).exists().perform();
        driver.touch().tap(extrasTab);
        Report.ReportManager.LogResult("micPass", "Click on Extras Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on Settings Tab")
    public DiscoverPage clickOnSettingsTab() {
        driver.element().verifyThat(settingsTab).exists().perform();
        driver.touch().tap(settingsTab);
        Report.ReportManager.LogResult("micPass", "Click on Settings Tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on explore crowd funds")
    public DiscoverPage clickOnExploreFundsCrowd() {
        driver.touch().tap(exploreFundsCrowd);
        Report.ReportManager.LogResult("micPass", "Click on explore crowd funds", "button Clicked Successfully");
        return this;
    }

    @Step("verify on mashoura btns")
    public DiscoverPage verifyOnMashoura() {
        driver.element().verifyThat(goToMashoura).doesNotExist().perform();
        driver.element().verifyThat(faqs).doesNotExist().perform();
        Report.ReportManager.LogResult("micPass", "Click on explore crowd funds", "button Clicked Successfully");
        return this;
    }

    @Step("Click on Shariah List")
    public DiscoverPage clickOnShariahList() {
        driver.touch().tap(shariahList);
        Report.ReportManager.LogResult("micPass", "Click on Shariah List", "button Clicked Successfully");
        return this;
    }

    @Step("Click on dividend List")
    public DiscoverPage clickOnDividendList() {
        driver.touch().tap(dividendList);
        Report.ReportManager.LogResult("micPass", "Click on dividend List", "button Clicked Successfully");
        return this;
    }

    @Step("Click on about brokerage")
    public DiscoverPage clickOnAboutBrokerage() {
        driver.touch().tap(aboutOurBrok);
        Report.ReportManager.LogResult("micPass", "Click on about brokerage", "Clicked Successfully");
        return this;
    }

    @Step("Click on Nomuc activation")
    public DiscoverPage clickOnNomucActivation() {
        driver.touch().tap(nomucActivation);
        Report.ReportManager.LogResult("micPass", "Click on Nomuc activation", "Clicked Successfully");
        return this;
    }

    @Step("Click on Tradable Rights")
    public DiscoverPage clickOnTradableRights() throws InterruptedException {
        driver.touch().tap(tradableRights);
        Report.ReportManager.LogResult("micPass", "click on Tradable Rights  button", "Alert button Clicked Successfully");
        return this;
    }

    @Step("Click on invest reporting")
    public DiscoverPage clickOnInvestReporting() {
        driver.verifyThat().element(reportingInvest).exists();
        driver.touch().tap(reportingInvest);
        Report.ReportManager.LogResult("micPass", "Click on invest reporting", "Clicked Successfully");
        return this;
    }

    @Step("Click on Saudi Reporting")
    public DiscoverPage clickOnSaudiReporting() {
        driver.element().verifyThat(reporting).exists().perform();
        driver.touch().tap(reporting);
        Report.ReportManager.LogResult("micPass", "Click on Saudi Reporting", "button Clicked Successfully");
        return this;
    }

    @Step("Click on my saudi portfolios")
    public DiscoverPage clickOnMySaudiPortfolios() {
        driver.element().verifyThat(myPortfoliosSaudi).exists().perform();
        driver.touch().tap(myPortfoliosSaudi);
        Report.ReportManager.LogResult("micPass", "Click on my saudi portfolios", "Clicked Successfully");
        return this;
    }

    @Step("Click on Alert button")
    public DiscoverPage clickOnAlertBtn() {
        driver.touch().tap(stockAlert);
        Report.ReportManager.LogResult("micPass", "click on Alert button", "Alert button Clicked Successfully");
        return this;
    }

    @Step("Click on smart invest button")
    public DiscoverPage clickOnSmartInvestBtn() throws InterruptedException {
//        xyCoordinates();
        driver.element().verifyThat(smartInvestBtn).exists().perform();
        driver.touch().tap(smartInvestBtn);
        Report.ReportManager.LogResult("micPass", "Click on smart invest button", "Smart invest button Clicked Successfully");
        return this;
    }

    @Step("Click on donations button")
    public DiscoverPage clickOnDonationsBtn() {
        driver.touch().tap(donationsBtn);
        Report.ReportManager.LogResult("micPass", "Click on donations button", "donations button Clicked Successfully");
        return this;
    }
    @Step("Click on Avg Cost Calculator button")
    public DiscoverPage clickOnAvgCostcalculatorBtn() {
        driver.touch().tap(AvgCostCalcu);
        Report.ReportManager.LogResult("micPass", "Click on donations button", "donations button Clicked Successfully");
        return this;
    }

    @Step("Enter quantity")
    public DiscoverPage enterQuantity(String quantity) throws Exception {
        utils.doubleTap(driver, Quantity);
        driver.element().typeAppend(Quantity, quantity)
                .click(Quantity);
        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }
    @Step("Hide the Keyboard")
    public DiscoverPage HideKeyboard() throws InterruptedException {
        utils.tapOnElement(driver,done_btn,1);
        ReportManager.LogResult("micPass", "Hide the Keyboard", "Keyboard hidden");
        return this;
    }

    @Step("Enter Buy Price")
    public DiscoverPage enterBuyPrice(String Price) throws Exception {
        utils.doubleTap(driver, BuyPrice);
        driver.element().typeAppend(BuyPrice, Price)
                .click(BuyPrice);
        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    @Step("Click on Select Option")
    public DiscoverPage clickOnSelectOption() {
        driver.element().click(SelectOption);
        Report.ReportManager.LogResult("micPass", "Click on Select Option", "Select Option Clicked Successfully");
        return this;
    }
    @Step("Click on Add Portfolio")
    public DiscoverPage clickOnAddPortfolio() {
        driver.element().click(Addportfolio);
        Report.ReportManager.LogResult("micPass", "Click on Add Portfolio Option", "Add Portfolio Option Clicked Successfully");
        return this;
    }
    @Step("Click on Select Portfolio")
    public DiscoverPage clickOnSelectPortfolio() {
        driver.touch().tap(Selectportfolio);
        Report.ReportManager.LogResult("micPass", "Click on Select Portfolio", "Select Portfolio Option Clicked Successfully");
        return this;
    }
    @Step("Click on Portfolio")
    public DiscoverPage clickOnPortfolio() {
        driver.touch().tap(Portfolio);
        Report.ReportManager.LogResult("micPass", "Click on Portfolio", "Portfolio  Clicked Successfully");
        return this;
    }
    @Step("Click on Select")
    public DiscoverPage clickOnSelect() {
        driver.touch().tap(Select);
        Report.ReportManager.LogResult("micPass", "Click on Select", " Select Clicked Successfully");
        return this;
    }
    @Step("Click on Select Stock")
    public DiscoverPage clickOnSelectStock() {
        driver.touch().tap(SelectStock);
        Report.ReportManager.LogResult("micPass", "Click on Select Stock", " Select Stock Clicked Successfully");
        return this;
    }
    @Step("Click on ARAMCO Stock")
    public DiscoverPage clickOnARAMCO() {
        driver.touch().tap(ARAMCO);
        Report.ReportManager.LogResult("micPass", "Click on ARAMCO Stock", " ARAMCO Stock Clicked Successfully");
        return this;
    }
    @Step("Click on Confirm")
    public DiscoverPage clickOnConfirmBtn() {
        driver.touch().tap(confirmBtn);
        Report.ReportManager.LogResult("micPass", "Click on Confirm Button", " Confirm Button Clicked Successfully");
        return this;
    }
    @Step("Click on Save")
    public DiscoverPage clickOnSaveBtn() {
        driver.touch().tap(SaveBtn);
        Report.ReportManager.LogResult("micPass", "Click on Save Button", " Save Button Clicked Successfully");
        return this;
    }
    @Step("Click on Calculator")
    public DiscoverPage clickOnCalculator() {
        driver.touch().tap(CalculatorBtn);
        Report.ReportManager.LogResult("micPass", "Click on Calculator Button", " Calculator Button Clicked Successfully");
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
        utils.MoveToByCoordinates(driver,359,383,74,386);
        driver.element().verifyThat(exploreStocksSaudi).exists().perform();
        driver.touch().tap(exploreStocksSaudi);
        Report.ReportManager.LogResult("micPass", "click on explore stocks", "explore stocks Btn Clicked Successfully");
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("Click on explore stocks international")
    public DiscoverPage clickOnExploreStocksBtn(String market) throws InterruptedException {
//        driver.getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"International Brokerage\"))")).click();
        //   driver.element().performTouchAction().swipeElementIntoView(scrollView,exploreStocksIB, TouchActions.SwipeDirection.DOWN)
        if (market.equalsIgnoreCase("saudi")) {
            driver.touch().tap(exploreStocksSaudi);
        } else if (market.equalsIgnoreCase("invest")) {
            driver.touch().tap(exploreFunds);
            Report.ReportManager.clickSkip();
        } else if (market.equalsIgnoreCase("global")) {
            driver.touch().tap(exploreStocksIB);
        }
        Report.ReportManager.LogResult("micPass", "click on explore stocks", "explore stocks Btn Clicked Successfully");
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("Click on explore funds")
    public DiscoverPage clickOnExploreFundsBtn() {
        driver.element().performTouchAction().swipeElementIntoView(scrollView, exploreFunds, TouchActions.SwipeDirection.DOWN)
                .tap(exploreFunds);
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
        driver.element().assertThat(myPortfoliosInvestFund);
        driver.touch().tap(myPortfoliosInvestFund);
        Report.ReportManager.LogResult("micPass", "click on my portfolios", "my portfolios Btn Clicked Successfully");
        return this;
    }

    @Step("Click on My investment portfolios")
    public DiscoverPage clickOnMyInternationaltPortfoliosBtn() {
        driver.touch().tap(myPortfoliosInt);
        Report.ReportManager.LogResult("micPass", "click on my portfolios", "my portfolios Btn Clicked Successfully");
        return this;
    }

    @Step("Click on Got it button")
    public DiscoverPage clickOnGotItBtn() {
        driver.touch().tap(gotItBtn);
        Report.ReportManager.LogResult("micPass", "tap on got it Btn", "got it Btn Clicked Successfully");
        return this;
    }

    @Step("Click on apply local finance button")
    public DiscoverPage scrollAndClickOnApplyLocalFinanceBtn() throws InterruptedException {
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
        int endY2 = 20;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();
        int startX3 = 523;
        int startY3 = 1900;
        int endX3 = 500;
        int endY3 = 40;
        touchAction.longPress(PointOption.point(startX3, startY3))
                .moveTo(PointOption.point(endX3, endY3))
                .release()
                .perform();
        // driver.element().touch().swipeElementIntoView("Local Brokerage Financing", TouchActions.SwipeMovement.VERTICAL);
        //driver.touch().performTouchAction().swipeElementIntoView(scrollView,applyLocalBrokerageFinancing, TouchActions.SwipeDirection.DOWN).tap(applyLocalBrokerageFinancing);
        driver.element().click(applyLocalBrokerageFinancing);
        Report.ReportManager.LogResult("micPass", "tap on apply local finance Btn", "apply local finance Btn Clicked Successfully");
        return this;
    }

    @Step("Click on IB Cash Transfer")
    public DiscoverPage clickOnIBCashTransfer() {
        driver.touch().tap(cashTransferBtn);
        Report.ReportManager.LogResult("micPass", "Click on IB Cash Transfer", "IB Cash TransferClicked Successfully");
        return this;
    }

    @Step("Click on IF Cash Transfer")
    public DiscoverPage clickOnIFCashTransfer() {
        driver.touch().tap(cashTransferBtn);
        Report.ReportManager.LogResult("micPass", "Click on IB Cash Transfer", "IB Cash TransferClicked Successfully");
        return this;
    }

    @Step("Click on apply local finance button")
    public DiscoverPage clickOnApplyLocalFinanceBtn() {
        driver.touch().tap(applyLocalBrokerageFinancing);
        Report.ReportManager.LogResult("micPass", "tap on apply local finance Btn", "apply local finance Btn Clicked Successfully");
        return this;
    }

    @Step("Click on Track My Application")
    public DiscoverPage clickOnTrackMyApplicationBtn() {
        driver.element().verifyThat(trackMyApplication).exists().perform();
        driver.touch().tap(trackMyApplication);
        Report.ReportManager.LogResult("micPass", "tap on Track My Application", "Clicked Successfully");
        return this;
    }


    @Step("Click on My international portfolios")
    public DiscoverPage scrollAndClickOnMyIntPortfolios() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().performTouchAction().swipeElementIntoView(scrollView, myPortfoliosInt, TouchActions.SwipeDirection.DOWN)
                    .tap(myPortfoliosInt);
            Thread.sleep(2000);
            driver.element().touch().swipeElementIntoView(scroller, availableCash, SwipeDirection.DOWN);
        } else {
            driver.touch().tap(myPortfoliosInt);
        }
        Report.ReportManager.LogResult("micPass", "tap on my international portfolios Btn", "my international portfolios Btn Clicked Successfully");

        return this;
    }

    @Step("Click on Power Of Attorney")
    public DiscoverPage clickOnPowerOfAttorney() {
        driver.element().verifyThat(powerOfAttorney).exists().perform();
        driver.touch().tap(powerOfAttorney);
        Report.ReportManager.LogResult("micPass", "Click on Power Of Attorney", "PoA Btn Clicked Successfully");
        return this;
    }

    @Step("Click on Holdings Transfer")
    public DiscoverPage clickOnHoldingsTransfer() {
        driver.element().verifyThat(holdingsTransfer).exists().perform();
        driver.touch().tap(holdingsTransfer);
        Report.ReportManager.LogResult("micPass", "Click on Holdings Transfer", "Holdings Transfer Btn Clicked Successfully");
        return this;
    }

    @Step("Click on My Portfolios under Saudi Market")
    public DiscoverPage clickOnMyPortfoliosLB() {
        driver.element().verifyThat(myPortfoliosSaudi).exists().perform();
        driver.touch().tap(myPortfoliosSaudi);
        Report.ReportManager.LogResult("micPass", "Click on My Portfolios under Saudi Market", "Clicked Successfully");
        return this;
    }

    @Step("Click on Invenstment Calculator")
    public DiscoverPage ClickOnInvenstmentCalculator() throws InterruptedException{
        utils.MoveToByCoordinates(driver,393,375,37,375);
        driver.element().click(Investment_Calculator);
        Report.ReportManager.LogResult("micPass", "Click on Invenstment Calculator", "Clicked Successfully");
        return this;
    }

    @Step("Click on Download")
    public DiscoverPage ClickOndownloadsheet() throws InterruptedException{
        driver.element().click(downloadsheet);
        Thread.sleep(3000);
        driver.element().click(backbar);
        Report.ReportManager.LogResult("micPass", "Click on Download Sheet", "Clicked Successfully");
        return this;
    }

    @Step("Click on Pie Chart Values")
    public DiscoverPage ClickOnpiechart() throws InterruptedException{
        driver.element().click(piechart);
        Thread.sleep(3000);
        driver.element().click(backbar);
        Report.ReportManager.LogResult("micPass", "Click on Pie Chart Values", "Clicked Successfully");
        return this;
    }

    @Step("Enter Additive amount")
    public DiscoverPage enteradditiveAmount(String quantity) throws Exception {
        utils.doubleTap(driver, Additive_amount);
        driver.element().typeAppend(Additive_amount, quantity);
        utils.tapOnElement(driver,done_btn,1);
        Report.ReportManager.LogResult("micPass", "Enter Amount", "Amount entered Successfully");
        return this;
    }

//    @Step("Enter Returns")
//    public DiscoverPage enterReturns(String quantity) throws Exception {
//        utils.MoveToByCoordinates(driver,412,703,412,501);
//        driver.element().click(Returns);
//        driver.element().clear(Returns);
//        driver.element().typeAppend(Returns, quantity);
//        utils.tapOnElement(driver,done_btn,1);
//        Report.ReportManager.LogResult("micPass", "enter Returns", "Returns entered Successfully");
//        return this;
//    }

//    @Step("Enter Duration")
//    public DiscoverPage enterDuration(String quantity) throws Exception {
//        driver.element().click(Duration);
//        driver.element().clear(Duration);
//        driver.element().typeAppend(Duration, quantity);
//        utils.tapOnElement(driver,done_btn,1);
//        Report.ReportManager.LogResult("micPass", "enter Returns", "Returns entered Successfully");
//        return this;
//    }

    public DiscoverPage xyCoordinates() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 400;
        int startY1 = 1750;
        int endX1 = 400;
        int endY1 = 500;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        int startX2 = 400;
        int startY2 = 1750;
        int endX2 = 400;
        int endY2 = 900;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();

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


        if (driver.element().isElementDisplayed(performanceForcast)) {
            Report.ReportManager.LogResult("micPass", "verify Performance forcast", "Performance forcast is displayed successfully");
        } else {
            Report.ReportManager.LogResult("micFail", "verify Performance forcast", "Performance forcast is Not displayed");
        }

        return this;
    }

    @Step("Click on Create Shortcut")
    public DiscoverPage clickOnCreateShortcut() {
        driver.element().verifyThat(createShortcutBtn).exists().perform();
        driver.element().click(createShortcutBtn);

        Report.ReportManager.LogResult("micPass", "Click on Create Shortcut", "Clicked successfully");
        return this;
    }


    @Step("Add a service")
    public DiscoverPage addService() {
        driver.element().verifyThat(addRemoveService).exists().perform();
        driver.element().click(addRemoveService);

        Report.ReportManager.LogResult("micPass", "Add a service", "Added successfully");
        return this;
    }

    @Step("Remove a service")
    public DiscoverPage removeService() {
        driver.element().verifyThat(addRemoveService).exists().perform();
        driver.element().click(addRemoveService);

        Report.ReportManager.LogResult("micPass", "Remove a service", "Removed successfully");
        return this;
    }

    @Step("Click On Save Button")
    public DiscoverPage clickOnSave() {
        driver.element().verifyThat(saveBtn).exists().perform();
        driver.element().click(saveBtn);

        Report.ReportManager.LogResult("micPass", "Add a service", "Clicked successfully");
        return this;
    }

    @Step("Enter number of share")
    public DiscoverPage shareNumber(String share) throws Exception {
        driver.element().verifyThat(shareNumber).exists().perform();
        utils.doubleTap(driver, shareNumber);
        driver.element().typeAppend(shareNumber, share);
        Report.ReportManager.LogResult("micPass", "enter share number", "share number entered Successfully");
        return this;
    }

}
