package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;

import org.openqa.selenium.By;

public class MarketsPage {

    private final SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public MarketsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_input");
//    private final By searchIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_search_close");
    private final By searchIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_search");
    private final By searchIconTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    //private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By selectBuy = AppiumBy.accessibilityId("com.alrajhicapital:id/overview_action_1");
    private final By searchBarIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By searchBarTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By buyBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By buyBtnPopup = AppiumBy.accessibilityId("com.alrajhicapital:id/overview_action_1");
    private final By ask = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_detail_buy_stock_button");
    private final By bid = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_detail_sell_stock_button");
    //    private final By tempBuyBtn = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[6]");
    private final By buyInternationalBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[5]");
    private final By sellInternationalBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[4]");
    private final By stockExpandIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_stocks_control_1");
    private final By tradeLB_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_stocks_control_button_4");
    private final By tradeIB_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_stocks_control_button_2");
    private final By optionBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_stocks_control_button_2");
    private final By sellBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_detail_sell_stock_button");
    private final By buy_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_detail_buy_stock_button");
    private final By sell_buy_Toggle = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_sell_buy_press");
    private final By buy_Toggle = By.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/pressable_item' and @label='Buy stocks']");
    //    private final By firstStockSearch = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/stock_row_press0\"])");
    private final By firstStockSearch = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_row_press1");
    private final By firstStockSearchTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/trader_mode_stock_0");
    private final By firstStockSearch_txtTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/ticker_text_0");
    private final By searchstockTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/search_item_0");
    private final By smartInvestTab = AppiumBy.accessibilityId("com.alrajhicapital:id/if_markets_Smart");
    private final By inverstFundTab = AppiumBy.accessibilityId("com.alrajhicapital:id/if_markets_Investment Funds");
    private final By stocksViewMore_LBtraderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/stocks");
    private final By stocksViewMore_IBtraderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_stocks_internationalpress");
    private final By firstFundCheck = AppiumBy.accessibilityId("com.alrajhicapital:id/if_funds_product_fund_0");
    final By stockDetailsLocal(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_stocks_control_" + index);
    }

    final By crowdFundProduct(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/cf_funds_product_fund_" + index);
    }

    final By stockDetails(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/international_control_" + index);
    }

    private By searchResult(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/stock_row_press" + index);
    }

    //    private By searchResultIOS(String index) {
//        return AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/stock_row_press" + index + "\"])[1]");
//    }
    private By searchResultIOS(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/stock_row_press" + index);
    }

    private By funds(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_funds_product_fund_" + index);
    }

    private static final By sukukTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_3");
    private static final By skipBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    private static final By fundCard = AppiumBy.accessibilityId("com.alrajhicapital:id/swiper_swipeable_item_0");
    private static final By watchlistTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_0");
    private static final By internationalFavTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_1");
    private static final By saudiMarketTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
    private static final By SIBC_Stock = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_row_press3");
    private final By fundsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_2");
    private final By investmentFundsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_2");
    private final By internationalTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_3");
    private final By crowdFundTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_4");
    private final By dealsize = AppiumBy.accessibilityId("com.alrajhicapital:id/cf_funds_product_fund_0_deal_size_title");
    private final By dubaiTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_5");
    private final By aboDhabiTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_6");
    // private static final By saudi_AllStocksTab = AppiumBy.accessibilityId("com.alrajhicapital:id/all_stocks");
    private static final By saudi_AllStocksTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_0");
    //    private static final By saudi_TasiTab = AppiumBy.accessibilityId("com.alrajhicapital:id/tasi");
    private static final By saudi_TasiTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_1");
    private final By US_Shariah = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_1");
    //    private static final By saudi_NomucTab = AppiumBy.accessibilityId("com.alrajhicapital:id/Nomu");
    private static final By saudi_NomucTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_3");
    private static final By invest_AllfundsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_0");
    // private static final By invest_AllfundsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/all_funds");
    private final By IBRefresh = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_portfolio_connection_bar_refresh_now");
    private final By investBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/invest_button");
    private final By clearSearchIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_clear_icon");
    private final By compareFunds_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");
    private final By searchIcon_Trader = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By plus_quants = AppiumBy.accessibilityId("com.alrajhicapital:id/plus_quantity");
    private final By all_stocks = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
    /// actions ///

