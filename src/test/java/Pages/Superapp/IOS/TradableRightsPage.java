package Pages.Superapp.IOS;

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
        return AppiumBy.accessibilityId("com.alrajhicapital:id/tradable_rights_main_screen_holding_" + String.valueOf(index));
    }

    private final By qtyInput = AppiumBy.className("XCUIElementTypeTextField");
    private final By subscribeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/tradable_rights_subscription_screen_subscribe_button");
    private final By maxBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/tradable_rights_max_button");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By viewTradeableRightsBtn =AppiumBy.accessibilityId("com.alrajhicapital:id/view_tradabale_rights");

    /////////// Actions //////////

    @Step("select Tradable Right Stock")
    public TradableRightsPage selectTradableStock(int index) {
        driver.touch().tap(tradableStock(index));
        Report.ReportManager.LogResult("micPass", "select Tradable Right Stock", "Stock selected Successfully");
        return this;
    }

    @Step("enter quantity")
    public TradableRightsPage enterQty(int qty) {
        driver.element().typeAppend(qtyInput, String.valueOf(qty))
                .click(maxBtn);
        Report.ReportManager.LogResult("micPass", "enter qty", "qty entered Successfully");
        return this;
    }

    @Step("click on subscribe")
    public TradableRightsPage clickOnSubscribe() {
        driver.touch().tap(subscribeBtn)
                .tap(confirmBtn);
        Report.ReportManager.LogResult("micPass", "click on subscribe", "btn clicked Successfully");
        return this;
    }
    @Step("click on view tradable rights btn")
    public TradableRightsPage clickOnViewTradableRights() {
        driver.element().verifyThat(viewTradeableRightsBtn).exists().perform();
        driver.touch().tap(viewTradeableRightsBtn);
        Report.ReportManager.LogResult("micPass", "click on subscribe", "btn clicked Successfully");
        return this;
    }


}
