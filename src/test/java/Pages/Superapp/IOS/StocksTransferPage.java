package Pages.Superapp.IOS;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class StocksTransferPage {

    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public StocksTransferPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ///////////

    private final By selectPortfolio_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_transfer_select_from_portfolio_dropdown");
    private final By portfolio2_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/options_sheet_item_1");


    ////////// Actions //////////

    @Step("Click on select Portfolio DM")
    public StocksTransferPage selectPortfolio() {
        driver.touch().tap(selectPortfolio_DM);
        Report.ReportManager.LogResult("micPass", "Click on select Portfolio DM", "Clicked Successfully");
        return this;
    }





}
