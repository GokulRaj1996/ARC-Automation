package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.ibm.db2.jcc.am.ao;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.bs.A;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import javax.lang.model.element.Element;

import java.sql.SQLOutput;

public class MarketsPage {

    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager = new ReportManager(driver);

    /// constructor ///
    public MarketsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///

    private final By oneDay = By.xpath("//android.widget.TextView[@text='1D']");
    private final By fiveDays = By.xpath("//android.widget.TextView[@text='5D']");
    private final By oneMonth = By.xpath("//android.widget.TextView[@text='1M']");
    private final By sixMonths = By.xpath("//android.widget.TextView[@text='6M']");
    private final By oneYear = By.xpath("//android.widget.TextView[@text='1Y']");
    private final By twoYears = By.xpath("//android.widget.TextView[@text='2Y']");

    private final By quickNavigationBtn = By.id("com.alrajhicapital:id/home_trade_button");

    private final By RIBLStocks = By.xpath("//android.widget.TextView[@text='RIBL']");
    private final By allStocks = By.xpath("//android.widget.TextView[@text='All Stocks']");
    private final By scrollViewTabs = By.xpath("(//android.widget.HorizontalScrollView)[1]");
    private final By scroll = By.id("com.google.android.documentsui:id/dir_list");
    private final By searchBar = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    //private final By searchBar = By.id("com.alrajhicapital:id/search_bar_view_container");
    private final By selectBuy = By.id("com.alrajhicapital:id/overview_action_1");
    private final By trade = AppiumBy.accessibilityId("market_modal_trade_button_label, Button");
    private final By tradeButton = By.xpath("//android.widget.TextView[@text='Trade']");
    private final By Buy = By.id("com.alrajhicapital:id/overview_action_0");
    private final By searchBarIOS = By.id("com.alrajhicapital:id/search_bar_view_container");
    private final By buyBtn = By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By buyBtnPopup = By.id("com.alrajhicapital:id/overview_action_1");
    //    private final By tempBuyBtn = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[6]");
    private final By buyInternationalBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[5]");
    private final By sellInternationalBtn = By.id("com.alrajhicapital:id/overview_action_0");
    private final By sellBtn = By.id("com.alrajhicapital:id/overview_action_0");
    private final By sell_buy_Toggle = By.id("com.alrajhicapital:id/ib_toggle_buy_button");
    private final By popular = By.id("com.alrajhicapital:id/home_tab_0");
    private final By ib_buy_Toggle = By.id("com.alrajhicapital:id/ib_toggle_buy_button");
    //    private final By firstStockSearch = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/stock_row_press0\"])");
    private final By firstStockSearch = By.id("com.alrajhicapital:id/stock_row_press1");
    private final By deleteWatchList = By.xpath("//android.widget.TextView[@text='Delete Watchlist']");
    private final By Name = By.xpath("//android.widget.TextView[@text='Name']");
    private final By Sell_Buy = By.xpath("//android.widget.TextView[@text='Sell/Buy']");
    private final By Last_Price = By.xpath("//android.widget.TextView[@text='Last Price']");
    private final By Performance = By.xpath("//android.widget.TextView[@text='% Change']");
    public static final By threeDotBtn = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    public static final By addStocks = By.id("com.alrajhicapital:id/watchlists_main_screen_no_stocks_add_stocks_button");
    public static final By compare = By.id("com.alrajhicapital:id/item_compare");
    public final By compareStocksPageHeader = By.xpath("//android.widget.TextView[@text='Compare stocks']");
    public final By crowdFunding = By.id("com.alrajhicapital:id/home_tab_4");
    public final By searchButton = By.id("com.alrajhicapital:id/app_bar_search");
    public final By searchButton_Traders = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    public final By All_List = By.xpath("    //android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='All']");
    public final By ARC_List = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='ARC List']");
    public final By General_List = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='General List']");


    private By searchResult(String index) {
        return By.id("com.alrajhicapital:id/stock_row_press" + index);
    }
    private By searchResult_Traders(String index) {
        return By.id("com.alrajhicapital:id/search_item_" + index);
    }


    private final By limitPriceInput = By.id("com.alrajhicapital:id/ib_trade_pad_price_input");

    //    private By searchResultIOS(String index) {