    @Step("click on us-shariah tab")
    public MarketsPage clickOnUsShariahTab() {
        driver.touch().tap(US_Shariah);
        Report.ReportManager.LogResult("micPass", "click on us-shariah tab", "Clicked Successfully");
        return this;
    }
    @Step("click on us-shariah tab")
    public MarketsPage clickOnBuyBtnTrader() {
        driver.element().verifyThat(buy_btn).exists().perform();
        driver.touch().tap(buy_btn);
        Report.ReportManager.LogResult("micPass", "click on us-shariah tab", "Clicked Successfully");
        return this;
    }

    @Step("click on plus button")
    public MarketsPage clickOnplusquantsBtn() {
        driver.element().verifyThat(plus_quants).exists().perform();
        driver.touch().tap(plus_quants);
        Report.ReportManager.LogResult("micPass", "click on us-shariah tab", "Clicked Successfully");
        return this;
    }

    @Step("click on stocks view more button")
    public MarketsPage clickOnIBStocksViewMoreBtn() {
        driver.element().verifyThat(stocksViewMore_IBtraderBtn).exists().perform();
        driver.element().click(stocksViewMore_IBtraderBtn);
        Report.ReportManager.LogResult("micPass", "click on stocks view more button", "Clicked Successfully");
        return this;
    }
    @Step("click on stocks view more button")
    public MarketsPage clickOnLBStocksViewMoreBtn() {
        driver.element().verifyThat(stocksViewMore_LBtraderBtn).exists().perform();
        driver.element().click(stocksViewMore_LBtraderBtn);
        Report.ReportManager.LogResult("micPass", "click on stocks view more button", "Clicked Successfully");
        return this;
    }
    @Step("click on sukuk button")
    public MarketsPage clickOnCrowdFundTab() {
        driver.touch().tap(crowdFundTab);
        Report.ReportManager.LogResult("micPass", "Tap on smart invest tab", "tap Clicked Successfully");
        return this;
    }

    @Step("click on crowd fund product")
    public MarketsPage clickOnCrowdFundProduct(int index) throws InterruptedException {
        //driver.element().verifyThat(crowdFundProduct(index)).exists().perform();
        //driver.touch().tap(crowdFundProduct(index));
        utils.tapByLocation(driver,dealsize);
        Report.ReportManager.LogResult("micPass", "click on crowd fund product", "Clicked Successfully");
        return this;
    }

    @Step("click on sukuk button")
    public MarketsPage clickOnSmartInvestTab() {
        driver.verifyThat().element(inverstFundTab).exists();
        driver.touch().tap(inverstFundTab);
        driver.verifyThat().element(smartInvestTab).exists();
        driver.touch().tap(smartInvestTab);
        Report.ReportManager.LogResult("micPass", "Tap on smart invest tab", "tap Clicked Successfully");
        return this;
    }

    @Step("click on sukuk button")
    public MarketsPage clickOnInvestFundTab() {
        driver.verifyThat().element(inverstFundTab).exists();
        driver.touch().tap(inverstFundTab);
        Report.ReportManager.LogResult("micPass", "Tap on smart invest tab", "tap Clicked Successfully");
        return this;
    }

    @Step("Click on First Fund Check")
    public MarketsPage chooseFirstFundCheck() {
        driver.element().verifyThat(firstFundCheck).exists();
        driver.touch().tap(firstFundCheck);
        ReportManager.LogResult("micPass", "check terms and conditions", "check terms and conditions Clicked Successfully");

        return this;
    }

    @Step("Click on Expand button")
    public MarketsPage clickOnExpandIcon() {
        driver.element().verifyThat(stockExpandIcon).exists().perform();
        driver.touch().tap(stockExpandIcon);
        Report.ReportManager.LogResult("micPass", "Click on Expand button", "Clicked Successfully");
        return this;
    }

