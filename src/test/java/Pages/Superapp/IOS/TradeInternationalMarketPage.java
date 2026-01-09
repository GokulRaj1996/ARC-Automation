package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


public class TradeInternationalMarketPage {
    private SHAFT.GUI.WebDriver driver;

    public TradeInternationalMarketPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////// Locators //////

    private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By firstStock = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_row_press1");
    private final By allStocksTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
    private final By Nasdaq_Tab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_3");
    private final By Amex_Tab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_5");
    private final By dubai_Tab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_6");
    private final By abuDhabi_Tab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_7");

    //////// Actions ////////

    @Step("click on NasDaq tab")
    public TradeInternationalMarketPage clickOnNasdaqTab(){
        driver.element().click(Nasdaq_Tab);
        Report.ReportManager.LogResult("micPass","click on abu dhabi tab","Clicked Successfully");
        return this;
    }
    @Step("click on NasDaq tab")
    public TradeInternationalMarketPage clickOnAmexTab(){
        driver.element().click(Amex_Tab);
        Report.ReportManager.LogResult("micPass","click on abu dhabi tab","Clicked Successfully");
        return this;
    }

    @Step("click on dubai tab")
    public TradeInternationalMarketPage clickOnABuDhabiTab(){
        driver.element().click(abuDhabi_Tab);
        Report.ReportManager.LogResult("micPass","click on abu dhabi tab","Clicked Successfully");
        return this;
    }
    @Step("click on dubai tab")
    public TradeInternationalMarketPage clickOnDubaiTab(){
        driver.element().click(dubai_Tab);
        Report.ReportManager.LogResult("micPass","click on dubai tab","Clicked Successfully");
        return this;
    }
    @Step("Search for stock")
    public TradeInternationalMarketPage searchForStock(String stock){
        driver.element().typeAppend(searchBar,stock);
        Report.ReportManager.LogResult("micPass","Click on firstStock","first Stock Clicked Successfully");
        return this;
    }

    @Step("Select stock from search result")
    public TradeInternationalMarketPage selectFirstStock(){
        driver.touch().tap(firstStock);
        Report.ReportManager.LogResult("micPass","Click on firstStock","first Stock Clicked Successfully");
        return this;
    }
    @Step("verify on first stock")
    public TradeInternationalMarketPage verifyOnFirstStock(){
        driver.element().verifyThat(firstStock).exists().perform();
        Report.ReportManager.LogResult("micPass","verify on first Stock","verified Successfully");
        return this;
    }

    @Step("click On All Stocks Tab")
    public TradeInternationalMarketPage clickOnAllStocksTab(){
        driver.element().verifyThat(allStocksTab).exists().perform();
        driver.touch().tap(allStocksTab);
        Report.ReportManager.LogResult("micPass","click On All Stocks Tab","Clicked Sucessfully");

        return this;
    }

}