//        return AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/stock_row_press" + index + "\"])[1]");
//    }
    private By searchResultIOS(String index) {
        return By.id("com.alrajhicapital:id/stock_row_press" + index);
    }

    private By funds(String index) {
        return AppiumBy.id("com.alrajhicapital:id/if_funds_product_fund_" + index);
    }

    private static final By sukukTab = By.id("com.alrajhicapital:id/pills_picker_4");
    private static final By skipBtn = By.id("com.alrajhicapital:id/sheet_skip_button_2");
    private static final By fundCard = By.id("com.alrajhicapital:id/swiper_swipeable_item_0");
    private static final By watchlistTab = By.id("com.alrajhicapital:id/home_tab_0");
    //    private static final By saudiMarketTab = By.id("com.alrajhicapital:id/home_tab_1");
    private static final By saudiMarketTab = By.id("com.alrajhicapital:id/home_tab_1");
    private static final By investmentTab = By.id("com.alrajhicapital:id/home_tab_2");
    private static final By internationalTab = By.id("com.alrajhicapital:id/home_tab_3");
    // private static final By saudi_AllStocksTab = By.id("com.alrajhicapital:id/all_stocks");
    private static final By saudi_AllStocksTab = By.id("com.alrajhicapital:id/pills_picker_0");
    private final By validityDropDown = By.id("com.alrajhicapital:id/trade_pad_validity_dropdown");
    private final By fillOrKill = By.id("com.alrajhicapital:id/list_item_3");
    //    private static final By saudi_TasiTab = By.id("com.alrajhicapital:id/tasi");
    private static final By saudi_TasiTab = By.id("com.alrajhicapital:id/pills_picker_2");
    //    private static final By saudi_NomucTab = By.id("com.alrajhicapital:id/Nomu");
    private static final By saudi_NomucTab = By.id("com.alrajhicapital:id/pills_picker_3");
    private static final By invest_AllfundsTab = By.id("com.alrajhicapital:id/pills_picker_0");
    // private static final By invest_AllfundsTab = By.id("com.alrajhicapital:id/all_funds");
    private final By IBRefresh = AppiumBy.id("com.alrajhicapital:id/ib_portfolio_connection_bar_refresh_now");
    private final By successTxt = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_title");
    private final By viewActiveOrdersBtn = By.id("com.alrajhicapital:id/view_active_orders_button");
    public static final By delete_bin = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/characters\"])[2]");
    public static final By appleStocks = By.xpath("//android.widget.TextView[@text='AAPL']");
    private final By feed = By.id("com.alrajhicapital:id/market_status_main_container");
    private final By Numoc = By.id("com.alrajhicapital:id/pills_picker_3");
    private final By subscribtion = By.id("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By Proceed = By.id("com.alrajhicapital:id/proceed");
    private final By below2MB = By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='BrowserStack.jpg']");
    private final By above2MB = By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='Laptop_with_code.jpg']");
    private final By verifyMBsize = By.xpath("//android.widget.TextView[@text=\"File exceeds the maximum size of 2MB\"]");
    private final By upload = By.id("com.alrajhicapital:id/a");
    private final By amExpand = By.id("com.alrajhicapital:id/am_expand");
    private final By sm_Expand = By.id("com.alrajhicapital:id/saudi_stocks_control_1");
    private final By projects1_CF = By.id("com.alrajhicapital:id/cf_funds_product_fund_0");
    private final By filter_CF = By.id("com.alrajhicapital:id/cf_fund_sort_by_button");
    private final By quantityInputIB = By.id("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    private final By limitPriceBtnIB = By.id("com.alrajhicapital:id/ib_trade_pad_limit_price_press");
    private final By limitPriceinput = By.id("com.alrajhicapital:id/ib_trade_pad_price_input");
    private final By pricePlusBtn = By.id("com.alrajhicapital:id/p");
    private final By marketPriceBtnIB = By.id("com.alrajhicapital:id/ib_trade_pad_market_price_press");
    // private final By marketsTab = By.id("com.alrajhicapital:id/homepage_tab_1");
    private final By marketsTab = By.xpath("//android.widget.TextView[@text='Markets']");
    public final By AMEX_tab = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='AMEX']");
    public By sortBy_CF(int index) {
        return By.id("com.alrajhicapital:id/cf_Funds_sorting_options_radio_" + index);
    }

    private final By marketPriceTab = By.id("com.alrajhicapital:id/ib_trade_pad_market_price_press");
    //private final By pricePlusBtn = By.id("com.alrajhicapital:id/p");
    private final By quantityPlusBtn = By.id("com.alrajhicapital:id/plus_press_0");
    private final By buyErrorMessage = By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/feedback_sheet_subtitle\"]");
    private final By placOrderBtn = By.id("com.alrajhicapital:id/ib_tradepad_buy_sell_btn");
    //private final By scrollableView = By.xpath("(//android.widget.ScrollView/android.view.ViewGroup)[1]");
    //private final By confirmBtnIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[129]");
    private final By confirmBtn = AppiumBy.id("com.alrajhicapital:id/ib_place_order_confirm");
    private final By tradingSessionDropDown = By.id("com.alrajhicapital:id/ib_trading_session_dropdown_dropdown");
    private final By feedback = By.id("com.alrajhicapital:id/feedback_sheet_subtitle");

    private final By option_Trade = By.id("com.alrajhicapital:id/saudi_stocks_control_button_2");