    @Step("click on sukuk button")
    public MarketsPage clickOnSukukBtn() {
        driver.touch().tap(sukukTab);
        Report.ReportManager.LogResult("micPass", "Tap on sukuk button", "sukuk button Clicked Successfully");
        return this;
    }

    @Step("clear search icon")
    public MarketsPage clearSearchInput() {
        driver.touch().tap(clearSearchIcon);
        Report.ReportManager.LogResult("micPass", "clear search icon", "input cleared Successfully");
        return this;
    }

    @Step("verify on product customization")
    public MarketsPage verifyProductCustom() {
        driver.element().verifyThat(investmentFundsTab).doesNotExist().perform();
        driver.element().verifyThat(internationalTab).doesNotExist().perform();
        Report.ReportManager.LogResult("micPass", "clear search icon", "input cleared Successfully");
        return this;
    }

    @Step("click on invest button")
    public MarketsPage clickOnInvestBtn() {
        utils.waitForElementToPresent(driver,investBtn,10);
        driver.verifyThat().element(investBtn).exists();
        driver.touch().tap(investBtn);
        Report.ReportManager.LogResult("micPass", "click on invest button", "button Clicked Successfully");
        return this;
    }

    @Step("click on investment funds tab")
    public MarketsPage clickOnInvestmentFundsTab() {
        driver.touch().tap(investmentFundsTab);
        Report.ReportManager.LogResult("micPass", "Tap on investment funds tab", "tab Clicked Successfully");
        return this;
    }

    @Step("click on Trade button")
    public MarketsPage clickOnTradeBtn(String MarketType) throws InterruptedException {
        if (MarketType.equalsIgnoreCase("LB")) {
            driver.element().verifyThat(tradeLB_BTN).exists().perform();
            utils.tapByLocation(driver, tradeLB_BTN);
        } else if (MarketType.equalsIgnoreCase("IB")) {
            driver.element().verifyThat(tradeIB_BTN).exists().perform();
            utils.tapByLocation(driver, tradeIB_BTN);
        } else System.out.println("Wrong Market Type");
        Report.ReportManager.LogResult("micPass", "Tap on Trade button", "Trade button Clicked Successfully");
        return this;
    }

    @Step("click on sell button")
    public MarketsPage clickOnSellBtn() throws InterruptedException {
        clickOnTradeBtn("LB");
        utils.waitForElementToPresent(driver,sell_buy_Toggle,6);
        driver.element().click(sell_buy_Toggle);
        driver.element().click(sell_buy_Toggle);
        Report.ReportManager.LogResult("micPass", "Tap on Sell button", "sell button Clicked Successfully");
        return this;
    }

    @Step("click on sell button")
    public MarketsPage clickOnSell() throws InterruptedException {
        clickOnTradeBtn("LB");
        utils.waitForElementToPresent(driver,sell_buy_Toggle,6);
        driver.element().click(sell_buy_Toggle);
        Report.ReportManager.LogResult("micPass", "Tap on Sell button", "sell button Clicked Successfully");
        return this;
    }

    @Step("click on Buy button")
    public MarketsPage clickOnBuyBtn() throws InterruptedException {
        clickOnTradeBtn("LB");
        Report.ReportManager.LogResult("micPass", "Tap on Buy button", "Buy button Clicked Successfully");
        return this;
    }

    @Step("click on investment fund")
    public MarketsPage clickOnFundCard(String index) {
        driver.element().verifyThat(funds(index)).exists().perform();
        driver.touch().tap(funds(index));
        Report.ReportManager.LogResult("micPass", "Tap on fund card", "fund fund Clicked Successfully");
        return this;
    }

