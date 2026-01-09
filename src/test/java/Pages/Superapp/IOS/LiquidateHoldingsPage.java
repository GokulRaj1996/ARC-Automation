package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LiquidateHoldingsPage {
    SHAFT.GUI.WebDriver driver;

    public LiquidateHoldingsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///

    private By selectHolding(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_liquidate_holdings_holding_item_" + index + "_checkbox");
    }

    private By editValues(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_liquidate_holdings_edit_values_button_" + index);
    }

    private By numberOfStocksInput(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_liquidate_holdings_stocks_input_" + index);
    }

    private By saveHoldingsBtn(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_liquidate_holdings_save_button_" + index);
    }

    private By clearNoOfStocksIcon(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/sm_liquidate_holdings_stocks_input_"+ index +"_close");
    }

    private final By continueBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_liquidate_holdings_continue_liquidate_button");
    private final By yesLiquidateBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/first_button");
    private final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/subtitle_text");
    private final By viewOrdersBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By priceTypeMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_liquidate_holdings_edit_values_price_type_0_dropdown");
    private final By priceLimitInput = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_liquidate_holdings_limit_price_input_0");

    /// actions ///

    @Step("select holding")
    public LiquidateHoldingsPage selectHoldings(String index) throws InterruptedException {
        Thread.sleep(2000);
        driver.touch().tap(selectHolding(index)).tap(continueBtn);
        Report.ReportManager.LogResult("micPass", "select holding", "holding selected Successfully");
        return this;
    }

    @Step("Edit holdings values")
    public LiquidateHoldingsPage editHoldingsValues(String index) throws InterruptedException {
        Thread.sleep(1000);
        driver.element().verifyThat(editValues(index)).exists().perform();
        driver.touch().tap(editValues(index)).tap(clearNoOfStocksIcon(index))
                .element().typeAppend(numberOfStocksInput(index), "1");
        utils.tapByLocation(driver, priceLimitInput);
        driver.touch().tap(saveHoldingsBtn(index));
        Report.ReportManager.LogResult("micPass", "edit holding value", "holding value edited Successfully");
        return this;
    }

    @Step("click on confirm liquidate button")
    public LiquidateHoldingsPage clickOnConfirmLiquidateBtn() throws InterruptedException {
        Thread.sleep(3000);
        driver.touch().tap(continueBtn)
                .tap(yesLiquidateBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm button", "confirm button clicked Successfully");
        return this;
    }

    @Step("validate on success text")
    public LiquidateHoldingsPage validateOnSuccessTxt() throws InterruptedException {
        Thread.sleep(3000);
        driver.element().verifyThat(successTxt).text().contains("Sell orders have been sent to the market. You can monitor them on the orders page.");
        driver.touch().tap(viewOrdersBtn);
        ReportManager.clickSkip();
        Report.ReportManager.LogResult("micPass", "validate on success text", "text validated Successfully");
        return this;
    }

}
