package Pages.Superapp.IOS;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class StockDetailsPage {

    private final SHAFT.GUI.WebDriver driver;
    public StockDetailsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    ReportManager reportManager;

    /////////// Locators ///////////

    private final By compareBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_control_0");
    private final By saudiCompareBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/item_compare");

    ////////// Actions //////////

    @Step("Click on Compare button")
    public StockDetailsPage clickOnCompareBtn() {
        driver.touch().tap(compareBtn);
        ReportManager.LogResult("micPass", "Click on Compare button", "Clicked Successfully");
        return this;
    }
    @Step("Click on Compare button")
    public StockDetailsPage clickOnSaudiCompareBtn() {
        driver.element().verifyThat(saudiCompareBtn).exists().perform();
        driver.touch().tap(saudiCompareBtn);
        ReportManager.LogResult("micPass", "Click on Compare button", "Clicked Successfully");
        return this;
    }

}