    @Step("Verify that the user now is on the comparing screen")
    public MarketsPage validateCompareFunds() {
        driver.element().verifyThat(compareFunds_TXT).text().contains("Compare Fund");
        Report.ReportManager.LogResult("micPass", "Verify that the user now is on the comparing screen", "User now is lands on Compare scr Successfully");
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

    @Step("click on NOMUC market tab")
    public MarketsPage clickOnNomucTab() {
        driver.element().verifyThat(saudi_NomucTab);
        driver.touch().tap(saudi_NomucTab);
        Report.ReportManager.LogResult("micPass", "click on NOMUC market tab", "clicked Successfully");
        return this;
    }

    @Step("verify on saudi market stocks")
    public MarketsPage verifyOnSaudiMarketStocks() {
        driver.verifyThat().element(searchResult("1")).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on saudi market stocks", "Saudi Market stocks verified Successfully");
        return this;
    }

    @Step("verify on international stocks")
    public MarketsPage verifyOnInternationalStocks() {
        driver.verifyThat().element(searchResult("1")).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on IB stocks", "stocks verified Successfully");
        return this;
    }

    @Step("verify on watchlist tab")
    public MarketsPage verifyOnWatchlistTab() {
        driver.verifyThat().element(watchlistTab).exists().perform();
        //driver.verifyThat().element(internationalFavTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on watchlist Tab", "watchlist tab verified Successfully");
        return this;
    }

    @Step("verify on investment tab")
    public MarketsPage verifyOnInvestmentTab() {
        driver.verifyThat().element(invest_AllfundsTab).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on investmentfunds Tab", "investment tab verified Successfully");
        return this;
    }

    @Step("verify on investment funds")
    public MarketsPage verifyOnInvestmentFunds() {
        driver.verifyThat().element(funds("0")).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on investmentfunds funds", "investment tab verified Successfully");
        return this;
    }

    @Step("Select Saudi Market Tab")
    public MarketsPage clickOnSaudiTab() {
        driver.touch().tap(saudiMarketTab);
        Report.ReportManager.LogResult("micPass", "Tap on Saudi Market Tab", "Saudi Market Tab Clicked Successfully");
        return this;
    }

    @Step("Select SIBC Stock")
    public MarketsPage selectSIBCStock() {
        driver.touch().tap(SIBC_Stock);
        Report.ReportManager.LogResult("micPass", "Tap on  SIBC Stock", " SIBC Stock Clicked Successfully");
        return this;
    }

//    @Step("Clock on Sell btn")
//    public MarketsPage clickOnSellBtn() {
//        driver.touch().tap(SIBC_Stock);
//        Report.ReportManager.LogResult("micPass", "Tap on Sell", "Sell Clicked Successfully");
//        return this;
//    }


    @Step("Select Investment funds Tab")
    public MarketsPage clickOnInvestTab() {
        driver.touch().tap(fundsTab);
        Report.ReportManager.LogResult("micPass", "Tap on Investment funds Tab", "Investment Funds Tab Clicked Successfully");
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
            Thread.sleep(3000);
            Report.ReportManager.LogResult("micPass", "click on back button", "back btn clicked Successfully");

        }
        return this;
    }

    @Step("Select watchlistTab")
    public MarketsPage clickOnWatchlistTab() {
        driver.touch().tap(watchlistTab);
        Report.ReportManager.LogResult("micPass", "Tap on Watchlist Tab", "Watchlist Tab Clicked Successfully");
        return this;
    }

    @Step("Search and select Stock")
    public MarketsPage searchAndClickOnStock(String symbol) throws InterruptedException {
        driver.verifyThat().element(all_stocks).exists();
        driver.element().click(all_stocks);
        utils.tapOnElement(driver, clearSearchIcon, 0);
        Report.ReportManager.LogResult("micPass", "clear search input", "cleared Successfully");
        if (!utils.waitForElementToPresentBoolean(driver,searchBarIOS,3)) {
            utils.tapOnElement(driver, searchIcon, 0);
        } else {
            System.out.println("Search Bar Exist");
        }
        driver.element().click(searchBarIOS).typeAppend(searchBarIOS, symbol)
                .touch().tap(firstStockSearch).tap(firstStockSearch);
        Report.ReportManager.LogResult("micPass", "search and click on stock", "clicked Successfully");
        return this;
    }
    @Step("Search and select Stock")
    public MarketsPage searchAndClickOnStockTrader(String symbol) throws InterruptedException {
        utils.tapOnElement(driver, clearSearchIcon, 0);
        Report.ReportManager.LogResult("micPass", "clear search input", "cleared Successfully");
        if (!utils.waitForElementToPresentBoolean(driver,searchBarIOS,3)) {
            utils.tapOnElement(driver, searchIcon_Trader, 0);
        } else {
            System.out.println("Search Bar Exist");
        }
        driver.element().typeAppend(searchBarIOS, symbol).click(firstStockSearchTrader);
        utils.tapOnElement(driver,firstStockSearch_txtTrader,5);
//        .touch().tap(firstStockSearch_txtTrader).tap(firstStockSearch_txtTrader);
        Report.ReportManager.LogResult("micPass", "search and click on stock", "clicked Successfully");
        return this;
    }

