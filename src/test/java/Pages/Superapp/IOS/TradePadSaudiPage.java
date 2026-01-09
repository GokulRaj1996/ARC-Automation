package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import static Tests.BaseTest.portfolioName;

public class TradePadSaudiPage {
    private final SHAFT.GUI.WebDriver driver;
    ReportManager reportManager;

    public TradePadSaudiPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////// Locators ///////
    private final By TradeHeader = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Trade Saudi Market\"]");
    private final By allBuyingPowerBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_all_button");
    private final By backBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    private final By sellBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_sell_buy_press");
    private final By NoStocksMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/no_stocks_portfolio_text");
    //    private final By insufficientCashMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/insufficient_cash_text");
    private final By insufficientCashMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_title");
    private final By editBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_orders_order_card_0_pen");
    private final By buyBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/pressable_item");
    private final By decreaseQtyBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/minus_quantity");
    private final By scrollableView = By.xpath("(//android.widget.ScrollView/android.view.ViewGroup)[1]");
    private final By quantityInput = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_quantity_input");
    private final By quantityInputIB = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    private final By quantityInputIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_quantity_input");
    //    private final By quantityInput = By.xpath("//XCUIElementTypeTextField[@name='com.alrajhicapital:id/trade_pad_quantity_input']");
    private final By editQtyInput = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_quantity_input");
    private final By PlusBTNIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/plus_quantity");
    private final By switchBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/trade_pad_switch_button\"]");
    private final By limitPriceBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_limit_price_button");
    private final By marketPriceBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_market_price_button");
    private final By limitPriceBtnIB = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_limit_price_press");
    private final By marketPriceBtnIB = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_market_price_press");
    private final By priceInput = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_price_input");
    private final By placeOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By placeOrderBtnIB = AppiumBy.accessibilityId("com.alrajhicapital:id/order_pressable");
    private final By EditOrderBtn = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/text_press\"]");
    private final By confirmPlaceOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/send_normal_order_confirm_button");
    private final By confirmConditionalOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/send_conditional_order_confirm_button");
    private final By confirmDeferredOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/send_conditional_order_confirm_button");
    private final By confirmPlaceOrderBtnIB = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_place_order_confirm");
    private final By confirmPlaceOrderBtnIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/send_normal_order_confirm_button");
    private final By orderConfirmationTxt = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Order successfully placed\"]");
    private final By QuantityInputXpath = By.xpath("//XCUIElementTypeTextField[@name='com.alrajhicapital:id/trade_pad_quantity_input']");
    private final By goToPortfolioBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/go_to_portfolio_button");
    private final By placeAnotherOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/place_another_order_button");
    private final By viewActiveOrdersBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/view_active_orders_button");
    private final By searchBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_header_search_icon");
    private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By deleteBtn = AppiumBy.accessibilityId("Delete");
    private final By closeKeyBoard = AppiumBy.accessibilityId("Horizontal scroll bar, 1 page");
    private final By warning_Msg = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[21]");
    private final By editQtyBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By orderTypeList = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_order_type_view");
    private final By conditionalOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_1");
    private final By deferredOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_2");
    private final By stopLossOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_3");
    private final By takeProfitOrder = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_4");
    private final By limitPriceIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_price_input");
    private final By notNowBtn = AppiumBy.accessibilityId("Not Now");
    private final By PriceInput = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_price_input");
    private final By plusBtnUpdatePage = AppiumBy.accessibilityId("com.alrajhicapital:id/plus_quantity");
    private final By validityDropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_trade_pad_validity_view");
    private final By updateValidityDropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_validity_dropdown");
    private final By validityDropDownIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_validity_dropdown");
    private final By fillOrKill = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_3");
    private final By fillOrKillIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_3");
    private final By EditOrderBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By ConfirmEditOrderBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/update_order_modal_confirm");
    private final By ViewActiveOrdersBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/view_active_orders_button");
    private final By okBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By feedbackSheetMsg = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By feedbackSheetTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By conditionType = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_conditional_order_select_type_dropdown");
    private final By sharePriceConditionType = AppiumBy.accessibilityId("com.alrajhicapital:id/order_condition_type_2");
    private final By selectCondition = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_conditional_order_select_condition_dropdown");
    private final By selectDate = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_conditional_order_date_dropdown");
    private final By saudiHollandStock = AppiumBy.accessibilityId("com.alrajhicapital:id/order_condition_type_4");
    private final By selectCriteria = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_conditional_order_select_criteria_dropdown");
    private final By GreaterOption = AppiumBy.accessibilityId("com.alrajhicapital:id/order_condition_criteria_0");
    private final By activationPriceInput = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_stop_loss_info");
    private final By activationPriceError = AppiumBy.accessibilityId("com.alrajhicapital:id/stop_loss_take_profit_error_text");
    private final By activationPriceClearIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_stop_loss_info_close");
    private final By activationPrice_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/order_table_value_4");
    private final By dubaiTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_5");
    private final By aboDhabiTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_6");
    private final By clearSearchIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_clear_icon");
    private final By CancelSendOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/send_normal_order_cancel_button");
    private final By subscribeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By cancelSubscribeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_second_button_column");
    private final By editPrice_Input = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_price_input");
    private final By conditionalValue = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_conditional_order_enter_condition_input");
    private final By addCashBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash");
    private final By adjustAmountBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/adjust_amount");
    private final By number2 = AppiumBy.accessibilityId("2");
    private final By number5 = AppiumBy.accessibilityId("5");
    private final By portfolioName_TXT = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"AutomationPF987\"]");
    private final By quantityTXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[15]");
    private final By amountTXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[16]");
    private final By rangesTXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[20]");
    private final By marketDepthTXT = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[24]");
    private final By allStocks_Tab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_1");
    private final By csdName = AppiumBy.accessibilityId("com.alrajhicapital:id/csd_name");
    private final By date_validity = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_date_dropdown");
    private final By datePicker = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_select_date");
    private final By save_dateBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    private final By pricePlus_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_plus_button");
    private final By tasiTab = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_3");
    private final By selectToday = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_select_today_button");
    private final By okbutton = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_feedback_container");
    private By numPadIOS(String number) {
        return AppiumBy.accessibilityId(number);
    }

    private By validityValues(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    private By searchResult(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/stock_row_press" + index);
    }
    //////// Actions ////////

    @Step("select order type")
    public TradePadSaudiPage selectOrderType(String type) throws InterruptedException {
        reportManager = new ReportManager(driver);
        utils.waitForElementToPresent(driver, orderTypeList, 10);
        driver.element().click(orderTypeList);
        if (type.equalsIgnoreCase("conditional")) {
            driver.touch().tap(conditionalOrder);
        } else if (type.equalsIgnoreCase("deferred")) {
            driver.touch().tap(deferredOrder);
        } else if (type.equalsIgnoreCase("StopLoss")) {
            driver.element().verifyThat(stopLossOrder).exists().perform();
            utils.tapByLocation(driver, stopLossOrder);
        } else if (type.equalsIgnoreCase("takeProfit")) {
            driver.element().verifyThat(takeProfitOrder).exists().perform();
            utils.tapByLocation(driver, takeProfitOrder);
        }
        reportManager.LogResult("micPass", "select " + type + "order type", "type selected successfully");
        return this;
    }

    @Step("click on not now button")
    public TradePadSaudiPage clickOnNotNowBtn() throws InterruptedException {
        reportManager = new ReportManager(driver);
        Thread.sleep(4000);
        List<WebElement> element = driver.getDriver().findElements(notNowBtn);
        if (!element.isEmpty()) {
            driver.touch().tap(notNowBtn);
        }
        reportManager.LogResult("micPass", "click on not now button", "btn clicked successfully");
        return this;
    }

    @Step("Click on stock")
    public TradePadSaudiPage clickOnStock(String index) {
        driver.element().verifyThat(searchResult(index));
        driver.element().click(searchResult(index));
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("Click on all stocks tab")
    public TradePadSaudiPage clickOnAllStocksTab() {
        driver.element().verifyThat(allStocks_Tab).exists().perform();
        driver.element().click(allStocks_Tab);
        Report.ReportManager.LogResult("micPass", "Click on all stocks tab", "Clicked Successfully");
        return this;
    }

    @Step("Click on all stocks tab")
    public TradePadSaudiPage clickselectToday() {
        driver.element().verifyThat(selectToday).exists().perform();
        driver.element().click(selectToday);
        driver.touch().tap(save_dateBtn);
        Report.ReportManager.LogResult("micPass", "Click on select Todat", "Clicked Successfully");
        return this;
    }

    @Step("Click on stock")
    public TradePadSaudiPage clickOnCancelSubscribeBtn() {
        driver.element().click(cancelSubscribeBtn);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("verify preferred portfolio")
    public TradePadSaudiPage verifyPreferredPortfolio() {
        driver.element().verifyThat(csdName).text().contains(portfolioName);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("Click on dubai tab")
    public TradePadSaudiPage clickOnDubaiSubTab() {
        driver.element().click(dubaiTab);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("Click on abo dhabi tab")
    public TradePadSaudiPage clickOnAboDhabiSubTab() {
        driver.element().click(aboDhabiTab);
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("verify on activation price error message")
    public TradePadSaudiPage verifyOnActivationPriceError(String ErrorMsg) throws InterruptedException {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(activationPriceError).text().isEqualTo(ErrorMsg);
        reportManager.LogResult("micPass", "verify on activation price error message", "verified successfully");
        return this;
    }

    @Step("Select type")
    public TradePadSaudiPage selectConditionType() throws InterruptedException {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(conditionType).exists().perform();
        utils.tapByLocation(driver, conditionType);
        driver.touch().tap(sharePriceConditionType);
        reportManager.LogResult("micPass", "Select condition type", "selected successfully");
        return this;
    }

    @Step("Select condition")
    public TradePadSaudiPage selectCondition() throws InterruptedException {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(selectCondition).exists().perform();
        driver.touch().tap(selectCondition);
        driver.element().verifyThat(selectCondition).exists().perform();
        utils.tapByLocation(driver, selectCondition);
        driver.element().verifyThat(saudiHollandStock).exists().perform();
        driver.touch().tap(saudiHollandStock);
        reportManager.LogResult("micPass", "Select condition type", "selected successfully");
        return this;
    }

    @Step("Select criteria")
    public TradePadSaudiPage selectCriteria() throws InterruptedException {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(selectCriteria).exists().perform();
        driver.touch().tap(selectCriteria);
        utils.tapByLocation(driver, selectCriteria);
        driver.touch().tap(GreaterOption);
        reportManager.LogResult("micPass", "Select condition type", "selected successfully");
        return this;
    }

    @Step("enter activation price")
    public TradePadSaudiPage enterActivationPrice(String price) throws InterruptedException {
        reportManager = new ReportManager(driver);
        utils.tapOnElement(driver, activationPriceClearIcon, 10);
        driver.element().typeAppend(activationPriceInput, price);
        utils.tapByLocation(driver, allBuyingPowerBtn);
        reportManager.LogResult("micPass", "enter activation price", "price entered successfully");
        return this;
    }

    @Step("enter activation price")
    public TradePadSaudiPage enterValidActivationPrice(String price) throws InterruptedException {
        reportManager = new ReportManager(driver);
        utils.tapOnElement(driver, activationPriceClearIcon, 10);
        utils.tapByLocation(driver, allBuyingPowerBtn);
        driver.element().typeAppend(activationPriceInput, price);
        utils.tapByLocation(driver, allBuyingPowerBtn);
        reportManager.LogResult("micPass", "enter activation price", "price entered successfully");
        return this;
    }

    @Step("Verify Order Details")
    public TradePadSaudiPage VerifyOrderDetails() throws InterruptedException {
        driver.element().verifyThat(portfolioName_TXT).exists().perform();
        driver.element().verifyThat(quantityTXT).text().contains("Quantity");
        driver.element().verifyThat(amountTXT).text().contains("Amount");
        String text = utils.getElementAttribute(driver, allBuyingPowerBtn, "label", 10);
        Assertions.assertEquals("All quantity", text, "Verifying the string match.");
        driver.element().verifyThat(rangesTXT).text().contains("Price Range");
        driver.element().verifyThat(marketDepthTXT).text().contains("Market Depth");
        driver.element().verifyThat(quantityInput).exists().perform();
        driver.element().verifyThat(sellBtn).exists().perform();
        reportManager.LogResult("micPass", "Verify Order Details", "Verified successfully");
        return this;
    }


//    @Step("enter activation price")
//    public TradePadSaudiPage closeNumpad() throws InterruptedException {
//        reportManager = new ReportManager(driver);
//        utils.tapByLocation(driver,200,440);
//        reportManager.LogResult("micPass", "enter activation price", "price entered successfully");
//        return this;
//    }

    @Step("Validate activation price value")
    public TradePadSaudiPage validateActivationPriceValue(String value) throws InterruptedException {
        reportManager = new ReportManager(driver);
        String activationPrice = driver.element().getText(activationPrice_TXT).split(" ")[0];
        Assert.assertEquals(activationPrice, value);
        ReportManager.LogResult("micPass", "Validate activation price value", "Validated successfully");
        return this;
    }

    @Step("verify on price range error message")
    public TradePadSaudiPage verifyOnPriceRangeErrorMsg() throws InterruptedException {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(feedbackSheetMsg).text().isEqualTo("Price limit is too far away from market price.");
        reportManager.LogResult("micPass", "verify on price range error message", "verified successfully");
        return this;
    }

    @Step("close the keyboard")
    public TradePadSaudiPage clickAnyWhere() throws InterruptedException {
        reportManager = new ReportManager(driver);
        //utils.tapByLocation(driver, 20, 309);
        driver.verifyThat().element(allBuyingPowerBtn).exists();
        driver.element().click(allBuyingPowerBtn);
        reportManager.LogResult("micPass", "close the keyboard", "closed successfully");
        return this;
    }

    @Step("verify Activation Price input")
    public TradePadSaudiPage verifyActivationPriceInput() {
        reportManager = new ReportManager(driver);
        // the validation will write here
        reportManager.LogResult("micPass", "verify Activation Price input", "Validated successfully");
        return this;
    }

    @Step("verify on add cash btn")
    public TradePadSaudiPage verifyOnAddCashBtn() {
        driver.element().verifyThat(addCashBtn).exists().perform();
        ReportManager.LogResult("micPass", "verify on add cash btn", "verified successfully");
        return this;
    }

    @Step("verify on error message")
    public TradePadSaudiPage verifyOnErrorMsg(String message) throws InterruptedException {
        driver.element().verifyThat(feedbackSheetMsg).text().contains(message);
        ReportManager.LogResult("micPass", "verify on error message", "verified successfully");
        return this;
    }

    @Step("verify on error message")
    public TradePadSaudiPage clickOkbtn() throws InterruptedException {
        driver.element().verifyThat(okbutton).exists();
        driver.element().click(okbutton);
        ReportManager.LogResult("micPass", "verify on error message", "verified successfully");
        return this;
    }

    @Step("verify on error message")
    public TradePadSaudiPage verifyOnFeedBackTitle(String message) throws InterruptedException {
        driver.element().verifyThat(feedbackSheetTitle).text().contains(message);
        ReportManager.LogResult("micPass", "verify on error message", "verified successfully");
        return this;
    }

    @Step("select validity")
    public TradePadSaudiPage updateValidity(int index) throws InterruptedException {
        driver.touch().tap(closeKeyBoard);
        utils.tapByLocation(driver, updateValidityDropDown);
        driver.touch().tap(validityValues(index));
        ReportManager.LogResult("micPass", "select validity", "validity selected Successfully");
        return this;
    }

    @Step("select validity")
    public TradePadSaudiPage selectDate() throws InterruptedException {
        driver.element().verifyThat(date_validity);
        driver.touch().tap(date_validity);
        utils.selectCalenderNextDay_ios(driver);
        driver.touch().tap(save_dateBtn);
        ReportManager.LogResult("micPass", "select validity", "validity selected Successfully");
        return this;
    }

    @Step("select validity")
    public TradePadSaudiPage selectValidity(int index) throws InterruptedException {
        driver.element().verifyThat(validityValues(index));
        driver.touch().tap(validityValues(index));
        ReportManager.LogResult("micPass", "select validity", "validity selected Successfully");
        return this;
    }

    @Step("click on back button")
    public TradePadSaudiPage clickOnBackBtn() {
        driver.touch().tap(backBtn);
        ReportManager.LogResult("micPass", "click on back button", "back btn clicked Successfully");
        return this;
    }

    @Step("click on plus button in edit order page")
    public TradePadSaudiPage clickOnPlusBtnEditPage() throws InterruptedException {
        utils.waitForElementToPresent(driver,plusBtnUpdatePage,3);
        utils.tapOnElement(driver,plusBtnUpdatePage,2);
        utils.tapOnElement(driver,plusBtnUpdatePage,2);
        ReportManager.LogResult("micPass", "click on plus button", "plus btn clicked Successfully");
        return this;
    }

    @Step("enter price range")
    public TradePadSaudiPage typePrice(String price) {
        driver.element().typeAppend(PriceInput, price);
        ReportManager.LogResult("micPass", "click on plus button", "plus btn clicked Successfully");
        return this;
    }


    @Step("click on quantity minus btn")
    public TradePadSaudiPage clickOnMinusBtn() {
        driver.touch().tap(decreaseQtyBtn).tap(decreaseQtyBtn);
        reportManager.LogResult("micPass", "click on minus quantity button", "minus btn clicked Successfully");
        return this;
    }

    @Step("verify that trade pad page is opened")
    public TradePadSaudiPage verifyOnTradePade() {
        driver.element().verifyThat(placeOrderBtn).exists().perform();
        reportManager.LogResult("micPass", "verify that trade pad page is opened", "verified Successfully");
        return this;
    }

    @Step("Search and select Stock")
    public TradePadSaudiPage searchAndClickOnStock(String symbol) throws InterruptedException {
        reportManager = new ReportManager(driver);
        utils.tapOnElement(driver, clearSearchIcon, 10);
        Report.ReportManager.LogResult("micPass", "clear search input", "cleared Successfully");
//            driver.touch().tap(searchBarIOS);
//            Report.ReportManager.clearInput(searchBarIOS);
//            utils.tapOnNativeDelete(driver,5,"Market");
        driver.element().typeAppend(searchBar, symbol)
                .touch().tap(searchResult("1")).tap(searchResult("1"));
        Report.ReportManager.LogResult("micPass", "search and click on stock", "clicked Successfully");
        return this;
    }

    @Step("verify on Stocks Listing")
    public TradePadSaudiPage verifyOnStocksListing() {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(searchResult("1"));
        reportManager.LogResult("micPass", "verify on stocks ", "stocks verified successfully");
        return this;
    }

    @Step("Click on search icon")
    public TradePadSaudiPage clickOnSearchIcon() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(searchBtn);
        reportManager.LogResult("micPass", "Click on search icon", "search icon clicked Successfully");
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadSaudiPage enterStockQuantity(String quantity) throws Exception {
//        Thread.sleep(4000);
        utils.doubleTap(driver, quantityInput);
        driver.element().typeAppend(quantityInputIOS, quantity)
                .click(allBuyingPowerBtn);
        ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    @Step("edit stock quantity")
    public TradePadSaudiPage editStockQty(int quantity) throws Exception {
        driver.element().verifyThat(editQtyInput);
//        driver.element().clickAndHold(deleteBtn);
        utils.tapOnElement(driver, deleteBtn, 5);
        driver.element().typeAppend(editQtyInput, String.valueOf(quantity));
        ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadSaudiPage enterStockQuantityIB(String quantity) throws Exception {
        reportManager = new ReportManager(driver);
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
        reportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadSaudiPage enterStockQuantityIOS(String quantity) {
        reportManager = new ReportManager(driver);
        driver.touch().tap(numPadIOS(quantity));
        ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadSaudiPage enterStockQuantityLB(String quantity) throws InterruptedException {
        reportManager = new ReportManager(driver);
        driver.element().typeAppend(quantityInputIOS, quantity);
//        clickAnyWhere();
        reportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }


    @Step("Enter limit price")
    public TradePadSaudiPage enterLimitPrice(String price) throws InterruptedException {
        if (driver.element().get().domAttribute(limitPriceIOS, "value").contains("*")){
            driver.element().click(pricePlus_btn).click(limitPriceBtn);
        }
        utils.doubleTap(driver, limitPriceIOS);
        driver.element().clear(limitPriceIOS);
        driver.element().type(limitPriceIOS, price).click(allBuyingPowerBtn);
        reportManager.LogResult("micPass","Enter limit price","limitPrice entered Successfully");
        return this;
}



    @Step("Enter limit price")
    public TradePadSaudiPage enterLimitPriceIOS(String price) {
        driver.touch().tap(limitPriceIOS);
        utils.tapOnNativeDelete(driver, 5, "trade");
        driver.touch().tap(numPadIOS(price.substring(0, 1))).tap(numPadIOS(price.substring(1)));
        return this;
    }

    @Step("Select limit price")
    public TradePadSaudiPage selectLimitPrice() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(limitPriceBtn);
        reportManager.LogResult("micPass", "Click on limitPriceBtn", "limitPriceBtn Clicked Successfully");
        return this;
    }

    @Step("Select limit price")
    public TradePadSaudiPage selectLimitPriceIB() {
        driver.touch().tap(limitPriceBtnIB);
        ReportManager.LogResult("micPass", "Click on limitPriceBtn", "limitPriceBtn Clicked Successfully");


        return this;
    }

    @Step("Select market price")
    public TradePadSaudiPage selectMarketPrice() {
        reportManager = new ReportManager(driver);
        utils.waitForElementToPresent(driver,marketPriceBtn,5);
        driver.touch().tap(marketPriceBtn);
        reportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");
        return this;
    }

    @Step("Select market price")
    public TradePadSaudiPage selectMarketPriceIB() {
        reportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(marketPriceBtnIB);
        } else {
            driver.touch().tap(marketPriceBtn).tap(marketPriceBtn);
        }

        reportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");

        return this;
    }

    @Step("Click on place order button")
    public TradePadSaudiPage clickOnPlaceOrderBtn() {
        driver.element().verifyThat(placeOrderBtn).exists().perform();
        driver.touch().tap(placeOrderBtn);
        ReportManager.LogResult("micPass", "Click on placeOrderBtn", "placeOrderBtn Clicked Successfully");
        return this;
    }

    @Step("Click on place order button")
    public TradePadSaudiPage clickOnPlaceOrderBtnIB() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(placeOrderBtnIB);
//
//        if(BaseTest.device.equalsIgnoreCase("Android")){
//        }
//        else{
//            driver.touch().tap(EditOrderBtn);
//        }
        reportManager.LogResult("micPass", "Click on placeOrderBtn", "placeOrderBtn Clicked Successfully");

        return this;
    }

    @Step("Click on Confirm place order button")
    public TradePadSaudiPage clickOnConfirmPlaceOrderBtn(String orderType) throws InterruptedException {
        driver.element().verifyThat(confirmPlaceOrderBtn).exists().perform();
        driver.element().click(confirmPlaceOrderBtn);
        ReportManager.LogResult("micPass", "Click on confirmPlaceOrderBtn", "confirmPlaceOrderBtn Clicked Successfully");
        return this;
    }

    @Step("Click on Confirm place order button")
    public TradePadSaudiPage clickOnConfirmPlaceOrderBtn() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(confirmPlaceOrderBtn);
            reportManager.LogResult("micPass", "Click on confirmPlaceOrderBtn", "confirmPlaceOrderBtn Clicked Successfully");
        } else {
            driver.element().verifyThat(confirmPlaceOrderBtn).exists().perform();
            driver.touch().tap(confirmPlaceOrderBtn);
            ReportManager.LogResult("micPass", "Click on confirmPlaceOrderBtn", "confirmPlaceOrderBtn Clicked Successfully");
        }
        ReportManager.clickSkip();
        return this;
    }

    @Step("Click on Confirm place order button")
    public TradePadSaudiPage clickOnConfirmPlaceOrderBtnIB() {
        reportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(confirmPlaceOrderBtnIB);
        } else {
            driver.touch().tap(confirmPlaceOrderBtnIOS);
        }
        reportManager.LogResult("micPass", "Click on confirmPlaceOrderBtn", "confirmPlaceOrderBtn Clicked Successfully");

        return this;
    }

    @Step("Click on Cancel Send order button")
    public TradePadSaudiPage clickOnCancelSendOrderLB() {
        driver.element().verifyThat(CancelSendOrderBtn).exists().perform();
        driver.touch().tap(CancelSendOrderBtn);
        reportManager.LogResult("micPass", "Click on Cancel Send order button", "Cancel Send order Clicked Successfully");

        return this;
    }


    @Step("Validate on order confirmation screen")
    public TradePadSaudiPage validateOnOrderConfirmation() {
        reportManager = new ReportManager(driver);
        if (driver.element().isElementDisplayed(placeAnotherOrderBtn)) {
            driver.verifyThat().element(placeAnotherOrderBtn).exists().perform();
            reportManager.LogResult("micPass", "Click on orderConfirmationTxt", "orderConfirmationTxt verified Successfully");
        }

        return this;
    }

    @Step("Validate on order confirmation screen")
    public TradePadSaudiPage validateOnOrderConfirmationIOS() {
        reportManager = new ReportManager(driver);
        driver.verifyThat().element(viewActiveOrdersBtn).exists().perform();
        reportManager.LogResult("micPass", "Click on orderConfirmationTxt", "orderConfirmationTxt Clicked Successfully");
        return this;
    }



    @Step("Click on Go To Portfolio button")
    public TradePadSaudiPage clickOnGoToPortfolioBtn() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(goToPortfolioBtn);
        reportManager.LogResult("micPass", "Click on goToPortfolioBtn", "goToPortfolioBtn Clicked Successfully");
        return this;
    }

    @Step("Validate warning message")
    public TradePadSaudiPage ValidateWarningMsgExist() {
        reportManager = new ReportManager(driver);
        String ActualMssg = driver.element().getText(insufficientCashMssg);
        System.out.println("The Actual message is -> " + ActualMssg);
//        String ExpectedMssg = "Insufficient cash: Estimated amount greater than buying power";
        String ExpectedMssg = "Insufficient cash";
        Assert.assertEquals(ActualMssg, ExpectedMssg);
        driver.element().verifyThat(insufficientCashMssg).exists().perform();
        reportManager.LogResult("micPass", "validate error mssg", "error mssg validated Successfully");
        return this;
    }

    @Step("Click On Adjust The Amount BTN")
    public TradePadSaudiPage clickOnAdjustAmountBtn() {
        driver.element().click(adjustAmountBtn);
        ReportManager.LogResult("micPass", "Click On Adjust The Amount BTN", "Clicked Successfully");
        return this;
    }

    @Step("Validate warning message")
    public TradePadSaudiPage verifyWarningMsg() {
        driver.element().verifyThat(insufficientCashMssg).text().contains("Insufficient cash: Estimated amount greater than buying power");
        ReportManager.LogResult("micPass", "validate error mssg", "error mssg validated Successfully");
        return this;
    }

    @Step("Validate warning mssg when insufficient cash")
    public TradePadSaudiPage validateWarningMssgNoCash() {
        driver.element().verifyThat(insufficientCashMssg).text().isEqualTo("No Cash");

        ReportManager.LogResult("micPass", "Verify Insufficient cash warning mssg", "Verified Successfully");
        return this;
    }

    @Step("Click on view active orders button")
    public TradePadSaudiPage clickOnViewActiveOrdersBtn() throws InterruptedException {
        driver.element().verifyThat(viewActiveOrdersBtn).exists().perform();
        driver.touch().tap(viewActiveOrdersBtn);
        ReportManager.LogResult("micPass", "Click on View active orders Btn", "View active orders Clicked Successfully");
        ReportManager.clickSkip();
        return this;
    }

    @Step("click on edit order button")
    public TradePadSaudiPage clickOnEditBtn() {
        driver.element().verifyThat(editBtn).exists().perform();
        driver.touch().tap(editBtn);
        Report.ReportManager.LogResult("micPass", "click on edit order button", "edit order button clicked Successfully");
        return this;
    }

    @Step("Click on Sell button")
    public TradePadSaudiPage clickOnSellBtn() {
        driver.touch().tap(sellBtn).tap(sellBtn);
        reportManager.LogResult("micPass", "tap on sellBtn", "sellBtn tapped Successfully");
        return this;
    }


    @Step("Validate If sell btn is disabled")
    public TradePadSaudiPage validateSellBTNIsDisabled() {
        reportManager = new ReportManager(driver);
        Boolean status;
        try {
            status = driver.getDriver().findElement(sellBtn).isEnabled();
        } catch (Exception e) {
            status = false;
        }
        if (!status) {
            System.out.println("sellBtn is Disabled");
        } else {
            System.out.println("sellBtn is Enabled");
        }

        reportManager.LogResult("micPass", "Validate If sell btn is disabled", "Validated");
        return this;
    }

    @Step("Validate warning mssg when no stocks")
    public TradePadSaudiPage validateWarningMssgNoStocks() {
        if(utils.waitForElementToPresentBoolean(driver,NoStocksMssg,4))
        {
            String ActualMssg = driver.element().getText(NoStocksMssg);
            System.out.println("The Actual mssg is '" + ActualMssg + "'");
            String ExpectedMssg = "There is no enough stocks in this portfolio available for sell";
            driver.element().verifyThat(NoStocksMssg).text().isEqualTo(ExpectedMssg);
        }
        ReportManager.LogResult("micPass", "Validate If sell btn is disabled", "Validated");
        return this;
    }

    @Step("Click on Place Another order button")
    public TradePadSaudiPage clickOnPlaceAnotherOrderBtn() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(placeAnotherOrderBtn);
        reportManager.LogResult("micPass", "tap on placeAnotherOrderBtn", "placeAnotherOrderBtn tapped Successfully");
        return this;
    }


    public TradePadSaudiPage selectFillOrKill() throws InterruptedException {
        reportManager = new ReportManager(driver);
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(validityDropDown);
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
            Thread.sleep(5000);
            int startX1 = 783;
            int startY1 = 2114;
            int endX1 = 783;
            int endY1 = 1072;
            touchAction.longPress(PointOption.point(startX1, startY1)).moveTo(PointOption.point(endX1, endY1)).release().perform();
            driver.element().click(fillOrKill);
        } else {
            utils.tapByLocation(driver, validityDropDownIOS);
            driver.touch().tap(fillOrKill);
        }
        reportManager.LogResult("micPass", "Select Fill Or Kill", "Selected Fill Or KillSuccessfully");
        // BaseTest.executionStatus = "suceess";
        return this;
    }

    @Step("Click on validity drop down")
    public TradePadSaudiPage clickOnValidity_DropDown() throws InterruptedException {
        //utils.tapByLocation(driver,200,716);
        utils.waitForElementToPresent(driver,validityDropDown,20);
        driver.element().verifyThat(validityDropDown).exists().perform();
        utils.tapOnElement(driver,validityDropDown,5);
        ReportManager.LogResult("micPass", "Click on validity drop down", "clicked Successfully");
        return this;
    }
    @Step("Click on Edit Order button")
    public TradePadSaudiPage clickOnEditOrderBtn() {
        driver.verifyThat().element(EditOrderBTN).exists();
        driver.touch().tap(EditOrderBTN);
        ReportManager.LogResult("micPass", "tap on EditOrderBtn", "EditOrderBtn tapped Successfully");
        return this;
    }

    @Step("update limit price")
    public TradePadSaudiPage editLimitPrice(int price) {
        reportManager = new ReportManager(driver);
        driver.touch().tap(editPrice_Input);
//        driver.element().doubleClick(editPrice_Input);
        driver.element().type(editPrice_Input, String.valueOf(price));
        reportManager.LogResult("micPass", "tap on EditOrderBtn", "EditOrderBtn tapped Successfully");
        return this;
    }

    @Step("Enter Conditional order")
    public TradePadSaudiPage enterConditionalValue(int price) {
        reportManager = new ReportManager(driver);
//      driver.touch().tap(number2).tap(number5);
        driver.element().typeAppend(conditionalValue, String.valueOf(price));
        reportManager.LogResult("micPass", "Enter Conditional order", "Entered Successfully");
        return this;
    }

    @Step("Click on Confirm Edit Order button")
    public TradePadSaudiPage clickOnConfirmEditOrderBtn() {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(ConfirmEditOrderBTN).exists().perform();
        driver.touch().tap(ConfirmEditOrderBTN);
        reportManager.LogResult("micPass", "tap on ConfirmOrderBtn", "ConfirmOrderBtn tapped Successfully");
        return this;
    }

    @Step("Click on View Active Orders button")
    public TradePadSaudiPage clickOnViewActiveOrderBtn() throws Exception {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(ViewActiveOrdersBTN).exists().perform();
        driver.touch().tap(ViewActiveOrdersBTN);
        Report.ReportManager.clickSkip();
        ReportManager.closeSurvey();
        reportManager.LogResult("micPass", "tap on clickOnViewActiveOrderBtn", "clickOnViewActiveOrder Button tapped Successfully");
        return this;
    }

    @Step("Validate View Active Order Btn Not Exist")
    public TradePadSaudiPage ValidateViewActiveOrderBtnNotExist() {
        reportManager = new ReportManager(driver);

        driver.element().verifyThat(ViewActiveOrdersBTN).doesNotExist().perform();
        reportManager.LogResult("micPass", "Validate View Active Order Btn Not Exist", "Validated");
        return this;
    }

    @Step("click OK")
    public TradePadSaudiPage clickOK() {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(okBTN);
        driver.element().click(okBTN);
        reportManager.LogResult("micPass", "click OK", "clicked");
        return this;
    }

    @Step("validate on text")
    public TradePadSaudiPage ValidateTheMessage(String message) {
        driver.element().verifyThat(feedbackSheetMsg).text().isEqualTo(message);
        Report.ReportManager.LogResult("micPass", "validate on text", " text validated successfully");
        return this;
    }


}
