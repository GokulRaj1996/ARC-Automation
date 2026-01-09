package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Footer {

    private final SHAFT.GUI.WebDriver driver;
    public Footer(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    ReportManager reportManager;

    /////////// Locators ///////////

    private final By tradeHomeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/home_trade_button");
    private final By watchlistHomeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_3");
    private final By productsHomeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    private final By dashboardTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
    private final By portfolioBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/b");
    private final By tradeAmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_tab_bar_trade_button");
    private final By tradeSaudiBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_tab_bar_trade_button");
    private final By fundsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/mini_apps_tab_bar_item_3");
    private final By saudiOrdersTab = AppiumBy.accessibilityId("com.alrajhicapital:id/mini_apps_tab_bar_item_4");

    private final By homeTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
    private final By ordersTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_3");
    //private final By marketsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_3");
    private final By marketsTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_1");
    private final By portfoliosTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_2");
    private final By marketsTabIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_1");
    private final By discoverTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    private final By tradeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/home_trade_button");

    private By tradingMarket(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/trade_button_" + String.valueOf(index));
    }

//    private final By saudiOrdersTab = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_basket_item_0");


    ////////// Actions //////////

    @Step("Click on Home")
    public Footer clickOnOrders() throws InterruptedException {
        driver.element().verifyThat(ordersTab).exists().perform();
        driver.element().click(ordersTab);
        Report.ReportManager.LogResult("micPass", "tap on orders tab", "orders tab Clicked Successfully");
        ReportManager.clickSkip();
        return this;
    }
    @Step("Click on Trade btn")
    public Footer clickOnTradeBtn(String market) throws InterruptedException {
        driver.touch().tap(tradeBtn);
        Report.ReportManager.LogResult("micPass", "tap on footer trade btn", "btn Clicked Successfully");
        switch (market){
            case "Local":{
                driver.touch().tap(tradingMarket(0));
                Report.ReportManager.LogResult("micPass", "tap on Trade Local btn", "btn Clicked Successfully");
                break;
            }
            case "Funds":{
                driver.touch().tap(tradingMarket(1));
                Report.ReportManager.LogResult("micPass", "tap on Subscribe Funds btn", "btn Clicked Successfully");
                break;
            }
            case "Global":{
                driver.touch().tap(tradingMarket(2));
                Report.ReportManager.LogResult("micPass", "tap on Trade Global btn", "btn Clicked Successfully");
                break;
            }
        }
        Report.ReportManager.clickSkip();
        return this;
    }
    @Step("Click on Home")
    public Footer clickOnHome() {
        driver.element().verifyThat(homeTab).exists().perform();
        driver.touch().tap(homeTab);
        Report.ReportManager.LogResult("micPass", "tap on home tab", "home tab Clicked Successfully");
        return this;
    }

    @Step("Click on Markets")
    public Footer clickOnMarkets() throws InterruptedException {
        driver.touch().tap(marketsTab);
        Report.ReportManager.LogResult("micPass", "tap on Markets Btn", "Markets Btn Clicked Successfully");
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("Click on Markets")
    public Footer clickOnMarketsIOS() {
        driver.touch().tap(marketsTabIOS);
        Report.ReportManager.LogResult("micPass", "tap on Markets Btn", "Markets Btn Clicked Successfully");
        return this;
    }

    @Step("Click on Discover")
    public Footer clickOnDiscover() throws InterruptedException {
        driver.element().verifyThat(discoverTab).exists().perform();
        //driver.touch().tap(discoverTab);
        driver.element().click(discoverTab);
        ReportManager.LogResult("micPass", "tap on Discover Btn", "Discover Btn Clicked Successfully");
        ReportManager.clickGotit();
        return this;
    }

    @Step("Click on Saudi Market Orders Tab")
    public Footer clickOnSaudiOrdersTab() {
        driver.touch().tap(saudiOrdersTab);
        ReportManager.LogResult("micPass", "tap on saudi Orders Tab", "saudi Orders Tab Clicked Successfully");
        return this;
    }

    @Step("Click on trade Saudi Market")
    public Footer clickOnTradeSaudiMarket() {
        driver.touch().tap(tradeSaudiBtn);
        ReportManager.LogResult("micPass", "tap on trade Saudi Btn", "trade Saudi Btn Clicked Successfully");
        return this;
    }

    @Step("Click on trade Investment Funds")
    public Footer clickOnTradeInvestFunds() {
        driver.touch().tap(tradeAmBtn);
        ReportManager.LogResult("micPass", "tap on trade Am Btn", "trade Am Btn Clicked Successfully");
        return this;
    }

    @Step("Click on portfolios")
    public Footer clickOnPorfolios() {
        driver.touch().tap(portfoliosTab);
        ReportManager.LogResult("micPass", "tap on portfolio Btn", "portfolio Btn Clicked Successfully");
        return this;
    }

    @Step("Click on portfolios")
    public Footer clickOnproducts() {
        driver.touch().tap(portfolioBtn);
        ReportManager.LogResult("micPass", "tap on portfolio Btn", "portfolio Btn Clicked Successfully");
        return this;
    }


    @Step("Validate Lite App Bottom Content")
    public Footer validateLiteAppBottomContents() {

        driver.element().verifyThat(dashboardTab).exists().perform();
        driver.element().verifyThat(marketsTab).exists().perform();
        driver.element().verifyThat(portfoliosTab).exists().perform();
        driver.element().verifyThat(ordersTab).exists().perform();
        driver.element().verifyThat(discoverTab).exists().perform();

        ReportManager.LogResult("micPass", "Validate Lite App Bottom Content", "Validated Successfully");
        return this;
    }


}