    @Step("Search and select Stock")
    public MarketsPage searchAndClickOnStock_Trader(String symbol) throws InterruptedException {
       // utils.tapOnElement(driver, clearSearchIcon, 2);
        Report.ReportManager.LogResult("micPass", "clear search input", "cleared Successfully");
        if (!utils.waitForElementToPresentBoolean(driver,searchBarIOS,3)) {
            utils.tapOnElement(driver, searchIconTrader, 2);
        } else {
            System.out.println("Search Bar Exist");
        }
        driver.element().click(searchBarIOS).typeAppend(searchBarIOS, symbol)
                .touch().tap(searchstockTrader).tap(searchstockTrader);
        Report.ReportManager.LogResult("micPass", "search and click on stock", "clicked Successfully");
        return this;
    }

    @Step("Search and select Stock")
    public MarketsPage searchAndClickOnStock(String symbol, String buyOrSell) throws InterruptedException {
        utils.tapOnElement(driver, clearSearchIcon, 10);
        Report.ReportManager.LogResult("micPass", "clear search input", "cleared Successfully");
        driver.touch().tap(searchIcon);  //
        driver.element().typeAppend(searchBarIOS, symbol)
                .touch().tap(firstStockSearch).tap(firstStockSearch);
        if (buyOrSell.equalsIgnoreCase("buy")) {
            clickOnTradeBtn("LB");
        } else if (buyOrSell.equalsIgnoreCase("sell")) {
            clickOnTradeBtn("LB");

        }
        Report.ReportManager.LogResult("micPass", "search and click on stock", "clicked Successfully");


        return this;
    }

    @Step("select Stock")
    public MarketsPage selectStock(String index) throws InterruptedException {
        utils.tapOnElement(driver, clearSearchIcon, 10);
        driver.element().verifyThat(searchResult(index)).exists().perform();
        driver.touch().tap(searchResult(index));
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }

    @Step("select Stock")
    public MarketsPage clickOnStock(String index) throws InterruptedException {
        driver.element().verifyThat(searchResult(index)).exists().perform();
        driver.touch().tap(searchResult(index));
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }

    @Step("click on Stock details")
    public MarketsPage clickOnIbStockDetails(String index) throws InterruptedException {
        driver.element().verifyThat(stockDetails(index));
        driver.touch().tap(stockDetails(index));
        Report.ReportManager.LogResult("micPass", "click on Stock details", "clicked Successfully");
        return this;
    }

    @Step("click on Stock details")
    public MarketsPage clickOnSaudiStockDetails(String index) throws InterruptedException {
        driver.element().verifyThat(stockDetailsLocal(index)).exists().perform();
        driver.touch().tap(stockDetailsLocal(index));
        Report.ReportManager.LogResult("micPass", "click on Stock details", "clicked Successfully");
        return this;
    }

    @Step("Click on Buy stock button")
    public MarketsPage clickOnBuyStockBtn() throws InterruptedException {
        clickOnTradeBtn("LB");
        Report.ReportManager.LogResult("micPass", "Click on Buy stock button", "Buy Stock button Clicked Successfully");
        return this;
    }

    @Step("Click on sell stock button")
    public MarketsPage clickOnSellStockBtn() {
        driver.element().verifyThat(sellBtn).exists().perform();
        driver.element().click(sellBtn);
        Report.ReportManager.LogResult("micPass", "Click on sell stock button", "Buy sell button Clicked Successfully");
        return this;

    }

