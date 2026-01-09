package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SaudiMarketPage {
    private SHAFT.GUI.WebDriver driver;

    public SaudiMarketPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ReportManager ReportManager;

    ///////// Locators /////////

    private final By stocksDividend = AppiumBy.accessibilityId("com.alrajhicapital:id/popular_stocks_dividend");

    /// actions///

    @Step("click on stocks dividend")
    public SaudiMarketPage ClickOnStocksDividend() {
        driver.element().verifyThat(stocksDividend).exists().perform();
        driver.touch().tap(stocksDividend);
        Report.ReportManager.LogResult("micPass", "click on stocks dividend", "clicked Successfully");
        return this;
    }

}
