package Pages.Superapp.Android;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class TradableRightsPage {
    private SHAFT.GUI.WebDriver driver;

    public TradableRightsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////////// Locators //////////

    private By tradableStock(int index) {
        return By.id("com.alrajhicapital:id/tradable_rights_main_screen_holding_" + String.valueOf(index));
    }

    private final By qtyInput = By.id("com.alrajhicapital:id/tradable_rights_quantity_input");
    private final By subscribeBtn = By.id("com.alrajhicapital:id/tradable_rights_subscription_screen_subscribe_button");
    private final By maxBtn = By.id("com.alrajhicapital:id/tradable_rights_max_button");
    private final By confirmBtn = By.id("com.alrajhicapital:id/btn_confirm");
    private final By viewTradeableRightsBtn = By.id("com.alrajhicapital:id/view_tradabale_rights");
    private final By tradableRights_MainScreen_0 = By.id("com.alrajhicapital:id/tradable_rights_main_screen_holding_0");
    /////////// Actions //////////

    @Step("select Tradable Right Stock")
    public TradableRightsPage selectTradableStock(int index) {
        driver.touch().tap(tradableStock(index));
        ReportManager.LogResult("micPass", "select Tradable Right Stock", "Stock selected Successfully");
        return this;
    }

    @Step("enter quantity")
    public TradableRightsPage enterQty(int qty) {
        driver.element().typeAppend(qtyInput, String.valueOf(qty))
                .click(maxBtn);
        ReportManager.LogResult("micPass", "enter qty", "qty entered Successfully");
        return this;
    }

    @Step("click on subscribe")
    public TradableRightsPage clickOnSubscribe() {
        driver.touch().tap(subscribeBtn);
              //  .tap(confirmBtn);
        ReportManager.LogResult("micPass", "click on subscribe", "btn clicked Successfully");
        return this;
    }

    @Step("click on view tradable rights btn")
    public TradableRightsPage clickOnViewTradableRights() {
        driver.element().verifyThat(viewTradeableRightsBtn).exists().perform();
        driver.touch().tap(viewTradeableRightsBtn);
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "click on subscribe", "btn clicked Successfully");
        return this;
    }

    public TradableRightsPage verifyTradableRightsScreenDisplay() {
        try {
            driver.element().verifyThat(tradableRights_MainScreen_0).exists().perform();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify The TradableRightsScreen", "Verified the TradableRightsScreen Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The TradableRightsScreen", "Error Verified the TradableRightsScreen ");
            e.printStackTrace();
        }
        return this;
    }
}