    @Step("Click on Skip button")
    public MarketsPage clickOnSkipBtn() {
        driver.touch().tap(skipBtn);
        Report.ReportManager.LogResult("micPass", "Click on Skip button", "Skip button Clicked Successfully");
        return this;
    }

    @Step("Click on international tab")
    public MarketsPage clickOnInternationalTab() {
        driver.element().click(internationalTab);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("Click on dubai tab")
    public MarketsPage clickOnDubaiSubTab() {
        driver.element().click(dubaiTab);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("Click on international tab")
    public MarketsPage clickOnAboDhabiSubTab() {
        driver.element().click(aboDhabiTab);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("Click on international tab")
    public MarketsPage clickOnInternationalTabIOS() {
        driver.touch().tap(internationalTab);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("Click on Buy button")
    public MarketsPage clickOnBuystockTrader() {
        driver.touch().tap(ask);
        Report.ReportManager.LogResult("micPass", "Click on buyButton", "Buy Button Clicked Successfully");
        return this;
    }

    @Step("Click on Buy button")
    public MarketsPage clickOnBuyOrderIOS() {
        driver.touch().tap(buyBtn);
        Report.ReportManager.LogResult("micPass", "Click on buyButton", "Buy Button Clicked Successfully");
        return this;
    }

    @Step("click on sell button")
    public MarketsPage clickOnBuyTogglTradere() throws InterruptedException {
         clickOnTradeBtn("LB");
        Thread.sleep(3000);
        driver.touch().tap(buy_Toggle).tap(buy_Toggle);
        Report.ReportManager.LogResult("micPass", "Tap on Sell button", "sell button Clicked Successfully");
        return this;
    }



    @Step("Click on Buy international button")
    public MarketsPage clickOnBuyIntBtn() {
        driver.touch().tap(buyInternationalBtn);
        Report.ReportManager.LogResult("micPass", "Click on buy international button", "buy button Clicked Successfully");
        return this;
    }

    @Step("Click on sell international button")
    public MarketsPage clickOnSellIntBtn() {
        driver.touch().tap(sellInternationalBtn);
        Report.ReportManager.LogResult("micPass", "Click on sell international button", "sell button Clicked Successfully");
        return this;
    }

    public MarketsPage clickSellBuyToggle() throws InterruptedException {
        Thread.sleep(5000);
        driver.element().click(sell_buy_Toggle);
        Report.ReportManager.LogResult("micPass", "Click on sell ", "sell button Clicked Successfully");
        return this;
    }

    By allStock = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"All Stocks\"]");
    public MarketsPage clickAllStocks(){
        driver.element().click(allStock);
        Report.ReportManager.LogResult("micPass", "Click on All Stock ", "Clicked Successfully");
        return this;
    }

    public MarketsPage selectFirstStock(String stockName){
        driver.element().click(By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\" and @label=\""+stockName+"\"]"));
        Report.ReportManager.LogResult("micPass", "Select Stock ", "Clicked Successfully");
        return this;
    }

    public MarketsPage clci(String stockName){
        driver.element().click(By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\" and @label=\""+stockName+"\"]"));
        Report.ReportManager.LogResult("micPass", "Select Stock ", "Clicked Successfully");
        return this;
    }

    @Step("click on Trade button")
    public MarketsPage clickOnOptionBtn() throws InterruptedException {
        driver.element().verifyThat(optionBtn).exists().perform();
        utils.tapByLocation(driver, optionBtn);
        Report.ReportManager.LogResult("micPass", "Tap on option button", "Option button Clicked Successfully");
        return this;
    }

    @Step("click on First Stock")
    public MarketsPage clickOnFirstStock() throws InterruptedException {
        driver.element().verifyThat(firstStockSearch).exists().perform();
        driver.element().click(firstStockSearch);
        Report.ReportManager.LogResult("micPass", "Tap on First Stock", "First Stock Clicked Successfully");
        return this;
    }

}
