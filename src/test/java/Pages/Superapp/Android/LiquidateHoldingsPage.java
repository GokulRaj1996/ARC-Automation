package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LiquidateHoldingsPage {
    SHAFT.GUI.WebDriver driver;

    public LiquidateHoldingsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///

    private By selectHolding(String index){
        return AppiumBy.id("com.alrajhicapital:id/sm_liquidate_holdings_holding_item_"+index);
    }
    private By editValues(String index){
        return AppiumBy.id("com.alrajhicapital:id/sm_liquidate_holdings_edit_values_button_"+index);
    }
    private By numberOfStocksInput(String index){
        return AppiumBy.id("com.alrajhicapital:id/sm_liquidate_holdings_stocks_input_"+index);
    }
    private By saveHoldingsBtn(String index){
        return AppiumBy.id("com.alrajhicapital:id/sm_liquidate_holdings_save_button_"+index);
    }
    private final By continueBtn = AppiumBy.id("com.alrajhicapital:id/sm_liquidate_holdings_continue_liquidate_button");
    private final By yesLiquidateBtn = AppiumBy.id("com.alrajhicapital:id/first_button");
    private final By successTxt = AppiumBy.id("com.alrajhicapital:id/subtitle_text");
    private final By viewOrdersBtn = AppiumBy.id("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By All_Portfolio =By.xpath("//android.widget.TextView[@text='All Portfolios']");
    private final By Invest_portfolio =By.xpath("//android.widget.TextView[@text='0 SAR']");
    private final By Invest_port_0 =By.id("com.alrajhicapital:id/home_if_portfolio_card_0");
    private final By threeDots =By.id("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By disable_liquidate =By.xpath("//android.widget.TextView[@text='Disable Portfolio']");
    private final By cancellationPage =By.xpath("No eligible portfolios for cancellation.");
    private final By scrollable =By.xpath("//android.widget.ScrollView");
    private final By radio_MarketPrice=By.id("com.alrajhicapital:id/list_item_0");
    private final By priceTypeMenu = By.id("com.alrajhicapital:id/sm_liquidate_holdings_edit_values_price_type_0_dropdown");

    /// actions ///

    @Step("select holding")
    public LiquidateHoldingsPage selectHoldings(String index) throws InterruptedException {
       // Thread.sleep(2000);
        utils.waitForElementToPresent(driver,selectHolding(index),5);
        driver.touch().tap(selectHolding(index)).tap(continueBtn);
        Report.ReportManager.LogResult("micPass","select holding","holding selected Successfully");
        return this;
    }
    @Step("Edit holdings values")
    public LiquidateHoldingsPage editHoldingsValues(String index) throws InterruptedException {
        //Thread.sleep(1000);
        utils.waitForElementToPresent(driver,editValues(index),5);
        driver.touch().tap(editValues(index))
                .element().type(numberOfStocksInput(index),"1")
                .click(saveHoldingsBtn(index));
        Report.ReportManager.LogResult("micPass","edit holding value","holding value edited Successfully");
        return this;
    }
    @Step("click on confirm liquidate button")
    public LiquidateHoldingsPage ClickOnConfirmLiquidateBtn() throws InterruptedException {
      //  Thread.sleep(3000);
        utils.waitForElementToPresent(driver,continueBtn,5);
        driver.touch().tap(continueBtn)
                        .tap(yesLiquidateBtn);
        Report.ReportManager.LogResult("micPass","click on confirm button","confirm button clicked Successfully");
        return this;
    }
    @Step("validate on success text")
    public LiquidateHoldingsPage validateOnSuccessTxt() throws InterruptedException {
        utils.waitForElementToPresent(driver,successTxt,5);
        driver.element().verifyThat(successTxt).text().contains("Sell orders have been sent to the market. You can monitor them on the orders page.");
        driver.touch().tap(viewOrdersBtn);
        Report.ReportManager.LogResult("micPass","validate on success text","text validated Successfully");
        //BaseTest.executionStatus="Success";
        return this;
    }
    public LiquidateHoldingsPage editHoldingsValues_MarketPrice(String index) throws InterruptedException {
        utils.waitForElementToPresent(driver,editValues(index),5);
        driver.touch().tap(editValues(index));
               // .element().type(numberOfStocksInput(index), "1");
        utils.tapByLocation(driver, priceTypeMenu);
        driver.element().click(radio_MarketPrice);
        driver.touch().tap(saveHoldingsBtn(index));
        Report.ReportManager.LogResult("micPass", "edit holding value", "holding value edited Successfully");
        return this;
    }
    @Step("click on confirm liquidate button")
    public LiquidateHoldingsPage clickOnConfirmLiquidateBtn() throws InterruptedException {
       // Thread.sleep(3000);
        utils.waitForElementToPresent(driver,continueBtn,5);
        driver.touch().tap(continueBtn)
                .tap(yesLiquidateBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm button", "confirm button clicked Successfully");
        return this;
    }

    @Step("select portfolio with Zero Holdings")
    public LiquidateHoldingsPage portfolio_with_Zero_Holdings() throws InterruptedException {

        driver.touch().tap(Invest_port_0);
        driver.touch().tap(threeDots);
        Report.ReportManager.LogResult("micPass","validate on success text","text validated Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }

    @Step("verify that diabled Liquidate")
    public LiquidateHoldingsPage verify_diabled_Liquidate() throws InterruptedException {
        if(driver.element().isElementDisplayed(disable_liquidate)){
            driver.element().click(disable_liquidate);
            Report.ReportManager.LogResult("micPass","diable_liquidate is seen","diable_liquidate clicked Successfully");


        }
        else{
            Report.ReportManager.LogResult("micFail","disable liquidate ","disable liquidate is not displayed");
        }

        return this;
    }

}
