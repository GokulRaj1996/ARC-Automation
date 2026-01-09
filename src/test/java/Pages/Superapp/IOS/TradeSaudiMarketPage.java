package Pages.Superapp.IOS;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import Report.ReportManager;


public class TradeSaudiMarketPage {
    private SHAFT.GUI.WebDriver driver;

    public TradeSaudiMarketPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////// Locators //////

    private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_input");
    private final By firstStock = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_stock_item_0");
    private final By allStocksTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
    private final By sheetTitleTXT = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By subscribeBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By cancelBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_second_button_column");
    private final By pageTitleTXT = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");

    //////// Actions ////////
    ReportManager ReportManager;

    @Step("Search for stock")
    public TradeSaudiMarketPage searchForStock(String stock) {
        ReportManager = new ReportManager(driver);

        driver.element().typeAppend(searchBar, stock);
        return this;
    }

    @Step("Select stock from search result")
    public TradeSaudiMarketPage selectFirstStock() {
        driver.touch().tap(firstStock);
        ReportManager.LogResult("micPass", "Click on firstStock", "first Stock Clicked Successfully");

        return this;
    }

    @Step("click On All Stocks Tab")
    public TradeSaudiMarketPage clickOnAllStocksTab() {
        driver.element().verifyThat(allStocksTab).exists().perform();
        driver.touch().tap(allStocksTab);
        ReportManager.LogResult("micPass", "click On All Stocks Tab", "Clicked Successfully");
        return this;
    }

    @Step("Validate Nomuc subscription message")
    public TradeSaudiMarketPage ValidateNomucSubscriptionMssg() {
        driver.element().verifyThat(sheetTitleTXT).text().isEqualTo("You are not subscribed in NOMUC for selected Portfolio");
        ReportManager.LogResult("micPass", "Validate Nomuc subscription message", "Validated Successfully");
        return this;
    }
        @Step("Validate Page Title")
    public TradeSaudiMarketPage validateScrTitleTXT(String txt) {
        driver.element().verifyThat(pageTitleTXT).text().isEqualTo(txt);
        ReportManager.LogResult("micPass", "Validate Page Title", "Validated Successfully");
        return this;
    }


    @Step("click On subscribe btn")
    public TradeSaudiMarketPage clickOnSubscribe() {
        driver.element().verifyThat(subscribeBTN).exists().perform();
        driver.touch().tap(subscribeBTN);
        ReportManager.LogResult("micPass", "click On subscribe btn", "clicked Successfully");
        return this;
    }
        @Step("click On cancel btn")
    public TradeSaudiMarketPage clickOnCancel() {
        driver.element().verifyThat(cancelBTN).exists().perform();
        driver.touch().tap(cancelBTN);
        ReportManager.LogResult("micPass", "click On Cancel btn", "clicked Successfully");
        return this;
    }



}
