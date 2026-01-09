package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en_old.Ac;
import io.qameta.allure.Step;
import org.apache.poi.ss.formula.functions.T;
import org.jsoup.Connection;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class TradePadSaudiPage {
    private SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public TradePadSaudiPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////// Locators ///////

    private final By skipBtn = By.id("com.alrajhicapital:id/sheet_skip_button_2");
    private final By tradeLocal = By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[27]");
    private final By quickNavigationBtn = By.id("com.alrajhicapital:id/home_trade_button");

    private final By selectType = By.id("com.alrajhicapital:id/trade_pad_conditional_order_select_type_dropdown");
    private final By selectCriteria = By.id("com.alrajhicapital:id/trade_pad_conditional_order_select_criteria_dropdown");
    private final By sharePrice = By.xpath("//android.widget.TextView[@text='Share Price']");
    private final By conditionalOrder = By.xpath("//android.widget.TextView[@text='Conditional Order']");
    private final By orderType = By.id("com.alrajhicapital:id/trade_pad_order_type_dropdown");
    private final By allBuyingPowerBtn = By.id("com.alrajhicapital:id/trade_pad_all_button");
    private final By backBtn = By.id("com.alrajhicapital:id/app_bar_back_button");
    private final By sellBtn = By.id("com.alrajhicapital:id/trade_pad_sell_buy_press");
    private final By buyBtn = By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By editOrder = By.id("com.alrajhicapital:id/trade_pad_place_order_button");

    private final By lowerPercent = By.xpath("//android.widget.TextView[@text='Lower %']");
    private final By buy_Toggle = AppiumBy.accessibilityId("Buy stocks, Tab");
    private final By sell_buy_Toggle = By.id("com.alrajhicapital:id/trade_pad_sell_buy_press");
    // private final By buy_Toggle = AppiumBy.accessibilityId("Buy stocks, Tab");
    private final By buyBtn1 = By.xpath("//android.widget.TextView[@text='Buy']");
    private final By decreaseQtyBtn = By.id("com.alrajhicapital:id/update_pad_decrease_price");
    private final By scrollableView = By.xpath("(//android.widget.ScrollView/android.view.ViewGroup)[1]");
    private final By quantityInput = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    private final By quantityInputIB = By.id("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    private final By quantityInputIOS = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    //    private final By quantityInput = By.xpath("//XCUIElementTypeTextField[@name='com.alrajhicapital:id/trade_pad_quantity_input']");
//    private final By quantityInputIOS = By.id("com.alrajhicapital:id/trade_pad_input_press");
    private final By PlusBTNIOS = By.id("com.alrajhicapital:id/plus_quantity");
    private final By switchBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/trade_pad_switch_button\"]");
    private final By limitPriceBtn = By.id("com.alrajhicapital:id/trade_pad_limit_price_button");
    private final By marketPriceBtn = By.id("com.alrajhicapital:id/trade_pad_market_price_button");
    private final By limitPriceBtnIB = By.id("com.alrajhicapital:id/ib_trade_pad_limit_price_press");
    private final By marketPriceBtnIB = By.id("com.alrajhicapital:id/ib_trade_pad_market_price_press");
    private final By priceInput = By.id("com.alrajhicapital:id/trade_pad_price_input");
    private final By placeOrderBtn = By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By placeOrderBtnIB = By.id("com.alrajhicapital:id/order_pressable");
    private final By EditOrderBtn = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/text_press\"]");
    private final By confirmPlaceOrderBtn = By.id("com.alrajhicapital:id/send_conditional_order_confirm_button");
    private final By confirmPlaceOrderBtnIB = AppiumBy.id("com.alrajhicapital:id/ib_place_order_confirm");
    private final By confirmPlaceOrderBtnIOS = By.id("com.alrajhicapital:id/send_normal_order_confirm_button");
    private final By orderConfirmationTxt = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Order successfully placed\"]");
    private final By goToPortfolioBtn = By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Go To Portfolio\"]");
    private final By QuantityInputXpath = By.xpath("//XCUIElementTypeTextField[@name='com.alrajhicapital:id/trade_pad_quantity_input']");
    private final By goToPortfolioBtnIOS = By.id("com.alrajhicapital:id/go_to_portfolio_button");
    private final By placeAnotherOrderBtn = AppiumBy.id("com.alrajhicapital:id/place_another_order_button");
    private final By viewActiveOrdersBtn = By.id("com.alrajhicapital:id/view_active_orders_button");
    private final By searchBtn = By.id("com.alrajhicapital:id/trade_pad_header_search_icon");
    private final By searchBar = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    public final By searchbutton = By.id("com.alrajhicapital:id/s");
    private final By deleteBtn = By.id("Delete");
    private final By closeKeyBoard = By.id("Horizontal scroll bar, 1 page");
    private final By range_price = By.xpath("//android.widget.TextView[contains(@text,'Range')]");
    //private final By sellErrorMessage=By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"There is no enough stocks in this portfolio available for sell\"]");
    private final By sellErrorMessage = By.xpath("//android.widget.TextView[@text='There is no enough stocks in this portfolio available for sell']");
    private final By buyErrorMessage = By.id("com.alrajhicapital:id/add_cash_description");
    private final By errorMessage = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/plus_quantity\"]/following::android.widget.TextView)[1]");
    private final By bid = By.id("com.alrajhicapital:id/bid_text1");
    private final By ask = By.id("com.alrajhicapital:id/ask_text1");
    private final By sell = By.id("com.alrajhicapital:id/overview_action_0");
    private final By markettog = By.id("com.alrajhicapital:id/trade_pad_market_price_button");
    private final By orderDD = By.id("com.alrajhicapital:id/trade_pad_order_type_dropdown");
    private final By stopLoss = By.id("com.alrajhicapital:id/list_item_3");
    private final By TakeOn = By.id("com.alrajhicapital:id/list_item_4");
    private final By beforeActivation = By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[40]/android.view.ViewGroup");
    private final By ActivationPrice = By.id("com.alrajhicapital:id/trade_pad_stop_loss_info");
    private final By ActivationDate = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[41]");
    private final By verifyError = By.id("com.alrajhicapital:id/stop_loss_take_profit_error_text");
    private final By selectCondition_DropDown = By.id("com.alrajhicapital:id/trade_pad_conditional_order_select_condition_dropdown");
    // private final By selectCriteria = By.id("com.alrajhicapital:id/trade_pad_conditional_order_select_criteria_dropdown");
    private final By confirm_NormalOrder = By.id("com.alrajhicapital:id/send_normal_order_confirm_button");
    private final By confirm_ConditionalOrder = By.id("com.alrajhicapital:id/send_conditional_order_confirm_button");
    private final By confirm_BasketOrder = By.id("com.alrajhicapital:id/send_basket_order_confirm_button");
    private final By enter_ConditionalInput = By.id("com.alrajhicapital:id/trade_pad_conditional_order_enter_condition_input");
    private final By viewOrder = By.id("com.alrajhicapital:id/view_active_orders_button");
    private final By listType = By.id("com.alrajhicapital:id/market_code");

    private By searcherror(String index) {
        return By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[38]/following::android.widget.TextView" + index);
    }

    private By select_OrderType(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index + "");
    }

    private By select_ConditionType(int index) {
        return By.id("com.alrajhicapital:id/order_condition_type_" + index + "");
    }

    private By select_ConditionCreteria(int index) {
        return By.id("com.alrajhicapital:id/order_condition_criteria_" + index + "");
    }

    private By numPadIOS(String number) {
        return By.id(number);
    }

    private final By conditioninput = By.id("com.alrajhicapital:id/trade_pad_conditional_order_enter_condition_input");
    private final By limitPriceIOS = AppiumBy.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/trade_pad_price_input\"]");

    private final By aapleStock = By.xpath("//android.widget.TextView[@text='AAPL']");

    private final By riblStock = By.xpath("//android.widget.TextView[@text='BJAZ']");

    private By searchResult(String index) {
        return AppiumBy.id("com.alrajhicapital:id/swiper_swipeable_item_" + index);
    }

    private final By notNowBtn = By.id("Not Now");
    private final By plusBtnUpdatePage = By.id("com.alrajhicapital:id/update_pad_increase_price");
    private final By validityDropDown = By.id("com.alrajhicapital:id/trade_pad_validity_dropdown");
    private final By updateValidityDropDown = By.id("com.alrajhicapital:id/update_trade_pad_validity_dropdown_dropdown");
    private final By validityDropDownIOS = By.id("com.alrajhicapital:id/trade_pad_validity_dropdown");
    private final By fillOrKill = By.id("com.alrajhicapital:id/list_item_3");

    private By validityValues(int index) {
        return AppiumBy.id("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    private final By fillOrKillIOS = By.id("com.alrajhicapital:id/list_item_3");
    private final By EditOrderBTN = By.id("com.alrajhicapital:id/edit_order_button");
    private final By ConfirmEditOrderBTN = By.id("com.alrajhicapital:id/update_order_modal_confirm");
    private final By ViewActiveOrdersBTN = By.id("com.alrajhicapital:id/view_active_orders_button");
    private final By plus = By.id("com.alrajhicapital:id/plus_quantity");
    private final By TakeOnerror = By.id("com.alrajhicapital:id/stop_loss_take_profit_error_text");
    private final By saudiTab = By.id("com.alrajhicapital:id/home_tab_1");
    private final By inputClear = By.id("com.alrajhicapital:id/trade_pad_stop_loss_info_close");
    //////// Actions ////////

    @Step("click on back button")
    public TradePadSaudiPage clickOnStock() {
        driver.touch().tap(aapleStock);
        Report.ReportManager.LogResult("micPass", "click on apple stock", "apple stock clicked Successfully");
        return this;
    }

    @Step("click on back button")
    public TradePadSaudiPage clickOnSaudiTab() {
        driver.touch().tap(saudiTab);
        Report.ReportManager.LogResult("micPass", "click on Saudi Tab", "Saudi Tab clicked Successfully");
        return this;
    }


    public TradePadSaudiPage clickOnSell() {
        try {
            driver.touch().hideNativeKeyboard();
            utils.waitForElementToPresent(driver, sell_buy_Toggle, 20);
            driver.touch().tap(sell_buy_Toggle);
            Report.ReportManager.LogResult("micPass", "click on sell", "Sell pad is displayed Successfully");

        } catch (Exception e) {

            Report.ReportManager.LogResult("micFail", "click on sell", "Error on Sell pad is displayed ");
        }
        return this;
    }

    public TradePadSaudiPage clickOnbuy() {
        driver.touch().tap(buy_Toggle);
        Report.ReportManager.LogResult("micPass", "click on sell", "Sell pad is displayed Successfully");
        return this;
    }


    public TradePadSaudiPage Toggle_Market() {
        driver.touch().tap(markettog);
        Report.ReportManager.LogResult("micPass", "select market Price", "market price is displayed Successfully");
        return this;
    }

    public TradePadSaudiPage clickOrderType() {
        driver.touch().tap(orderDD);
        Report.ReportManager.LogResult("micPass", "click on order type", "Types are displayed Successfully");
        return this;
    }

    public TradePadSaudiPage clickStopLoss() {
        driver.touch().tap(stopLoss);
        Report.ReportManager.LogResult("micPass", "click on StopLoss", "StopLoss order displayed Successfully");
        return this;
    }

    public TradePadSaudiPage enterActivationPrice(String amount) throws InterruptedException {
        utils.waitForElementToPresent(driver, ActivationPrice, 10);
        driver.element().typeAppend(ActivationPrice, amount);
        driver.touch().hideNativeKeyboard();
        driver.element().clear(ActivationPrice);
        driver.touch().hideNativeKeyboard();
        driver.element().clear(inputClear);
        driver.touch().hideNativeKeyboard();
//        driver.element().clear(placeAnotherOrderBtn);
        Report.ReportManager.LogResult("micPass", "enter StopLoss", "StopLoss order displayed Successfully");
        return this;
    }

    public TradePadSaudiPage validActivationPrice(String amount) {
        utils.waitForElementToPresent(driver, ActivationPrice, 10);
        driver.element().typeAppend(ActivationPrice, amount);
        Report.ReportManager.LogResult("micPass", "enter StopLoss", "StopLoss order displayed Successfully");
        return this;
    }

    public TradePadSaudiPage clickTakeOn() {
        driver.touch().tap(TakeOn);
        Report.ReportManager.LogResult("micPass", "click on TakeOn", "TakeOn page displayed Successfully");
        return this;
    }

    public TradePadSaudiPage clickviewOrder() {
        driver.touch().tap(viewOrder);
        Report.ReportManager.LogResult("micPass", "click on viewActiveOrder", "System take on viewActiveOrder page displayed Successfully");
        return this;
    }


    @Step("click on select criteria")
    public TradePadSaudiPage clickOnSelectCriteria() throws InterruptedException {
        int endPoint = 1100;
        int width = 597;
        int startPoint = 1900;
        new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

        // Thread.sleep(3000);
        utils.waitForElementToPresent(driver, selectCriteria, 5);
        driver.touch().tap(selectCriteria);
        Report.ReportManager.LogResult("micPass", "click on select criteria", "select criteria clicked Successfully");
        return this;
    }


    @Step("click on select type")
    public TradePadSaudiPage clickOnSelectType() throws InterruptedException {
        utils.MoveToByCoordinates(driver, 481, 1767, 500, 369);
        driver.touch().tap(selectType);
        Report.ReportManager.LogResult("micPass", "click on select type", "select type clicked Successfully");
        // Thread.sleep(3000);
        utils.waitForElementToPresent(driver, sharePrice, 5);
        driver.touch().tap(sharePrice);
        Report.ReportManager.LogResult("micPass", "click on share price", "share price clicked Successfully");
        return this;
    }

    @Step("click on select type DropDown")
    public TradePadSaudiPage clickOnSelectTypeDropDown() throws InterruptedException {
        driver.touch().tap(selectType);
        Report.ReportManager.LogResult("micPass", "click on select type", "select type clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on select OrderType")
    public TradePadSaudiPage selectOrderType(String OrderType, int type_index, int condition_Index, int criteria_Index) throws InterruptedException {
        clickOrderType();
        switch (OrderType) {
            //Normal Order(Fill)
            case "Normal Order(Fill)": {
                driver.element().click(select_OrderType(0));
                driver.element().click(buyBtn);
                driver.element().click(confirm_NormalOrder);
                Report.ReportManager.LogResult("micPass", "Place Normal Order Type", "Placed Order Type" + OrderType + "  Successfully");
                break;
            }
            //Conditional Order
            case "Conditional Order": {
                driver.element().click(select_OrderType(1));
                utils.MoveToByCoordinates(driver, 481, 1767, 500, 369);
                driver.element().click(selectType);
                driver.element().click(select_ConditionType(type_index));
                driver.element().click(selectCondition_DropDown);
                driver.element().click(select_ConditionType(condition_Index));
                driver.element().click(selectCriteria);
                driver.element().click(select_ConditionCreteria(criteria_Index));
                driver.element().typeAppend(enter_ConditionalInput, "10");
                driver.element().click(buyBtn);
                driver.element().click(confirm_NormalOrder);
                Report.ReportManager.LogResult("micPass", "Placed Order  OrderType", "Placed Order Order Type" + OrderType + " Successfully");
                break;

            }
            //Deferred Order
            case "Deferred Order": {

                driver.element().click(select_OrderType(2));
                driver.element().click(buyBtn);
                driver.element().click(confirm_NormalOrder);
                Report.ReportManager.LogResult("micPass", "Placed Order OrderType", "Placed Order Order Type" + OrderType + " Successfully");

                break;
            }
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on Buy button")
    public TradePadSaudiPage clickOnBuyBtn() throws InterruptedException {
        //   Thread.sleep(1000);
        utils.waitForElementToPresent(driver, buyBtn, 5);
        driver.touch().tap(buyBtn);
        Report.ReportManager.LogResult("micPass", "click on buy btn", "Buy btn clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on Confirm button")
    public TradePadSaudiPage clickConfirmBtn() throws InterruptedException {
        Thread.sleep(500);
        driver.touch().tap(editOrder);
        driver.touch().tap(confirm_ConditionalOrder);
        Report.ReportManager.LogResult("micPass", "click on confirm btn", "confirm btn clicked Successfully");
        return this;
    }

    @Step("click on lower percentage ")
    public TradePadSaudiPage clickOnLowerPercent() {
        driver.touch().tap(lowerPercent);
        Report.ReportManager.LogResult("micPass", "click on lower percentage", "Lower Percentage clicked Successfully");
        return this;
    }

    @Step("click on Buy button")
    public TradePadSaudiPage clickOnBuyBtn1() {
        driver.touch().tap(buyBtn1);
        Report.ReportManager.LogResult("micPass", "click on Buy btn", "Buy btn clicked Successfully");
        return this;
    }

    @Step("click on order type dropdown")
    public TradePadSaudiPage clickOnOrderTypeBtn()
    {
        driver.touch().tap(orderType);
        Report.ReportManager.LogResult("micPass", "click on order type dropdown", "order type clicked Successfully");

        driver.touch().tap(conditionalOrder);
        Report.ReportManager.LogResult("micPass", "click on conditional order", "conditional order clicked Successfully");
        return this;
    }

    @Step("click on order type dropdown")
    public TradePadSaudiPage clickOnOrderType() {

        driver.touch().tap(orderType);
        Report.ReportManager.LogResult("micPass", "click on order type dropdown", "order type clicked Successfully");
        driver.touch().tap(conditionalOrder);
        return this;
    }

    @Step("click on conditional order")
    public TradePadSaudiPage clickOnConditionalOrder() {
        driver.touch().tap(conditionalOrder);
        Report.ReportManager.LogResult("micPass", "click on conditional order", "conditional order clicked Successfully");
        int endPoint = 302;
        int width = 523;
        int startPoint = 1518;
        new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

        return this;
    }

   /* @Step("click on quick navigation button")
    public TradePadSaudiPage clickOnQuickNavigation() {

       *//* new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(541,2086))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(541,2086))
                .perform();*//*

        driver.touch().tap(quickNavigationBtn);
        Report.ReportManager.LogResult("micPass", "click on quick navigation btn btn", "quick navigation btn clicked Successfully");
        return this;
    }*/

    @Step("click on quick navigation button")
    public TradePadSaudiPage clickOnQuickNavigation() throws InterruptedException {
        Thread.sleep(2000);
        driver.touch().tap(quickNavigationBtn);
        Thread.sleep(2000);
        ReportManager.LogResult("micPass", "click on quick navigation btn btn", "quick navigation btn clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("click on trade local button")
    public TradePadSaudiPage clickOnTradeLocal() throws InterruptedException {
        //   driver.touch().tap(tradeLocal);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(562, 1411))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(562, 1411))
                .perform();
        ReportManager.LogResult("micPass", "click on trade local btn btn", " trade global btn clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on skip button")
    public TradePadSaudiPage clickOnSkipBtn() throws InterruptedException {
        // Thread.sleep(3000);
        if (driver.element().isElementDisplayed(skipBtn)) {
            driver.touch().tap(skipBtn);
            Report.ReportManager.LogResult("micPass", "click on skip btn", " skip btn clicked Successfully");
        } else {
            System.out.println("Skip is not present");
        }

        return this;
    }

  /*  @Step("click on trade local button")
    public TradePadSaudiPage clickOnTradeLocal() {

        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(520,1410))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(520,1410))
                .perform();

        Report.ReportManager.LogResult("micPass", "click on trade local btn btn", " trade local btn clicked Successfully");
        return this;
    }
*/


    @Step("click on not now button")
    public TradePadSaudiPage clickOnNotNowBtn() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        Thread.sleep(4000);
        List<WebElement> element = driver.getDriver().findElements(notNowBtn);
        if (!element.isEmpty()) {
            driver.touch().tap(notNowBtn);
        }
        Report.ReportManager.LogResult("micPass", "click on not now button", "btn clicked successfully");
        return this;
    }

    @Step("select validity")
    public TradePadSaudiPage updateValidity(int index) throws InterruptedException {
        // driver.touch().tap(closeKeyBoard);
        //utils.tapByLocation(driver, updateValidityDropDown);
        driver.element().click(validityDropDown);
        driver.touch().tap(validityValues(index));
        Report.ReportManager.LogResult("micPass", "select validity", "validity selected Successfully");
        return this;
    }

    @Step("click on back button")
    public TradePadSaudiPage clickOnBackBtn() {
        driver.touch().tap(backBtn);
        Report.ReportManager.LogResult("micPass", "click on back button", "back btn clicked Successfully");
        return this;
    }

    @Step("click on RIBL Stock")
    public TradePadSaudiPage clickOnRiblStock() throws InterruptedException {
        // Thread.sleep(2000);
        utils.waitForElementToPresent(driver, riblStock, 5);
        driver.element().click(riblStock);
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "click on RIBL Stock", "RIBL Stock clicked Successfully");
        return this;
    }

    @Step("click on plus button in edit order page")
    public TradePadSaudiPage clickOnPlusBtnEditPage() {
        driver.touch().tap(plusBtnUpdatePage).tap(plusBtnUpdatePage);
        Report.ReportManager.LogResult("micPass", "click on plus button", "plus btn clicked Successfully");
        return this;
    }

    @Step("click on quantity minus btn")
    public TradePadSaudiPage clickOnMinusBtn() {
        driver.touch().tap(decreaseQtyBtn).tap(decreaseQtyBtn);
        Report.ReportManager.LogResult("micPass", "click on minus quantity button", "minus btn clicked Successfully");
        return this;
    }

    @Step("verify that trade pad page is opened")
    public TradePadSaudiPage verifyOnTradePade() {
        driver.element().verifyThat(placeOrderBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify that trade pad page is opened", "verified Successfully");
        return this;
    }

    @Step("Search and select Stock")
    public TradePadSaudiPage searchAndClickOnStock(String symbol) {
        driver.touch().tap(searchbutton);
        driver.touch().tap(searchBar).element().typeAppend(searchBar, symbol).touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Search a Stock", "Search a Stock Successfully");
        driver.touch().tap(searchResult("0"));
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }

    @Step("Click on search icon")
    public TradePadSaudiPage clickOnSearchIcon() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(searchBtn);
        Report.ReportManager.LogResult("micPass", "Click on search icon", "search icon clicked Successfully");
        return this;
    }

    @Step("Enter stock quantity")

    public TradePadSaudiPage enterStockQuantity(String quantity) throws Exception {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            utils.waitForElementToPresent(driver, quantityInput, 5);
            driver.element().typeAppend(quantityInput, quantity);

            driver.element().touch().hideNativeKeyboard();
            System.out.println("inside if");
        } else {
            driver.element().typeAppend(quantityInputIOS, quantity)
                    .touch().tap(allBuyingPowerBtn);
        }

        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    public TradePadSaudiPage editQuantity(String quantity) throws Exception {
        //   Thread.sleep(2000);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            //driver.element().click(quantityInput);
            //  Thread.sleep(3000);
            utils.waitForElementToPresent(driver, quantityInput, 5);
            driver.element().typeAppend(quantityInput, quantity);
            // .touch();
            driver.element().touch().hideNativeKeyboard();
            System.out.println("inside if");
        } else {
            driver.element().typeAppend(quantityInputIOS, quantity)
                    .touch().tap(allBuyingPowerBtn);
        }

        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }


    @Step("Enter stock quantity")
    public TradePadSaudiPage enterStockQuantityIOS(String quantity) {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(numPadIOS(quantity));
        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter limit price")
    public TradePadSaudiPage enterLimitPrice(String price) throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            // Thread.sleep(2000);
            // driver.element().click(priceInput);
            utils.waitForElementToPresent(driver, priceInput, 5);
            driver.element().typeAppend(priceInput, price);
            driver.touch().hideNativeKeyboard();
        } else {
            driver.touch().tap(limitPriceIOS);
            utils.tapOnNativeDelete(driver, 7, "Trade");
            driver.element().typeAppend(limitPriceIOS, "150").click(allBuyingPowerBtn);
        }
        Report.ReportManager.LogResult("micPass", "Enter limit price", "limitPrice entered Successfully");
        return this;
    }

    @Step("Enter limit price")
    public TradePadSaudiPage validateAmount(String price) {
        driver.element().clear(priceInput);
        driver.element().type(priceInput, "@");
        driver.element().typeAppend(priceInput, price);


        Report.ReportManager.LogResult("micPass", "Enter limit price", "limitPrice entered Successfully");
        return this;
    }

    @Step("Enter limit price")
    public TradePadSaudiPage enterLimitPriceIOS(String price) {
        driver.touch().tap(limitPriceIOS).tap(deleteBtn).tap(deleteBtn).tap(deleteBtn).tap(deleteBtn)
                .tap(numPadIOS(price.substring(0, 1))).tap(numPadIOS(price.substring(1)));
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select limit price")
    public TradePadSaudiPage selectLimitPrice() {
        driver.touch().tap(limitPriceBtn);
        ReportManager.LogResult("micPass", "Click on limitPriceBtn", "limitPriceBtn Clicked Successfully");
        ReportManager.LogResult("micPass", "Click on limitPriceBtn", "limitPriceBtn Clicked Successfully");

        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Select market price")
    public TradePadSaudiPage selectMarketPrice() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(marketPriceBtn);

            ReportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");
            //BaseTest.executionStatus = "Success";
        } else {
            driver.touch().tap(marketPriceBtn);

            ReportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");
            //BaseTest.executionStatus = "Success";
        }

        return this;
    }


    @Step("Click on place order button")
    public TradePadSaudiPage clickOnPlaceOrderBtn() {
        driver.touch().tap(placeOrderBtn);
        ReportManager.LogResult("micPass", "Click on placeOrderBtn", "placeOrderBtn Clicked Successfully");
        return this;
    }


    @Step("Click on Confirm place order button")
    public TradePadSaudiPage clickOnConfirmPlaceOrderBtn() throws InterruptedException {

        if (BaseTest.device.equalsIgnoreCase("Android")) {
            // driver.touch().tap(confirmPlaceOrderBtn);
            driver.element().click(confirm_NormalOrder);
            ReportManager.LogResult("micPass", "Click on confirmPlaceOrderBtn", "confirmPlaceOrderBtn Clicked Successfully");
            // BaseTest.executionStatus = "Success";
        } else {
            driver.touch().tap(confirmPlaceOrderBtnIOS);
            ReportManager.LogResult("micPass", "Click on confirmPlaceOrderBtn", "confirmPlaceOrderBtn Clicked Successfully");
        }
      //  Report.ReportManager.clickSkip();
        return this;
    }


    @Step("Validate on order confirmation screen")
    public TradePadSaudiPage validateOnOrderConfirmation() {
        ReportManager = new ReportManager(driver);
        try {
            if (driver.element().isElementDisplayed(placeAnotherOrderBtn)) {
                driver.verifyThat().element(placeAnotherOrderBtn).exists().perform();
                ReportManager.LogResult("micPass", "Click on orderConfirmationTxt", "orderConfirmationTxt verified Successfully");
                BaseTest.executionStatus = "Success";
            }
        } catch (Exception e) {
            e.printStackTrace();
            Report.ReportManager.LogResult("micFail", "Click On Place Another", "Error On click Place another ");
        }
        return this;
    }

    @Step("Validate on order confirmation screen")
    public TradePadSaudiPage validateOnOrderConfirmationIOS() {
        ReportManager = new ReportManager(driver);
        driver.verifyThat().element(viewActiveOrdersBtn).exists().perform();
        ReportManager.LogResult("micPass", "Click on orderConfirmationTxt", "orderConfirmationTxt Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Go To Portfolio button")
    public TradePadSaudiPage clickOnGoToPortfolioBtn() {
        driver.touch().tap(goToPortfolioBtn);
        ReportManager.LogResult("micPass", "Click on goToPortfolioBtn", "goToPortfolioBtn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on view active orders button")
    public TradePadSaudiPage clickOnViewActiveOrdersBtn() throws Exception {
        driver.element().verifyThat(viewActiveOrdersBtn).exists().perform();
        driver.touch().tap(viewActiveOrdersBtn);
        ReportManager.LogResult("micPass", "Click on View active orders Btn",
                "View active orders Clicked Successfully");
        BaseTest.executionStatus = "Success";
        // new Survey(driver).closeSurvey();
        Report.ReportManager.clickSkip();
        return this;
    }

    @Step("Click on Sell button")
    public TradePadSaudiPage clickOnSellBtn() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().swipeElementIntoView(scrollableView, sellBtn, TouchActions.SwipeDirection.UP)
                    .tap(sellBtn);
        } else {
            driver.touch().tap(sellBtn).tap(closeKeyBoard);
        }
        ReportManager.LogResult("micPass", "tap on sellBtn", "sellBtn tapped Successfully");
        return this;
    }

    public TradePadSaudiPage swipeintoactivationPrice() {

        driver.touch().swipeElementIntoView(scrollableView, ActivationPrice, TouchActions.SwipeDirection.DOWN)
                .tap(ActivationPrice);
        return this;

    }

    @Step("Click on Place Another order button")
    public TradePadSaudiPage clickOnPlaceAnotherOrderBtn() throws InterruptedException {
        driver.touch().tap(placeAnotherOrderBtn);
        Thread.sleep(3000);
        driver.touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "tap on placeAnotherOrderBtn", "placeAnotherOrderBtn tapped Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    public TradePadSaudiPage selectFillOrKill() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(validityDropDown);
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
            Thread.sleep(5000);
            int startX1 = 783;
            int startY1 = 2114;
            int endX1 = 783;
            int endY1 = 1072;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();
            driver.element().click(fillOrKill);
        } else {
            utils.tapByLocation(driver, validityDropDownIOS);
            driver.touch().tap(fillOrKill);
        }
        ReportManager.LogResult("micPass", "Select Fill Or Kill", "Selected Fill Or KillSuccessfully");
        // BaseTest.executionStatus = "suceess";
        return this;
    }

    @Step("Click on Edit Order button")
    public TradePadSaudiPage clickOnEditOrderBtn() {
        driver.touch().tap(EditOrderBTN);
        ReportManager.LogResult("micPass", "tap on EditOrderBtn", "EditOrderBtn tapped Successfully");
        return this;
    }

    @Step("Click on Confirm Edit Order button")
    public TradePadSaudiPage clickOnConfirmEditOrderBtn() {
        driver.element().verifyThat(ConfirmEditOrderBTN).exists().perform();
        driver.touch().tap(ConfirmEditOrderBTN);
        ReportManager.LogResult("micPass", "tap on ConfirmOrderBtn", "ConfirmOrderBtn tapped Successfully");
        return this;
    }

    @Step("Click on View Active Orders button")
    public TradePadSaudiPage clickOnViewActiveOrderBtn() {
        driver.element().verifyThat(ViewActiveOrdersBTN).exists().perform();
        driver.touch().tap(ViewActiveOrdersBTN);
        ReportManager.LogResult("micPass", "tap on clickOnViewActiveOrderBtn", "clickOnViewActiveOrder Button tapped Successfully");
        return this;
    }

    public TradePadSaudiPage verifyBuyErrorMessage(String ExpectedErrorMessage) {
        try {
            ReportManager = new ReportManager(driver);
            //  driver.element().click(plus);
            //String ActualErrorMessage=driver.getDriver().findElement(buyErrorMessage).getText();
            String ActualErrorMessage = driver.element().getText(buyErrorMessage);
            System.out.println(ActualErrorMessage);
            System.out.println(ExpectedErrorMessage);
            Thread.sleep(2000);
            if (ActualErrorMessage.contains(ExpectedErrorMessage))
                ReportManager.LogResult("micPass", "Verify The Error Message", "Verified the error message successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Error Message", "Error on Verified the error message ");
            e.printStackTrace();
        }
        return this;
    }

    public TradePadSaudiPage verifySellErrorMessage(String ExpectedErrorMessage) {
        try {
            ReportManager = new ReportManager(driver);
            //driver.element().click(plus);
            String ActualErrorMessage = null;
            Thread.sleep(2000);
            ActualErrorMessage = driver.element().getText(sellErrorMessage);
            Thread.sleep(2000);
            Assert.assertEquals(ActualErrorMessage, ExpectedErrorMessage);
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify the Error Message", "Verified the error Message successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Error Message", "Error Verified the error Message ");
            e.printStackTrace();
        }
        return this;
    }


    public TradePadSaudiPage validateQuantity(String quantity) throws Exception {

        // driver.element().click(quantityInput);
        driver.element().typeAppend(quantityInput, "@");
        driver.element().typeAppend(quantityInput, "1");
        // .touch();
        driver.element().touch().hideNativeKeyboard();
        System.out.println("inside if");
        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    @Step("Enter Limit Price in Range")
    public TradePadSaudiPage enterLimitPrice() {
        Random ran = new Random();
        String priceRange = null;
        // Double result = 0.0;
        priceRange = driver.getDriver().findElement(range_price).getText();
        String[] parts = priceRange.split(":|-");
        int num1 = (int) Double.parseDouble(parts[1]);
        int num2 = (int) Double.parseDouble(parts[2]);
        int result = num1 + 1;
        System.out.println("Entered Limit Price:" + result);
        driver.element().click(priceInput);
        driver.element().type(priceInput, String.valueOf(result));
        driver.touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + result);
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter Limit Price in Range")
    public TradePadSaudiPage Sell_enterLimitPrice() {
        Random ran = new Random();
        String priceRange = null;
        // Double result = 0.0;
        priceRange = driver.getDriver().findElement(range_price).getText();
        String[] parts = priceRange.split(":|-");
        int num1 = (int) Double.parseDouble(parts[1]);
        int num2 = (int) Double.parseDouble(parts[2]);
        int result = ran.nextInt(num2 - num1) + num1 + 1;
        System.out.println("Entered Limit Price:" + result);
        driver.element().click(priceInput);
        driver.element().type(priceInput, String.valueOf(result));
        driver.touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + result);
        BaseTest.executionStatus = "Success";
        return this;
    }
    @Step("Enter Activation Price")
    public TradePadSaudiPage Sell_ActivationPrice() throws InterruptedException {
        Random ran = new Random();
        String priceRange = null;
        // Double result = 0.0;
        priceRange = driver.getDriver().findElement(range_price).getText();
        System.out.println(priceRange);
        String[] parts = priceRange.split(":|-");
        int num1 = (int) Double.parseDouble(parts[1]);
        int num2 = (int) Double.parseDouble(parts[2]);
        //int result = ran.nextInt(num2 - num1) + num1 + 1;
        System.out.println(num1);
        System.out.println(num2);
        int result=num1+1;
        System.out.println("Entered Activation Price:" + result);
       // driver.element().click(ActivationPrice);
        Thread.sleep(200);
        utils.waitForElementToPresent(driver,ActivationPrice,5);
        driver.element().typeAppend(ActivationPrice, String.valueOf(result));
        driver.touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + result);
        BaseTest.executionStatus = "Success";
        return this;
    }
    public TradePadSaudiPage xyCoordinates() throws InterruptedException {

        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 400;
        int startY1 = 1700;
        int endX1 = 400;
        int endY1 = 1300;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        Thread.sleep(2000);
        int startX2 = 400;
        int startY2 = 1700;
        int endX2 = 400;
        int endY2 = 100;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();
        return this;
    }

    public TradePadSaudiPage verifyStoploss_errorMessage(String ExpectedErrorMessage) {
        try {
            ReportManager = new ReportManager(driver);
            String ActualErrorMessage = null;
            Thread.sleep(4000);
            ActualErrorMessage = driver.element().getText(verifyError);
            System.out.println(ActualErrorMessage);
            Thread.sleep(2000);
            Assert.assertEquals(ActualErrorMessage, ExpectedErrorMessage);
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify the Error Message", "Verified the error Message successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Error Message", "Error Verified the error Message ");
            e.printStackTrace();
        }

        return this;
    }

    public TradePadSaudiPage verifyTakeOn_errorMessage(String ExpectedErrorMessage) {
        try {
            ReportManager = new ReportManager(driver);
            String ActualErrorMessage = null;
            Thread.sleep(4000);
            ActualErrorMessage = driver.element().getText(TakeOnerror);
            System.out.println(ActualErrorMessage);
            Thread.sleep(2000);
            Assert.assertEquals(ActualErrorMessage, ExpectedErrorMessage);
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify the Error Message", "Verified the error Message successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Error Message", "Error Verified the error Message ");
            e.printStackTrace();
        }
        return this;
    }

    public TradePadSaudiPage verifyListType(String ListType) {
        try {
            ReportManager = new ReportManager(driver);
            String ActualListType = driver.element().getText(listType);
            System.out.println(ActualListType);
            System.out.println(ListType);
            Thread.sleep(2000);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The List Type", "Verified the List Type");
        }
        return this;
    }

    public TradePadSaudiPage verifyShariah_errorMessage(String ExpectedErrorMessage) {
        try {
            ReportManager = new ReportManager(driver);
            String ActualErrorMessage = null;
            Thread.sleep(4000);
            ActualErrorMessage = driver.element().getText(TakeOnerror);
            System.out.println(ActualErrorMessage);
            Thread.sleep(2000);
            Assert.assertEquals(ActualErrorMessage, ExpectedErrorMessage);
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify the Error Message", "Verified the error Message successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Error Message", "Error Verified the error Message ");
            e.printStackTrace();
        }
        return this;
    }

  /*  @Step("Enter stock quantity")
    public TradePadInternational enterStockQuantity(String quantity) throws Exception {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            try {
                Thread.sleep(8000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            driver.element().click(quantityInputIB);
            Thread.sleep(5000);
            driver.element().typeAppend(quantityInputIB, quantity);
            // .touch();
            Thread.sleep(2000);
            driver.element().touch().hideNativeKeyboard();
            //driver.getDriver().findElement(quantityInput).sendKeys("1");
//            driver.element().typeAppend(quantityInput, quantity)
//                    .touch();
            System.out.println("inside if");
        } else {
            driver.element().typeAppend(QuantityInputXpath, quantity);
//            driver.element().click(PlusBTNIOS).click(PlusBTNIOS);
            driver.element().touch().tap(allBuyingPowerBtn);
        }
        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }*/
}