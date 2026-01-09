package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import net.bytebuddy.pool.TypePool;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Footer {

    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Footer(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ///////////

    private final By tradeHomeBtn = By.id("com.alrajhicapital:id/home_trade_button");
    private final By watchlistHomeBtn = By.id("com.alrajhicapital:id/homepage_tab_3");
    private final By productsHomeBtn = By.id("com.alrajhicapital:id/homepage_tab_4");
    private final By dashboardBtn = By.id("com.alrajhicapital:id/mini_apps_tab_bar_item_0");
    private final By portfolioBtn = By.id("com.alrajhicapital:id/b");
    private final By tradeAmBtn = By.id("com.alrajhicapital:id/if_tab_bar_trade_button");
    private final By tradeSaudiBtn = By.id("com.alrajhicapital:id/sm_tab_bar_trade_button");
    private final By fundsBtn = By.id("com.alrajhicapital:id/mini_apps_tab_bar_item_3");
    private final By saudiOrdersTab = By.id("com.alrajhicapital:id/mini_apps_tab_bar_item_4");
    private final By validate_portfolio_page = By.id("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");
    private final By homeTab = By.id("com.alrajhicapital:id/homepage_tab_0");
    private final By ordersTab = By.id("com.alrajhicapital:id/homepage_tab_3");
    //private final By marketsTab = AppiumBy.id("com.alrajhicapital:id/homepage_tab_3");
    private final By marketsTab = By.id("com.alrajhicapital:id/homepage_tab_1");

    private final By marketsTabIOS = By.id("com.alrajhicapital:id/homepage_tab_3");
   // private final By discoverTab = By.id("com.alrajhicapital:id/homepage_tab_4");

    private final By discoverTab = By.id("com.alrajhicapital:id/homepage_tab_4");
    // private final By tradeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/home_trade_button");
    private final By tradeBtn = By.id("com.alrajhicapital:id/home_trade_button");
    private final By saudhi_Myportfolio = By.id("com.alrajhicapital:id/sm_my_portfolios");
    private final By portfoliosTab = By.id("com.alrajhicapital:id/homepage_tab_2");
    private final By fundTab_Traders = By.id("com.alrajhicapital:id/homepage_tab_1");



    private By tradingMarket(int index) {
        return By.id("com.alrajhicapital:id/trade_button_" + (index));
    }

//    private final By saudiOrdersTab = By.id("com.alrajhicapital:id/sm_basket_screen_basket_item_0");


    ////////// Actions //////////

    @Step("Click on Home")
    public Footer clickOnOrders() throws InterruptedException {
        driver.touch().tap(ordersTab);
      //  Report.ReportManager.clickSkip();
        Report.ReportManager.LogResult("micPass", "tap on orders tab", "orders tab Clicked Successfully");
        BaseTest.executionStatus = "Success";
        utils.MoveToByCoordinates(driver, 553, 1730, 591, 788);
        utils.MoveToByCoordinates(driver, 572, 605, 572, 1470);
       /* new TopBar(driver).selectProductOption("SaudiMarket");
        new TopBar(driver).selectProductOption("all products");*/
        return this;
    }


    @Step("click On markets tab by coordinates")
    public Footer clickOnMarketTab(){
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(329, 2221))
                .perform();
        Report.ReportManager.LogResult("micPass","tap on markets btn", "markets tapped successfully");
        return this;
    }

    @Step("Click on Trade btn")
    public Footer clickOnTradeBtn(String market) throws Exception {
        utils.waitForElementToPresent(driver, tradeBtn, 20);
        driver.touch().tap(tradeBtn);
        Report.ReportManager.clickSkip();
        Report.ReportManager.LogResult("micPass", "tap on footer trade btn", "btn Clicked Successfully");
        switch (market) {
            case "Local": {
                utils.waitForElementToPresent(driver, tradingMarket(0), 10);
                driver.touch().tap(tradingMarket(0));
                Report.ReportManager.LogResult("micPass", "tap on Trade Local btn", "btn Clicked Successfully");
                new MarketsPage(driver).clickOnSaudiTab();
                break;
            }
            case "Funds": {
                utils.waitForElementToPresent(driver, tradingMarket(1), 10);
                driver.touch().tap(tradingMarket(1));
                Report.ReportManager.LogResult("micPass", "tap on Subscribe Funds btn", "btn Clicked Successfully");
                break;
            }
            case "Global": {
                utils.waitForElementToPresent(driver, tradingMarket(2), 10);
                driver.touch().tap(tradingMarket(2));
                Report.ReportManager.LogResult("micPass", "tap on Trade Global btn", "btn Clicked Successfully");
                break;
            }
            case "Robo": {
                utils.waitForElementToPresent(driver, tradingMarket(3), 10);
                driver.touch().tap(tradingMarket(3));
                Report.ReportManager.LogResult("micPass", "tap on Trade Al Rajhi Mashorah btn", "btn Clicked Successfully");
                Report.ReportManager.clickContinue();
                break;
            }
            case "Crowd": {
                utils.waitForElementToPresent(driver, tradingMarket(4), 10);
                driver.touch().tap(tradingMarket(4));
                Report.ReportManager.LogResult("micPass", "tap on Trade Crowd btn", "btn Clicked Successfully");
                break;
            }
            default:
                Report.ReportManager.LogResult("micPass", "tap on footer trade btn", "btn Clicked Successfully");
        }
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("Click on Home")
    public Footer clickOnHome() {
        driver.element().verifyThat(homeTab).exists().perform();
        driver.touch().tap(homeTab);
        Report.ReportManager.LogResult("micPass", "tap on home tab", "home tab Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Markets")
    public Footer clickOnMarkets() throws InterruptedException {
        utils.waitForElementToPresent(driver, marketsTab, 20);
        driver.touch().tap(marketsTab);
       // Report.ReportManager.clickSkip();
        Report.ReportManager.LogResult("micPass", "tap on Markets Btn", "Markets Btn Clicked Successfully");
       //utils.MoveToByCoordinates(driver, 553, 1730, 591, 788);
       // utils.MoveToByCoordinates(driver, 572, 605, 572, 1470);
       /* new TopBar(driver).selectProductOption("SaudiMarket");
        new TopBar(driver).selectProductOption("all products");*/
        return this;

    }

    @Step("Click on Markets")
    public Footer clickOnMarketsIOS() {
        driver.touch().tap(marketsTabIOS);
        Report.ReportManager.LogResult("micPass", "tap on Markets Btn", "Markets Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Discover")
    public Footer clickOnDiscover() throws InterruptedException {
        driver.element().click(discoverTab);
        Report.ReportManager.LogResult("micPass", "tap on Discover Btn", "Discover Btn Clicked Successfully");
        Thread.sleep(1000);
        new ReportManager(driver).clickGotit();
        return this;
    }


    @Step("Click on Saudi Market Orders Tab")
    public Footer clickOnSaudiOrdersTab() {
        driver.touch().tap(saudiOrdersTab);
        ReportManager.LogResult("micPass", "tap on saudi Orders Tab", "saudi Orders Tab Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on trade Saudi Market")
    public Footer clickOnTradeSaudiMarket() {
        driver.touch().tap(tradeSaudiBtn);
        ReportManager.LogResult("micPass", "tap on trade Saudi Btn", "trade Saudi Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on trade Investment Funds")
    public Footer clickOnTradeInvestFunds() {
        driver.touch().tap(tradeAmBtn);
        ReportManager.LogResult("micPass", "tap on trade Am Btn", "trade Am Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on portfolios")
    public Footer clickOnPorfolios() {
        driver.touch().tap(saudhi_Myportfolio);
        ReportManager.LogResult("micPass", "tap on portfolio Btn", "portfolio Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on portfolios")
    public Footer clickOnproducts() {
        driver.touch().tap(portfolioBtn);
        ReportManager.LogResult("micPass", "tap on portfolio Btn", "portfolio Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on portfolios")
    public Footer clickOnPorfolios_validate() throws InterruptedException {
        //driver.touch().tap(portfolioBtn);
        // Thread.sleep(3000);
        if (driver.element().isElementDisplayed(validate_portfolio_page)) {
            ReportManager.LogResult("micPass", "tap on portfolio Btn", "portfolio page is displayed Successfully");
            BaseTest.executionStatus = "Success";
        } else {
            ReportManager.LogResult("micFail", "tap on portfolio Btn", "portfolio page in not displayed");
            BaseTest.executionStatus = "Success";
        }
        return this;
    }

    public Footer xyCoordinates() throws InterruptedException {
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
        return this;
    }

    @Step("Click on portfolios")
    public Footer clickOnPorfolios_TradersMode() {
        driver.touch().tap(portfoliosTab);
        ReportManager.LogResult("micPass", "tap on portfolio Btn", "portfolio Btn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }
    @Step("Click on Fund")
    public Footer clickOnFund_TradersMode() {
        driver.touch().tap(fundTab_Traders);
        ReportManager.LogResult("micPass", "tap on Fund Btn", "Fund Btn Clicked Successfully");
        return this;
    }

}