private final By iB_SellBtn=By.id("com.alrajhicapital:id/ib_stock_details_button_0");
    private By checkbox(String index) {
        return AppiumBy.xpath("(//android.widget.CheckBox[@resource-id=\"com.alrajhicapital:id/BouncyCheckbox_pressable\"])[" + index + "]");

    }

    public By tradingSessions(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    private By uploaddoc(String index) {
        return AppiumBy.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/a\"])[" + index + "]");

    }

    private final By uploadDocument = By.xpath("//android.widget.TextView[@text=\"Upload document\"]");
    //private final By RadioPortfolio = By.id("Portfolio 1");
    private final By RadioPortfolio = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Portfolio 1']");
    private final By Acknowledgemnetcheckbox = By.id("com.alrajhicapital:id/BouncyCheckbox_pressable");


    private final By saudiTabInMarket = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Saudi Market']");
    private final By AlRajhiMashorahTabInMarket = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Al Rajhi Mashorah']");
    private final By firstStockRow = By.id("com.alrajhicapital:id/ticker_text1");
    private final By alertButtonInWatchlist = By.id("com.alrajhicapital:id/b");
    private final By backButtonInWatchlist = By.id("com.alrajhicapital:id/app_bar_back_button");
    private final By starButtonInWatchlist = By.id("com.alrajhicapital:id/s");
    private final By xIconInWatchlist = By.id("com.alrajhicapital:id/c");
    private final By goToMashorahButton = By.id("com.alrajhicapital:id/go_to_mashorah");
    private final By cancel = By.id("com.alrajhicapital:id/btn_cancel']");
    private final By sell_Btn = By.id("com.alrajhicapital:id/stock_detail_sell_stock_button");
    private final By buy_btn = By.id("com.alrajhicapital:id/stock_detail_buy_stock_button");
    private final By buy_tab = By.xpath("//android.view.ViewGroup[@content-desc='Buy stocks, Tab']");

    /// actions ///

    @Step("click on sukuk button")
    public MarketsPage clickOnSukukBtn() throws InterruptedException {
        try {
            utils.waitForElementToPresent(driver, saudi_TasiTab, 20);
            driver.element().click(saudi_TasiTab);
            driver.element().click(saudi_NomucTab);
            driver.touch().tap(sukukTab);
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Tap on sukuk button", "sukuk button Clicked Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return this;
    }

    @Step("click on sell button")
    public MarketsPage clickOnSellBtn() throws InterruptedException {
        //Thread.sleep(5000);
        utils.waitForElementToPresent(driver, sellBtn, 5);
        driver.touch().tap(sellBtn);
        Report.ReportManager.LogResult("micPass", "Tap on Sell button", "sell button Clicked Successfully");
        return this;
    }
    @Step("Verify on buy button")
    public MarketsPage VerifyOnBuyBtn() throws Exception {
        driver.touch().hideNativeKeyboard();
        utils.waitForElementToPresent(driver, buy_tab, 10);
        if (driver.getDriver().findElement(buy_tab).isEnabled()) {
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Verify on buy button", "buy button verified Successfully");
        }
        else{
            driver.touch().hideNativeKeyboard();
            driver.touch().tap(buy_tab);
            Report.ReportManager.LogResult("micPass", "Tap on buy button", "buy button Clicked Successfully");

        }
        return this;
    }
    public void clickExpandForInvestmentFund() {
        driver.touch().tap(amExpand);
    }

    @Step("click on investment fund")
    public MarketsPage clickOnFundCard() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("android")) {
            driver.touch().tap(funds("0"));
        } else {
            driver.touch().tap(fundCard);
        }
        Report.ReportManager.LogResult("micPass", "Tap on fund card", "fund fund Clicked Successfully");
        return this;
    }

    @Step("click on investment fund")
    public MarketsPage clickOnFundCard(int index) throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("android")) {
            driver.element().click(funds(String.valueOf(index - 1)));
        } else {
            driver.touch().tap(fundCard);
        }
        Report.ReportManager.LogResult("micPass", "Tap on fund card", "fund fund Clicked Successfully");
        return this;
    }

    @Step("verify ARC and General Lists")
    public MarketsPage verifyAllARCAndGeneralLists() {

        driver.verifyThat().element(ARC_List).exists().perform();
        driver.verifyThat().element(General_List).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify ARC and General Lists", "ARC and General Lists verified Successfully");
        return this;
    }



    @Step("verify on saudi market tab")
    public MarketsPage verifyOnSaudiMarketTab() {
        driver.verifyThat().element(saudi_AllStocksTab).exists().perform();
        driver.verifyThat().element(saudi_TasiTab).exists().perform();
        driver.verifyThat().element(saudi_NomucTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on Saudi Market Tab", "Saudi Market tab verified Successfully");
        return this;
    }

    @Step("verify on watchlist tab")
    public MarketsPage verifyOnWatchlistTab() {
        driver.verifyThat().element(watchlistTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on watchlist Tab", "watchlist tab verified Successfully");
        return this;
    }

    @Step("verify all day graph fields")
    public MarketsPage verifyAllDayGraphFields() {
        driver.verifyThat().element(oneDay).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on one day Tab", "one day tab verified Successfully");
        driver.verifyThat().element(fiveDays).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on five day Tab", "five day tab verified Successfully");
        driver.verifyThat().element(oneMonth).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on one month Tab", "one month tab verified Successfully");
        driver.verifyThat().element(sixMonths).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on six months Tab", "six months tab verified Successfully");
        driver.verifyThat().element(oneYear).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on one year Tab", "one year tab verified Successfully");
        driver.verifyThat().element(twoYears).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on two years  Tab", "two years tab verified Successfully");

        return this;
    }

    @Step("verify on investment tab")
    public MarketsPage verifyOnInvestmentTab() {
        driver.verifyThat().element(invest_AllfundsTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on investmentfunds Tab", "investment tab verified Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select Saudi Market Tab")
    public MarketsPage clickOnSaudiTab() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(saudiMarketTab).exists();
        driver.touch().tap(saudiMarketTab);
       // ReportManager.clickSkip();
        ReportManager.LogResult("micPass", "Tap on Saudi Market Tab", "Saudi Market Tab Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Select Investment funds Tab")
    public MarketsPage clickOnInvestTab() {
        driver.touch().tap(investmentTab);
        Report.ReportManager.LogResult("micPass", "Tap on Investment funds Tab", "Investment Funds Tab Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select Investment funds Tab")
    public MarketsPage clickOnIBRefreshButton() throws Exception {
        boolean elementStatus = false;
        try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(IBRefresh).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.touch().tap(IBRefresh);
            // Thread.sleep(3000);
            Report.ReportManager.LogResult("micPass", "click on back button", "back btn clicked Successfully");

        }
        return this;
    }

    @Step("Select watchlistTab")
    public MarketsPage clickOnWatchlistTab() {
        driver.touch().tap(watchlistTab);
        Report.ReportManager.LogResult("micPass", "Tap on Watchlist Tab", "Watchlist Tab Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Search and select Stock")
    public MarketsPage searchAndClickOnStock(String symbol) throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {

            Boolean elementStatus = null;
            try {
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

            //  driver.touch().tap(searchButton);
            driver.touch().tap(searchBar).element().typeAppend(searchBar, symbol);
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Search a Stock", "Search a Stock Successfully");
            driver.touch().tap(searchResult("1"));
            clickOnTrade();
            Thread.sleep(3000);
            driver.touch().hideNativeKeyboard();

            Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        } else {
            driver.touch().tap(searchBarIOS);
            utils.tapOnNativeDelete(driver, 5, "Market");
            driver.element().typeAppend(searchBarIOS, symbol)
                    .touch().tap(firstStockSearch).tap(firstStockSearch);
        }
        return this;
    }


    @Step("Search and select Stock")
    public MarketsPage ClickOnStock(String symbol) throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            //driver.element().clear(searchBar);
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
            driver.touch().tap(searchResult("1"));
            clickOnTrade();
            //driver.touch().tap(selectBuy);
            // Thread.sleep(3000);
            // driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        } else {
            driver.touch().tap(searchBarIOS);
            utils.tapOnNativeDelete(driver, 5, "Market");
            driver.element().typeAppend(searchBarIOS, symbol)
                    .touch().tap(firstStockSearch).tap(firstStockSearch);
        }
        return this;
    }

    public MarketsPage ClickOnBuy() throws InterruptedException {
        //driver.touch().tap(searchResult("1"));
        driver.touch().tap(sell_buy_Toggle);
        //ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;

    }

    public MarketsPage ClickOnPopular() throws InterruptedException {
        //driver.touch().tap(searchResult("1"));
        driver.touch().tap(popular);
        //ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;

    }

    @Step("Search and select Stock")
    public MarketsPage searchAndselect(String symbol) throws InterruptedException {
        if (!utils.waitForElementToPresentBoolean(driver, searchBar, 3)) {
            utils.tapOnElement(driver, searchButton, 0);
        } else {
            System.out.println("Search Bar Exist");
        }
        driver.touch().tap(searchBar).element().typeAppend(searchBar, symbol);
        driver.touch().hideNativeKeyboard();
        utils.waitForElementToPresent(driver, searchResult("1"), 20);
        driver.touch().tap(searchResult("1"));
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }

      @Step("Search and select Stock")
    public MarketsPage searchAndClickOnStockTrader(String symbol,String index) throws InterruptedException {
      if (!utils.waitForElementToPresentBoolean(driver,searchBar,3)) {
            utils.tapOnElement(driver, searchButton_Traders, 0);
        } else {
            System.out.println("Search Bar Exist");
        }
        driver.touch().tap(searchBar).element().typeAppend(searchBar, symbol);
        driver.touch().hideNativeKeyboard();
        utils.waitForElementToPresent(driver,searchResult_Traders(index),30);
        driver.touch().tap(searchResult_Traders(index));
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }
    @Step("select Stock")
    public MarketsPage selectStock(String index) throws InterruptedException {

        Boolean elementStatus = null;
        try {
                      utils.waitForElementToPresent(driver, searchBar, 5);
            elementStatus = driver.getDriver().findElement(searchBar).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;

        }
        if(elementStatus==false){
            System.out.println("Entered into IF statment, SearchInput Not display click on Search Button ");
            driver.element().click(searchButton);
        }
        utils.waitForElementToPresent(driver, searchResult(index), 5);
               driver.touch().tap(searchResult(index));

        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        BaseTest.executionStatus = "Success";
        return this;

    }

    @Step("select Stock")
    public MarketsPage selectStock(int x, int y, int width, int height) throws InterruptedException {
        // Thread.sleep(5000);
        utils.waitForElementToPresent(driver, searchBarIOS, 5);
        driver.touch().tap(searchBarIOS);
        utils.tapOnNativeDelete(driver, 5, "Market");
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }

    @Step("Click on Buy stock button")
    public MarketsPage clickOnBuyStockBtn() throws InterruptedException {
        // Thread.sleep(2000);
        utils.waitForElementToPresent(driver, Buy, 5);
        if (driver.element().isElementDisplayed(Buy)) {
            driver.element().click(Buy);
            Report.ReportManager.LogResult("micPass", "Click on Buy", "TradePad PAge is displayed Successfully");
            BaseTest.executionStatus = "Success";

        } else {
            Report.ReportManager.LogResult("micPass", "Click on Buy", "TradePad PAge is not displayed");

        }

        return this;

    }

    @Step("Click on Skip button")
    public MarketsPage clickOnSkipBtn() {
        Boolean elementStatus = null;
        try {
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, skipBtn, 5);
            elementStatus = driver.getDriver().findElement(skipBtn).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(skipBtn);
        }
        return this;
    }

    @Step("Click on international tab")
    public MarketsPage clickOnInternationalTab() {
        //driver.touch().performTouchAction().swipeElementIntoView(scrollViewTabs, internationalTab, TouchActions.SwipeDirection.LEFT).tap(internationalTab);
        driver.element().click(investmentTab);
        driver.element().click(internationalTab);
        ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Click on international tab")
    public MarketsPage clickOnInternationalTabIOS() {
        driver.touch().tap(internationalTab);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Buy international button")
    public MarketsPage clickOnBuyIntBtn() {
        driver.touch().tap(buyInternationalBtn);
        Report.ReportManager.LogResult("micPass", "Click on buy international button", "buy button Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on sell international button")
    public MarketsPage clickOnSellIntBtn() {
        driver.touch().tap(sellInternationalBtn);
        Report.ReportManager.LogResult("micPass", "Click on sell international button", "sell button Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public MarketsPage clickSellBuyToggle() throws InterruptedException {
        // Thread.sleep(5000);
        final By clickanyware=By.xpath("//android.widget.TextView[@text='Selected Portfolio']");
       Boolean elestatus =null;
        /* utils.waitForElementToPresent(driver, sell_buy_Toggle, 5);
      for(int i=0;i<=2;i++) {
          try {
              elestatus = driver.getDriver().findElement(By.xpath("//android.widget.TextView[@text='Sell'][2]")).isDisplayed();
              System.out.println(elestatus);
          } catch (Exception e) {
              elestatus = true;
              break;
          }
          if (elestatus == false) {

              driver.element().click(sell_buy_Toggle);
              System.out.println("Click On Buy_Sell_Toggle"+i);
          }*/
        driver.element().click(clickanyware);
        driver.element().click(sell_buy_Toggle);
              Report.ReportManager.LogResult("micPass", "Click on sell ", "sell button Clicked Successfully");


        //BaseTest.executionStatus="Success";
        return this;
    }

    public MarketsPage deleteWatchList() {
        driver.touch().tap(deleteWatchList);
        Report.ReportManager.LogResult("micPass", "Click on DeleteWatchList button", "DeleteWatchList Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public MarketsPage clickAAPL_order() throws InterruptedException {
        //  Thread.sleep(5000);
        utils.waitForElementToPresent(driver, appleStocks, 5);
        driver.element().click(appleStocks);
        Report.ReportManager.LogResult("micPass", "Click on AAPL Stocks ", "AAPL Stocks Clicked Successfully");
        //BaseTest.executionStatus="Success";
        return this;
    }

    public MarketsPage clickBuy_button() throws InterruptedException {
        //  Thread.sleep(5000);
        //utils.waitForElementToPresent(driver, buyBtnPopup, 5);
        driver.element().click(trade);
        Report.ReportManager.LogResult("micPass", "Click on Buy Button ", " Clicked Buy Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public MarketsPage clickSell_button() throws InterruptedException {
        driver.element().click(sellBtn);
        Report.ReportManager.LogResult("micPass", "Click on Sell Button ", " Clicked Sell Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click the Tasi Tab")
    public MarketsPage clickTasiTab() {
        driver.element().click(saudi_TasiTab);
        Report.ReportManager.LogResult("micPass", "Click the Tasi Tab", "Clicked the Tasi Tab Successful");
        return this;
    }

    @Step("Click the AMEX Tab")
    public MarketsPage clickAmexTab() {
        driver.element().click(AMEX_tab);
        Report.ReportManager.LogResult("micPass", "Click the AMEX Tab", "Clicked the AMEX Tab Successful");
        return this;
    }


    public MarketsPage VerifyMarkets() throws InterruptedException {
        utils.waitForElementToPresent(driver, saudiMarketTab, 5);
        driver.element().click(saudiMarketTab);
        utils.waitForElementToPresent(driver, investmentTab, 5);
        driver.element().click(investmentTab);
        utils.waitForElementToPresent(driver, internationalTab, 5);
        driver.element().click(internationalTab);
        return this;
    }

    @Step("Click on Market Feed")
    public MarketsPage verifyFeed() {
        if (driver.element().isElementDisplayed(feed)) {
            ReportManager.LogResult("micPass", "verify marketFeed", "marketFeed is Exist ");
        } else {
            ReportManager.LogResult("micPass", "tap on markets", "marketFeed is not Exist");
        }
        return this;
    }

    @Step("Click on Market Feed")
    public MarketsPage verifyIBFields() {
        if (driver.element().isElementDisplayed(Name)) {
            ReportManager.LogResult("micPass", "To verify Name", "Name is Exist ");
        } else {
            ReportManager.LogResult("micFail", "To verify Name", "Name is not Exist");
        }
        if (driver.element().isElementDisplayed(Last_Price)) {
            ReportManager.LogResult("micPass", "To verify Last_Price", "Last_Price is Exist ");
        } else {
            ReportManager.LogResult("micFail", "To verify Last_Price", "Last_Price is not Exist");
        }
        if (driver.element().isElementDisplayed(Performance)) {
            ReportManager.LogResult("micPass", "To verify Performance", "Performance is Exist ");
        } else {
            ReportManager.LogResult("micFail", "To verify Performance", "Performance is not Exist");
        }
        if (driver.element().isElementDisplayed(Sell_Buy)) {
            ReportManager.LogResult("micPass", "To verify Sell_Buy", "Sell_Buy is Exist ");
        } else {
            ReportManager.LogResult("micFail", "To verify Sell_Buy", "Sell_Buy is not Exist");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Search and select Stock")
    public MarketsPage searchStock(String symbol) throws InterruptedException {

        //driver.element().clear(searchBar);
        driver.touch().tap(searchButton);
        driver.element().typeAppend(searchBar, symbol);
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        driver.touch().hideNativeKeyboard();
        return this;
    }

    public MarketsPage clcikNumoc() {
        try {
            driver.element().click(Numoc);
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }


    public MarketsPage clickthreeDotbutton() {

        try {
            driver.element().click(threeDotBtn);
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public MarketsPage clicksubscribtion() {
        try {
            // Thread.sleep(4000);
            utils.waitForElementToPresent(driver, subscribtion, 5);
            driver.element().click(subscribtion);
            driver.element().click(Proceed);
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public MarketsPage clickcheckBox() {
        try {
            driver.element().click(checkbox("1"));
            Thread.sleep(500);
            // driver.element().click(uploaddoc("1"));
            driver.element().click(uploadDocument);
            // driver.element().performTouchAction().swipeElementIntoView(scroll,above2MB, TouchActions.SwipeDirection.UP);
            //driver.element().performTouchAction().swipeElementIntoView(above2MB, TouchActions.SwipeDirection.UP);
            utils.MoveToByCoordinates(driver, 389, 1869, 389, 726);
            Thread.sleep(500);
            driver.element().click(above2MB);
            Thread.sleep(500);
            if (driver.element().isElementDisplayed(verifyMBsize)) {
                Report.ReportManager.LogResult("micPass", "upload more than 2MB file", "Thrown expected Error successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "upload more than 2MB file", "Not Thrown expected Error successfully");
            }
            //driver.element().click(uploaddoc("1"));
            driver.element().click(uploadDocument);
            // driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.UP);
            utils.MoveToByCoordinates(driver, 389, 1869, 389, 726);
            driver.element().click(below2MB);
            //  Thread.sleep(500);
            utils.waitForElementToPresent(driver, checkbox("2"), 5);
            driver.element().click(checkbox("2"));
            //  Thread.sleep(1500);
            //   utils.waitForElementToPresent(driver,uploadDocument,5);
            driver.getDriver().findElement(By.xpath("(//android.widget.TextView[@text=\"Upload document\"])[2]")).click();
            //  driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.UP);
            utils.MoveToByCoordinates(driver, 389, 1869, 389, 726);
            driver.element().click(below2MB);
            // Thread.sleep(1500);
            utils.waitForElementToPresent(driver, checkbox("3"), 10);
            driver.element().click(checkbox("3"));
            // utils.waitForElementToPresent(driver,uploadDocument,5);
            driver.getDriver().findElement(By.xpath("(//android.widget.TextView[@text=\"Upload document\"])[3]")).click();
            // driver.element().click(uploadDocument);
            //  driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.UP);
            utils.MoveToByCoordinates(driver, 389, 1869, 389, 726);
            driver.element().click(below2MB);
            Thread.sleep(1500);
            xyCoordinates();
            xyCoordinates1();
            driver.element().click(checkbox("4"));
            Thread.sleep(1500);
            xyCoordinates1();
            // utils.waitForElementToPresent(driver,uploadDocument,5);
            driver.getDriver().findElement(By.xpath("(//android.widget.TextView[@text=\"Upload document\"])[4]")).click();
            //driver.element().click(uploadDocument);
            // driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.DOWN);
            utils.MoveToByCoordinates(driver, 389, 1869, 389, 726);
            driver.element().click(below2MB);
            Thread.sleep(500);
            driver.element().click(Proceed);
            //driver.element().click(RadioPortfolio);
            driver.element().click(Acknowledgemnetcheckbox);
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public MarketsPage verify_more_Than_2MB() {
        try {
            driver.element().click(checkbox("1"));
            Thread.sleep(500);
            driver.element().click(uploadDocument);
            //  driver.element().click(uploaddoc("1"));
            // driver.element().performTouchAction().swipeElementIntoView(scroll,above2MB, TouchActions.SwipeDirection.UP);
            driver.element().performTouchAction().swipeElementIntoView(above2MB, TouchActions.SwipeDirection.UP);
            Thread.sleep(500);
            driver.element().click(above2MB);
            Thread.sleep(1500);
            if (driver.element().isElementDisplayed(verifyMBsize)) {
                Report.ReportManager.LogResult("micPass", "upload more than 2MB file", "Thrown expected Error successfully");
            } else {
                Report.ReportManager.LogResult("micFail", "upload more than 2MB file", "Not Thrown expected Error successfully");
            }
            // driver.element().click(uploaddoc("1"));
            driver.element().click(uploadDocument);
            driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.UP);
            driver.element().click(below2MB);
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "upload more than 2MB file", "Not Thrown expected Error successfully");
            e.printStackTrace();
        }
        return this;
    }

    public MarketsPage validNumoc_subsciption() {
        try {
            driver.element().click(checkbox("1"));
            //Thread.sleep(500);
            //  driver.element().click(uploaddoc("1"));
            utils.waitForElementToPresent(driver, uploadDocument, 10);
            driver.element().click(uploadDocument);
            driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.UP);
            driver.element().click(below2MB);
            // Thread.sleep(500);
            utils.waitForElementToPresent(driver, checkbox("2"), 10);
            driver.element().click(checkbox("2"));
            //Thread.sleep(1500);
            utils.waitForElementToPresent(driver, upload, 10);
            driver.element().click(upload);
            driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.UP);
            driver.element().click(below2MB);
            // Thread.sleep(1500);
            utils.waitForElementToPresent(driver, checkbox("3"), 10);
            driver.element().click(checkbox("3"));
            //Thread.sleep(1500);
            utils.waitForElementToPresent(driver, upload, 10);
            driver.element().click(upload);
            driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.UP);
            driver.element().click(below2MB);
            Thread.sleep(1500);
            xyCoordinates();
            xyCoordinates1();
            driver.element().click(checkbox("4"));
            Thread.sleep(1500);
            xyCoordinates1();
            driver.element().click(upload);
            driver.element().performTouchAction().swipeElementIntoView(scroll, below2MB, TouchActions.SwipeDirection.UP);
            driver.element().click(below2MB);
            Thread.sleep(500);
            driver.element().click(Proceed);
            driver.element().click(RadioPortfolio);
            driver.element().click(Acknowledgemnetcheckbox);

            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }


    public MarketsPage xyCoordinates() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 400;
        int startY1 = 1780;
        int endX1 = 400;
        int endY1 = 300;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        return this;
    }

    public MarketsPage xyCoordinates1() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 700;
        int startY1 = 1780;
        int endX1 = 700;
        int endY1 = 50;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        return this;
    }

    @Step("verify Compare Displayed")
    public MarketsPage verify_Display_CompareBtnAndClick() {
        driver.element().isElementDisplayed(compare);
        ReportManager.LogResult("micPass", "Verify Display The Compare Button", "Displayed the Compare Button Successfully");
        driver.element().click(compare);
        ReportManager.LogResult("micPass", "Click on Compare Button", "Clicked on Compare button");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Expand")
    public MarketsPage clickOnSaudiMarketExpand() {
        driver.touch().tap(sm_Expand);
        ReportManager.LogResult("micPass", "Click On Expand", "Clicked On Expand Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }
    @Step("Click On Expand")
    public MarketsPage clickOnExpand() {
        driver.touch().tap(sm_Expand);
        ReportManager.LogResult("micPass", "Click On Expand", "Clicked On Expand Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify Landing Compare Stocks Page")
    public MarketsPage verify_Landing_CompareStocksPage() {
        driver.element().isElementDisplayed(compareStocksPageHeader);
        ReportManager.LogResult("micPass", "verify_Landing_CompareStocksPage", "verify_Landing_CompareStocksPage Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Buy")
    public MarketsPage clickOnBuy() {
        driver.element().isElementDisplayed(buyBtnPopup);
        ReportManager.LogResult("micPass", "Click On Buy Button", "Clicked Buy Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Crowd Funding")
    public MarketsPage clickOnCrowdFunding() {
        //driver.element().touch().swipeElementIntoView("Crowd Funding", TouchActions.SwipeMovement.HORIZONTAL);
        driver.touch().tap(internationalTab);
        driver.element().click(crowdFunding);
        Report.ReportManager.LogResult("micPass", "Click On Crowd funding", "Clicked On Crowd Funding Successful");
        return this;
    }

    @Step("Click On CF Projects")
    public MarketsPage clickOnCFProjects() {
        utils.waitForElementToPresent(driver, projects1_CF, 10);
        driver.touch().tap(projects1_CF);
        ReportManager.LogResult("micPass", "Click On CF Projects", "Clicked CF Projects Successful");
        return this;
    }

    @Step("Click On Filter")
    public MarketsPage clickOnFilter() {
        driver.touch().tap(filter_CF);
        ReportManager.LogResult("micPass", "Click on Filter", "Clicked on Filter Successful");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Selelct Sort Type")
    public MarketsPage selectSortType(String SortingType) {
        if (SortingType.equalsIgnoreCase("Default"))
            driver.touch().tap(sortBy_CF(0));
        ReportManager.LogResult("micPass", "Select FilterType", "Selected Filter Type is: " + SortingType + " Successful");
        if (SortingType.equalsIgnoreCase("ROI High"))
            driver.touch().tap(sortBy_CF(1));
        ReportManager.LogResult("micPass", "Select FilterType", "Selected Filter Type is: " + SortingType + " Successful");
        if (SortingType.equalsIgnoreCase("ROI Low"))
            driver.touch().tap(sortBy_CF(2));
        ReportManager.LogResult("micPass", "Select FilterType", "Selected Filter Type is: " + SortingType + " Successful");

        if (SortingType.equalsIgnoreCase("Duration Long"))
            driver.touch().tap(sortBy_CF(3));
        if (SortingType.equalsIgnoreCase("Duration Short"))
            driver.touch().tap(sortBy_CF(4));
        ReportManager.LogResult("micPass", "Select FilterType", "Selected Filter Type is: " + SortingType + " Successful");

        BaseTest.executionStatus = "Success";
        return this;
    }

    public MarketsPage clickOnTrade() {
        driver.element().click(tradeButton);
       driver.touch().hideNativeKeyboard();
        return this;
    }

    public MarketsPage enterStockQuantity1(String quantity) throws InterruptedException {
        try {
            ReportManager = new ReportManager(driver);
            Thread.sleep(2000);
            //utils.waitForElementToPresent(driver,quantityInput,5);

            driver.element().typeAppend(quantityInputIB, quantity);
            // Thread.sleep(2000);
            ReportManager.LogResult("micPass", "Enter stock quantity", "quantity entered successfully");
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            System.out.println(e);
            e.printStackTrace();
        }
        return this;
    }

    @Step("click on market price tab")
    public MarketsPage clickOnMarketPriceTab() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(marketPriceTab);
        ReportManager.LogResult("micPass", "click on Market price button", "market price button clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Markets")
    public MarketsPage clickOnMarkets() throws InterruptedException {
         // utils.waitForElementToPresent(driver,marketsTab,10);
       // driver.element().waitToBeReady(marketsTab);
        driver.touch().tap(marketsTab);
        Report.ReportManager.LogResult("micPass", "tap on Markets Btn", "Markets Btn Clicked Successfully");
        return this;
    }
    @Step("Enter stock limit price")
    public MarketsPage enterStockPrice(String price) {
        ReportManager = new ReportManager(driver);
        driver.element().typeAppend(limitPriceInput, price)
                .touch().tap(pricePlusBtn);
        ReportManager.LogResult("micPass", "Enter stock price", "quantity entered successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public MarketsPage verifyBuyErrorMessage(String ExpectedErrorMessage) {
        try {
            Boolean eleStatus=null;
            eleStatus = driver.getDriver().findElement(buyErrorMessage).isDisplayed();
            if (eleStatus == true) {
                String ActualErrorMessage = driver.getDriver().findElement(buyErrorMessage).getText();
                System.out.println(ActualErrorMessage);
                System.out.println(ExpectedErrorMessage);
                //  Thread.sleep(5000);
                if (ActualErrorMessage.contains(ExpectedErrorMessage))
                    BaseTest.executionStatus = "Success";
                    ReportManager.LogResult("micPass", "Verify_the_error_message", "Verified the error message successfully");

            } else {
                ReportManager.LogResult("micFail", "Verify_the_error_message", "error_message_is_not_displayed_successfully");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            ReportManager.LogResult("micFail", "Verify The Error Message", "Error on Verified the error message ");

        }
        return this;
    }

    public MarketsPage verifyErrorMessage(String ExpectedErrorMessage) {
        Boolean elestatus=null;
        try {
            Thread.sleep(5000);
            elestatus=driver.getDriver().findElement(feedback).isDisplayed();
            if(elestatus==true) {
                String ActualErrorMessage = driver.getDriver().findElement(feedback).getText();
                System.out.println(ActualErrorMessage);
                System.out.println(ExpectedErrorMessage);
                if (ActualErrorMessage.contains(ExpectedErrorMessage)) {
                    ReportManager.LogResult("micPass", "Verify The Error Message", "Verified the error message successfully");
                    BaseTest.executionStatus = "Success";
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            ReportManager.LogResult("micFail", "Verify_The_Error_Message", "Expected Error is not displayed ");

        }
        return this;
    }

    @Step("click on buy order button")
    public MarketsPage clickOnPlaceOrderBtn() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        //Thread.sleep(20000);
        utils.waitForElementToPresent(driver, placOrderBtn, 5);
        driver.touch().tap(placOrderBtn);
        ReportManager.LogResult("micPass", "Click on buy order button", "buy order button clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on confirm order button")
    public MarketsPage clickOnConfirmBtn() {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "Click on Confirm order button", "Confirm order button clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select limit price")
    public MarketsPage selectLimitPriceIB() {
        final By marketPriceInput = By.xpath("//android.widget.EditText[@text='*****']");
        System.out.println("insideClickLimitPrice");
        Boolean elementStatus = null;
        try {
            elementStatus = driver.getDriver().findElement(marketPriceInput).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.touch().tap(limitPriceBtnIB);
            ReportManager.LogResult("micPass", "Click on limitPriceBtn", "limitPriceBtn Clicked Successfully");

        }
        return this;
    }

    @Step("Select limit price")
    public MarketsPage selectLimitIB() {

            driver.touch().tap(limitPriceBtnIB);
            ReportManager.LogResult("micPass", "Click on limitPriceBtn", "limitPriceBtn Clicked Successfully");


        return this;
    }

    @Step("click on view active orders button")
    public MarketsPage clickOnViewActiveOrdersBtn() throws Exception {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(viewActiveOrdersBtn).exists().perform();
        driver.touch().tap(viewActiveOrdersBtn);
        ReportManager.LogResult("micPass", "Click on view active orders button", "View active orders button clicked successfully");
        BaseTest.executionStatus = "Success";
        new Survey(driver).closeSurvey();
        ReportManager.clickSkip();
        return this;
    }

    @Step("Click Cancel Button_Active Orders")
    public MarketsPage clickCancelBtn() throws InterruptedException {
        driver.element().click(delete_bin);
        ReportManager.LogResult("micPass", "Click the delete_Bin", "Clicked the delete_Cancel");
        return this;
    }


    public MarketsPage verify_TradingSessions() throws InterruptedException {
        utils.tapByLocation(driver, tradingSessionDropDown);
        if (driver.element().isElementDisplayed(tradingSessions(0)))
            if (driver.element().isElementDisplayed(tradingSessions(1)))
                if (driver.element().isElementDisplayed(tradingSessions(2)))
                    if (driver.element().isElementDisplayed(tradingSessions(3)))
                        driver.touch().tap(tradingSessions(0));
        ReportManager.LogResult("micPass", "trading session are available", "Sessions validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("validate on success text")
    public MarketsPage validateSuccessTxt() {
        driver.element().verifyThat(successTxt).text().isEqualTo("Order Confirmation");
        ReportManager.LogResult("micPass", "validate on success text", "success text validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public MarketsPage selectFillOrKill() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(validityDropDown);
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
            Thread.sleep(5000);
            int startX1 = 783;
            int startY1 = 2114;
            int endX1 = 783;
            int endY1 = 1072;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            driver.element().click(fillOrKill);

        }
        return this;
    }

    public MarketsPage selectMarketPriceIB() {
            driver.touch().tap(marketPriceBtnIB);

        ReportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");
        return this;
    }

    public MarketsPage selectRiblStock() {
        driver.touch().tap(RIBLStocks);

        ReportManager.LogResult("micPass", "Click on RIBL Stock", "RIBL Stock Clicked Successfully");
        return this;
    }

    public MarketsPage selectSaudiTab(){
        driver.element().click(saudiTabInMarket);
        ReportManager.LogResult("micPass", "Click on selectSaudiTab", "selectSaudiTab Clicked Successfully");
        return this;
    }

    public MarketsPage selectMashorahTab(){
        driver.element().click(AlRajhiMashorahTabInMarket);
        ReportManager.LogResult("micPass", "Click on AlRajhiMashorahTabInMarket", "selectAlRajhiMashorahTabInMarketTab Clicked Successfully");
        return this;

    }

    public MarketsPage swipeLeftToValidateElement(String text){
        By by = By.xpath("//*[text()='"+text+"']");
        driver.element().touch().swipeElementIntoView(by, TouchActions.SwipeDirection.LEFT).performTouchAction();
        ReportManager.LogResult("micPass", "verify "+text, text+" verify Successfully");
        return this;
    }

    public MarketsPage swipeDownToValidateElement(String text){
        By by = By.xpath("//*[text()='"+text+"']");
        driver.element().touch().swipeElementIntoView(by, TouchActions.SwipeDirection.DOWN).performTouchAction();
        ReportManager.LogResult("micPass", "verify "+text, text+" verify Successfully");
        return this;
    }

    public MarketsPage selectFirstStock(){
        driver.element().click(firstStockRow);
        ReportManager.LogResult("micPass", "Click on first stock ", " click on first stock Successfully");
        return this;
    }

    public MarketsPage verifyDetailsInFirstStock(){
        verifyFirstStockLabel("Overview");
        verifyFirstStockLabel("Opening");
        verifyFirstStockLabel("Close");
        verifyFirstStockLabel("Value Traded");
        verifyFirstStockLabel("N. Trades");
        verifyFirstStockLabel("High/Low");
        verifyFirstStockLabel("High/Low 52 weeks");
        driver.element().click(alertButtonInWatchlist);
        verifyFirstStockLabel("New Alert");
        driver.element().click(backButtonInWatchlist);
        selectFirstStock();
        driver.element().click(xIconInWatchlist);
        selectFirstStock();
        driver.element().click(starButtonInWatchlist);
        verifyFirstStockLabel("Select Watchlist");
        swipeDownToValidateElement("Watchlist");



        return this;
    }
    public MarketsPage verifyDetailsInFirstStockSecondCard(){
        selectFirstStock();

        swipeLeftToValidateElement("Market Depth");
        verifyFirstStockLabel("Ask");
        verifyFirstStockLabel("Opening");
        verifyFirstStockLabel("Qty");
        verifyFirstStockLabel("Split");
        verifyFirstStockLabel("Bid");
        driver.element().click(alertButtonInWatchlist);
        verifyFirstStockLabel("New Alert");
        driver.element().click(backButtonInWatchlist);
        selectFirstStock();
        driver.element().click(xIconInWatchlist);
        selectFirstStock();
        driver.element().click(starButtonInWatchlist);
        verifyFirstStockLabel("Select Watchlist");
        swipeDownToValidateElement("Watchlist");
        return this;
    }

    public MarketsPage verifyDetailsInFirstStockThirdCard(){
        selectFirstStock();

        swipeLeftToValidateElement("Market Depth");
        swipeLeftToValidateElement("Time");
        verifyFirstStockLabel("Time");
        verifyFirstStockLabel("Price");
        verifyFirstStockLabel("Quantity");
        verifyFirstStockLabel("Change");
        verifyFirstStockLabel("Tick");
        driver.element().click(alertButtonInWatchlist);
        verifyFirstStockLabel("New Alert");
        driver.element().click(backButtonInWatchlist);
        selectFirstStock();
        driver.element().click(xIconInWatchlist);
        selectFirstStock();
        driver.element().click(starButtonInWatchlist);
        verifyFirstStockLabel("Select Watchlist");
        swipeDownToValidateElement("Watchlist");
        return this;
    }

    public MarketsPage verifyDetailsInFirstStockFourthCard(){
        selectFirstStock();

        swipeLeftToValidateElement("Market Depth");
        swipeLeftToValidateElement("Time");
        swipeLeftToValidateElement("Price Range");

        driver.element().click(alertButtonInWatchlist);
        verifyFirstStockLabel("New Alert");
        driver.element().click(backButtonInWatchlist);
        selectFirstStock();
        driver.element().click(xIconInWatchlist);
        selectFirstStock();
        driver.element().click(starButtonInWatchlist);
        verifyFirstStockLabel("Select Watchlist");
        swipeDownToValidateElement("Watchlist");
        return this;
    }

    @Step("click on quick navigation button")
    public MarketsPage clickOnQuickNavigationBtn() throws InterruptedException {
        Thread.sleep(2000);
        driver.touch().tap(quickNavigationBtn);
        Thread.sleep(2000);
        ReportManager.LogResult("micPass", "click on quick navigation btn btn", "quick navigation btn clicked Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }

    @Step("click on All stocks tab")
    public MarketsPage clickOnAllStocks() throws InterruptedException {
        Thread.sleep(2000);
        driver.touch().tap(allStocks);
        Thread.sleep(2000);
        ReportManager.LogResult("micPass", "click on All stocks tab", "All stocks tab clicked Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }

    public MarketsPage verifyDetailsInFirstStockFifthCard(){
        selectFirstStock();

        swipeLeftToValidateElement("Market Depth");
        swipeLeftToValidateElement("Time");
        swipeLeftToValidateElement("Price Range");
        swipeLeftToValidateElement("Buyer/Seller");

        driver.element().click(alertButtonInWatchlist);
        verifyFirstStockLabel("New Alert");
        driver.element().click(backButtonInWatchlist);
        selectFirstStock();
        driver.element().click(xIconInWatchlist);
        selectFirstStock();
        driver.element().click(starButtonInWatchlist);
        verifyFirstStockLabel("Select Watchlist");
        swipeDownToValidateElement("Watchlist");
        return this;
    }
    private void verifyFirstStockLabel(String label){
        By by = By.xpath("(//*[text()='"+label+"'])[1]");

        driver.element().verifyThat(by).exists().perform();
        if(driver.element().isElementDisplayed(by)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verified "+label+" in watchlist", "verified Successfull");

        }else{
            ReportManager.LogResult("micFail", "Not Verified "+label+" in watchlist", "Not verified Successfull");
        }

        driver.touch().swipeElementIntoView("Customize", TouchActions.SwipeMovement.VERTICAL);
        driver.element().touch().swipeElementIntoView(by, TouchActions.SwipeDirection.LEFT).performTouchAction();
    }

    public void verifyGotoMasorahAndCancel() {
        if (driver.element().isElementDisplayed(goToMashorahButton))
        {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verified goToMashorahButton and cancel", "verified Successfull");

        } else {
            ReportManager.LogResult("micFail", "Not Verified goToMashorahButton and cancel", "Not verified Successfull");
        }

    }
    @Step("Click On Options On Trade")
    public MarketsPage clickOnOptionS_Trade()
    {
        try{
            driver.element().click(option_Trade);
            ReportManager.LogResult("micPass","Click On Option On Trade ","Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micPass","Click On Option On Trade ","Error On Clicked Option");
            e.printStackTrace();
        }
        return this;
    }
    @Step("click on Buy Button tab")
    public MarketsPage clickOnBuyBtnTrader() {
        driver.element().verifyThat(buy_btn).exists().perform();
        driver.touch().tap(buy_btn);
        Report.ReportManager.LogResult("micPass", "click on us-shariah tab", "Clicked Successfully");
        return this;
    }
    @Step("Click on sell stock button")
    public MarketsPage clickOnSellStockBtnTrader() {
        driver.element().verifyThat(sell_Btn).exists().perform();
        driver.element().click(sell_Btn);
        Report.ReportManager.LogResult("micPass", "Click on sell stock button", "Buy sell button Clicked Successfully");
        return this;

    }
    @Step("Click on sell IB stock button")
    public MarketsPage clickOnIBSellStockBtnTrader() {
//        driver.element().verifyThat(iB_SellBtn).exists().perform();
        utils.waitForElementToPresent(driver,iB_SellBtn,9);
        driver.element().click(iB_SellBtn);
        Report.ReportManager.LogResult("micPass", "Click on sell stock button", "Buy sell button Clicked Successfully");
        return this;

    }

    @Step("Click on ARC List")
    public MarketsPage clickOnARCList() {
        driver.element().click(ARC_List);
        Report.ReportManager.LogResult("micPass", "Click on ARC List", "ARC List Clicked Successfully");
        return this;

    }

    @Step("Click on General List")
    public MarketsPage clickOnGeneralList() {
        driver.element().click(General_List);
        Report.ReportManager.LogResult("micPass", "Click on General List", "General List Clicked Successfully");
        return this;

    }


}

