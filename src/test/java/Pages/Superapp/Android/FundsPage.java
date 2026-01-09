package Pages.Superapp.Android;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class FundsPage {
    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public FundsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// Locators ///

    private final By searchFilter = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By searchInput = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    private final By currencySarFilter = By.id("com.alrajhicapital:id/if_sorting_sheet_currency_item_1");
    private final By currencyUsdFilter = By.id("com.alrajhicapital:id/if_sorting_sheet_currency_item_2");
    private final By riskLowFilter = By.id("com.alrajhicapital:id/if_sorting_sheet_risk_item_1");
    private final By riskMediumFilter = By.id("com.alrajhicapital:id/if_sorting_sheet_risk_item_2");
    private final By riskHighFilter = By.id("com.alrajhicapital:id/if_sorting_sheet_risk_item_3");
    private final By confirmFilterBtn = By.id("com.alrajhicapital:id/if_confirm_button");
    private final By firstFund = By.id("com.alrajhicapital:id/if_funds_product_fund_0");
    private final By skipBtn = By.id("com.alrajhicapital:id/skip");
private final By sellBtn=By.id("com.alrajhicapital:id/sell_button");
    /// Actions ///

    @Step("click on skip button")
    public FundsPage clickOnSkipBtn(){
        driver.touch().tap(skipBtn);
        Report.ReportManager.LogResult("micPass","click on skip button","skip button clicked Successfully");
        return this;
    }
    @Step("Click on Funds search filter")
    public FundsPage clickOnSearchFilterBtn(){
        ReportManager = new ReportManager(driver);
        driver.touch().tap(searchFilter);
        ReportManager.LogResult("micPass","tap on search Filter","search Filter Clicked Sucessfully");

        return this;
    }
    @Step("Click on filter confirm button")
    public FundsPage clickOnFilterConfirmBtn(){
        driver.touch().tap(confirmFilterBtn);
        ReportManager.LogResult("micPass","tap on confirm Filter btn","confirm Filter btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on first fund")
    public FundsPage clickOnFirstFund(){
        driver.touch().tap(firstFund);
        ReportManager.LogResult("micPass","tap on first Fund","first Fund Clicked Sucessfully");

        return this;
    }
    @Step("Select currency filter")
    public FundsPage selectCurrencyFilter(String currency){
        if(currency.equalsIgnoreCase("sar")){
            driver.touch().tap(currencySarFilter);
            ReportManager.LogResult("micPass","tap on currency Sar Filter","currency Sar Filter Clicked Sucessfully");

        }
        else if(currency.equalsIgnoreCase("usd")) {
            driver.touch().tap(currencyUsdFilter);
            ReportManager.LogResult("micPass","tap on currency used Filter","currency used Filter Clicked Sucessfully");

        }
        return this;
    }
    @Step("Select risk level filter")
    public FundsPage selectRiskFilter(String risk){
        if(risk.equalsIgnoreCase("low")){
            driver.touch().tap(riskLowFilter);
            ReportManager.LogResult("micPass","tap on risk Low Filter","risk Low Filter Clicked Sucessfully");

        }
        else if(risk.equalsIgnoreCase("medium")) {
            driver.touch().tap(riskMediumFilter);
            ReportManager.LogResult("micPass","tap on risk mideum Filter","risk mideum Filter Clicked Sucessfully");

        }
        else if(risk.equalsIgnoreCase("high")){
            driver.touch().tap(riskHighFilter);
            ReportManager.LogResult("micPass","tap on risk high Filter","risk high Filter Clicked Sucessfully");

        }
        return this;
    }
    @Step("Click on sell button")
    public FundsPage ClickOnSellBtn() {
        driver.touch().tap(sellBtn);
        ReportManager.LogResult("micPass", "tap on sell button", "Sell button tapped Successfully");

        return this;
    }


}
