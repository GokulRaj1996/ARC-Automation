package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;


public class InvestmentOrderDetailsPage {
    private SHAFT.GUI.WebDriver driver;

    public InvestmentOrderDetailsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /////// Locators ///////
    private final By sellBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_sell_buy_press");
    private final By orderCreate_tracker = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_title_0");
    private final By orderEvaluation_tracker = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_title_1");
    private final By orderExecution_tracker = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_title_2");
    private final By orderSellEvaluation_tracker = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_title_1");
    private final By orderBuyEvaluation_tracker = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_title_2");
    private final By orderSellExecution_tracker = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_title_3");
    private final By orderBuyExecution_tracker = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_title_4");
    private final By orderType = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_order_product_operation_type");
    private final By amount = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_order_amount");
    private final By portfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_order_portfolio_name");
    private final By noOfUnits = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_order_number_of_units");
    private final By price = AppiumBy.accessibilityId("com.alrajhicapital:id/order_details_order_unit_price");
    private final By date = AppiumBy.accessibilityId("com.alrajhicapital:id/_payment_date_press_btn_input");
    private final By fundName = AppiumBy.accessibilityId("com.alrajhicapital:id/_if_orders_search_switch_card_from_product_name");
    private final By noUnit_amount = AppiumBy.xpath("//*[@name=\"com.alrajhicapital:id/_if_orders_search_switch_card_from_data_row1_value\"]");
    private final By fundTypeMonthly = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_1");
    private final By duedate = AppiumBy.accessibilityId("com.alrajhicapital:id/_payment_date_press_btn_input");
    private final By date1 = AppiumBy.accessibilityId("com.alrajhicapital:id/monthly_pick_0");
    private final By save = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button");
    private final By duration = AppiumBy.accessibilityId("com.alrajhicapital:id/duration_press_input");
    private final By duration1 = AppiumBy.accessibilityId("com.alrajhicapital:id/monthly_pick_0");
    private final By buyOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/if_place_order_button");
    private final By scrollView = AppiumBy.className("XCUIElementTypeScrollView");


    private By orderCard_AM(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_orders_" + String.valueOf(index));
    }

    //////// Actions ////////

    @Step("Search and select Stock")
    public InvestmentOrderDetailsPage verifyOnOrderTracker() {
        driver.element().verifyThat(orderCreate_tracker).exists().perform();
        driver.element().verifyThat(orderEvaluation_tracker).exists().perform();
        driver.element().verifyThat(orderExecution_tracker).exists().perform();
        ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }
    @Step("verify Switch order tracker")
    public InvestmentOrderDetailsPage verifyOnSwitchOrderTracker() {
        driver.element().verifyThat(orderCreate_tracker).exists().perform();
        driver.element().verifyThat(orderSellEvaluation_tracker).exists().perform();
        driver.element().verifyThat(orderBuyEvaluation_tracker).exists().perform();
        driver.element().verifyThat(orderSellExecution_tracker).exists().perform();
        driver.element().verifyThat(orderBuyExecution_tracker).exists().perform();
        ReportManager.LogResult("micPass", "verify Switch order tracer", "verified Successfully");
        return this;
    }

    @Step("verify switch order details")
    public InvestmentOrderDetailsPage verifySwitchOrderDetails() {
        driver.element().verifyThat(fundName).exists().perform();
        if((driver.element().getElementsCount(noUnit_amount))!=2){
            Assert.fail();
        }
        ReportManager.LogResult("micPass", "verify switch order details", "verified Successfully");
        return this;
    }

    @Step("verify switch order details")
    public InvestmentOrderDetailsPage fundTypeMonthly() {
        driver.element().verifyThat(fundTypeMonthly).exists().perform();
        driver.element().click(fundTypeMonthly);
        ReportManager.LogResult("micPass", "verify switch order details", "verified Successfully");
        return this;
    }

    @Step("Enter set Date details")
    public InvestmentOrderDetailsPage setDuedate() throws InterruptedException {
        utils.swipeIOS(driver,"UP");
        driver.element().verifyThat(date).exists().perform();
        driver.element().click(date);
        driver.element().click(date1);
        /*driver.element().verifyThat(save).exists().perform();
        driver.element().click(save);*/
        ReportManager.LogResult("micPass", "Enter set Date details", "Date set Successfully");
        return this;
    }

    @Step("Enter set Duration details")
    public InvestmentOrderDetailsPage setDuration() throws InterruptedException {
        utils.swipeIOS(driver,"UP");
        driver.element().verifyThat(duration).exists().perform();
        driver.element().click(duration1);
        driver.element().click(duration1);
        driver.element().verifyThat(save).exists().perform();
        driver.element().click(save);
        ReportManager.LogResult("micPass", "Enter set Duration details", "set Duration Successfully");
        return this;
    }

    @Step("verify switch order details")
    public InvestmentOrderDetailsPage buyOrder() throws InterruptedException {
        driver.element().click(buyOrder);
        ReportManager.LogResult("micPass", "click buyOder details", "click buyOder Successfully");
        return this;
    }

    @Step("verify switch order details")
    public InvestmentOrderDetailsPage clickonFundType() throws InterruptedException {
        utils.tapByLocation(driver,220,350);
        ReportManager.LogResult("micPass", "verify switch order details", "verified Successfully");
        return this;
    }
    @Step("Search and select Stock")
    public InvestmentOrderDetailsPage verifyOnOrderDetails() {
        driver.element().verifyThat(orderType).exists().perform();
        driver.element().verifyThat(amount).exists().perform();
        driver.element().verifyThat(portfolio).exists().perform();
        driver.element().verifyThat(noOfUnits).exists().perform();
        driver.element().verifyThat(price).exists().perform();
        driver.element().verifyThat(date).exists().perform();
        ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }


}
