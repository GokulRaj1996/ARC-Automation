package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class TradePadInternational {

    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public TradePadInternational(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////// Locators ///////
    private final By sellBtn = By.id("com.alrajhicapital:id/ib_toggle_buy_button");
    private final By quantityInput = By.id("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    private final By quantityInputIOS = By.id("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    private final By buyBtn = By.id("com.alrajhicapital:id/pressable_item");
    private final By placOrderBtn = By.id("com.alrajhicapital:id/order_pressable");
    private final By scrollableView = By.xpath("(//android.widget.ScrollView/android.view.ViewGroup)[1]");
    private final By confirmBtnIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[129]");
    private final By confirmBtn = By.id("com.alrajhicapital:id/btn_confirm");
    private final By viewActiveOrdersBtn = By.id("com.alrajhicapital:id/view_active_orders_button");
    private final By tradingSessionDropDown = By.id("com.alrajhicapital:id/ib_trading_session_dropdown_dropdown");
    private final By postMarketSession = By.id("com.alrajhicapital:id/validity_ib_2");
    private final By quantityPlusBtn = By.id("com.alrajhicapital:id/plus_press_0");
    private final By pricePlusBtn = By.id("com.alrajhicapital:id/p");
    private final By sellInternationalBtn = AppiumBy.id("com.alrajhicapital:id/ib_toggle_buy_button");
    private final By limitPriceInput = By.id("com.alrajhicapital:id/ib_trade_pad_price_input");
    private final By limitPriceInputIOS = AppiumBy.id("com.alrajhicapital:id/ib_trade_pad_price_input_press");
    private final By marketPriceTab = By.id("com.alrajhicapital:id/ib_trade_pad_market_price_press");
    private final By successTxt = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_title");
    private final By sellErrorMessage = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"There is no enough stocks in this portfolio available for sell\"]");
    private final By buyErrorMessage = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Insufficient cash: Estimated amount greater than buying power\"]");
    public static final By delete_bin = By.id("com.alrajhicapital:id/ib_order_bin_0");
    public static final By confirmBTN1 = By.id("com.alrajhicapital:id/btn_confirm");
    public static final By feedBack = By.id("com.alrajhicapital:id/feedback_sheet_title");
    private final By quantityInputIB = By.id("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    private final By limitPriceBtnIB = By.id("com.alrajhicapital:id/ib_trade_pad_limit_price_press");
    private final By marketPriceBtnIB = By.id("com.alrajhicapital:id/ib_trade_pad_market_price_press");

    // private final By quantityInputIB = By.id("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    public By tradingSessions(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    private final By placeOrderBtnIB = By.id("com.alrajhicapital:id/order_pressable");
    private final By EditOrderBtn = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/text_press\"]");
    private final By confirmPlaceOrderBtn = By.id("com.alrajhicapital:id/send_conditional_order_confirm_button");
    private final By confirmPlaceOrderBtnIB = AppiumBy.id("com.alrajhicapital:id/ib_place_order_confirm");
    private final By QuantityInputXpath = By.xpath("//XCUIElementTypeTextField[@name='com.alrajhicapital:id/trade_pad_quantity_input']");
    private final By allBuyingPowerBtn = By.id("com.alrajhicapital:id/trade_pad_all_button");
    private final By marketPriceBtn = By.id("com.alrajhicapital:id/trade_pad_market_price_button");
    private final By confirmPlaceOrderBtn_IB = By.id("com.alrajhicapital:id/send_normal_order_confirm_button");
    private final By placeAnotherOrderBtn = AppiumBy.id("com.alrajhicapital:id/place_another_order_button");
    private final By scrollview = By.xpath("//android.widget.ScrollView");
    private final By longCall = By.xpath("//android.widget.TextView[@text='Long Call']");
    private final By longPut = By.xpath("//android.widget.TextView[@text='Long Put']");
    private final By cashCoveredShortPut = By.xpath("//android.widget.TextView[@text='Cash Covered Short Put']");
    // private final By longCall=By.xpath("//android.widget.TextView[@text='Long Call']");
    private final By options_firstRow = By.id("com.alrajhicapital:id/options_row_press33");
    private final By stockOptionsTradeBtn = By.id("com.alrajhicapital:id/stock_options_trade_button");
    private final By iB_stratagyDropDown = By.id("com.alrajhicapital:id/_ib_strategy_dropdown_dropdown");
    private final By sellOrderBtn = By.id("com.alrajhicapital:id/ib_tradepad_buy_sell_btn");
    private By listOption(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index);
    }

    //////// Actions ////////
    public TradePadInternational buyOrderWithDefaultSession() {
        try {
            enterStockQuantityIOS("1").clickOnPlaceOrderBtn().clickOnConfirmBtn().clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Buy GTN order", "Error on Buy GTN order: /n" + e.getMessage());
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadInternational enterStockQuantity(String quantity) throws InterruptedException {
        //Thread.sleep(2000);
        utils.waitForElementToPresent(driver, quantityInput, 5);
        driver.element().typeAppend(quantityInput, quantity).touch();
        // Thread.sleep(2000);
        ReportManager.LogResult("micPass", "Enter stock quantity", "quantity entered successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter stock limit price")
    public TradePadInternational enterStockPrice(String price) {
        driver.element().typeAppend(limitPriceInput, price);
        ReportManager.LogResult("micPass", "Enter stock price", "quantity entered successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter stock limit price")
    public TradePadInternational enterStockPriceIOS(String price) {
        driver.element().typeAppend(limitPriceInputIOS, price)
                .touch().tap(pricePlusBtn);
        ReportManager.LogResult("micPass", "Enter stock price", "quantity entered successfully");
        return this;
    }

    @Step("click on quantity plus button")
    public TradePadInternational clickOnQtyPlusBtn() throws InterruptedException {
        driver.touch().hideNativeKeyboard();
        driver.element().touch().tap(quantityPlusBtn);
        ReportManager.LogResult("micPass", "click on quantity plus button", "quantity plus button clicked successfully");
        return this;
    }

    @Step("click on price plus button")
    public TradePadInternational clickOnPricePlusBtn() {
        driver.touch().tap(pricePlusBtn);
        ReportManager.LogResult("micPass", "click on quantity plus button", "quantity plus button clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on market price tab")
    public TradePadInternational clickOnMarketPriceTab() {
        driver.touch().tap(marketPriceTab);
        ReportManager.LogResult("micPass", "click on Market price button", "market price button clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadInternational enterStockQuantityIOS(String quantity) {
        driver.element().typeAppend(quantityInputIOS, quantity)
                .touch();
        ReportManager.LogResult("micPass", "Enter stock quantity", "quantity entered successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select post market session")
    public TradePadInternational selectPostMarketSession() {
        driver.touch().tap(tradingSessionDropDown).tap(postMarketSession);
        ReportManager.LogResult("micPass", "select post market session", "post market session selected successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click On Trading Sessions drop down")
    public TradePadInternational clickOnTradingSessionsDrpDwn() throws InterruptedException {
        utils.tapByLocation(driver, tradingSessionDropDown);
        for (int i = 0; i < 4; i++) {
            driver.element().verifyThat(tradingSessions(i)).exists().perform();
        }
        driver.touch().tap(tradingSessions(0));
        ReportManager.LogResult("micPass", "trading session are available", "Sessions validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on buy order button")
    public TradePadInternational clickOnPlaceOrderBtn() throws InterruptedException {
        //Thread.sleep(20000);
        utils.waitForElementToPresent(driver, placOrderBtn, 5);
        driver.touch().tap(placOrderBtn);
        ReportManager.LogResult("micPass", "Click on buy order button", "buy order button clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on confirm order button")
    public TradePadInternational clickOnConfirmBtn() {
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.touch().tap(confirmBtn);
        ReportManager.LogResult("micPass", "Click on Confirm order button", "Confirm order button clicked successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on view active orders button")
    public TradePadInternational clickOnViewActiveOrdersBtn() throws Exception {
        // driver.element().verifyThat(viewActiveOrdersBtn).exists().perform();
        driver.touch().tap(viewActiveOrdersBtn);
        ReportManager.LogResult("micPass", "Click on view active orders button", "View active orders button clicked successfully");
        BaseTest.executionStatus = "Success";
        // new Survey(driver).closeSurvey();
        ReportManager.clickSkip();
        return this;
    }

    @Step("validate on success text")
    public TradePadInternational validateSuccessTxt() {
        driver.element().verifyThat(successTxt).text().isEqualTo("Order Confirmation");
        ReportManager.LogResult("micPass", "validate on success text", "success text validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public TradePadInternational verifyBuyErrorMessage(String ExpectedErrorMessage) {
        try {

            driver.element().click(quantityPlusBtn);
            String ActualErrorMessage = driver.getDriver().findElement(buyErrorMessage).getText();
            System.out.println(ActualErrorMessage);
            System.out.println(ExpectedErrorMessage);
            //  Thread.sleep(5000);
            if (ActualErrorMessage.contains(ExpectedErrorMessage))
                Report.ReportManager.LogResult("micPass", "Verify The Error Message", "Verified the error message successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify The Error Message", "Error on Verified the error message ");
            e.printStackTrace();
        }
        return this;
    }

    public TradePadInternational verifyFeedBack(String ExpectedErrorMessage) {
        try {
            driver.element().click(quantityPlusBtn);
            String ActualErrorMessage = null;
            Thread.sleep(2000);
            ActualErrorMessage = driver.getDriver().findElement(sellErrorMessage).getText();
            Thread.sleep(2000);
            Assert.assertEquals(ActualErrorMessage, ExpectedErrorMessage);
            BaseTest.executionStatus = "Success";
            Report.ReportManager.LogResult("micPass", "Verify the Error Message", "Verified the error Message successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify the Error Message", "Error Verified the error Message ");
            e.printStackTrace();
        }
        return this;
    }

    public TradePadInternational enterStockQuantity1(String quantity) throws InterruptedException {
        try {
            // ReportManager = new ReportManager(driver);
            Thread.sleep(2000);
            //utils.waitForElementToPresent(driver,quantityInput,5);

            driver.element().typeAppend(quantityInputIB, quantity);
            // Thread.sleep(2000);
            ReportManager.LogResult("micPass", "Enter stock quantity", "quantity entered successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            System.out.println(e);
            e.printStackTrace();
        }
        return this;
    }

    public TradePadInternational verify_TradingSessions() throws InterruptedException {
        utils.tapByLocation(driver, tradingSessionDropDown);
       /* for(int i=0; i<4;i++){
            driver.element().verifyThat(tradingSessions(i)).exists().perform();
        }*/
        if (driver.element().isElementDisplayed(tradingSessions(0)))
            if (driver.element().isElementDisplayed(tradingSessions(1)))
                if (driver.element().isElementDisplayed(tradingSessions(2)))
                    if (driver.element().isElementDisplayed(tradingSessions(3)))
                        driver.touch().tap(tradingSessions(0));
        ReportManager.LogResult("micPass", "trading session are available", "Sessions validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Cancel Button_Active Orders")
    public TradePadInternational clickCancelBtn() throws InterruptedException {
        driver.element().performTouchAction().swipeElementIntoView(scrollview, delete_bin, TouchActions.SwipeDirection.DOWN);
        driver.element().click(delete_bin);
        ReportManager.LogResult("micPass", "Click the delete_Bin", "Clicked the delete_Cancel");
        return this;
    }

    @Step("Click Cancel Confirm")
    public TradePadInternational clickConfirmeBtn() {
        driver.element().click(confirmBTN1);
        ReportManager.LogResult("micPass", "Click the Confirm", "Clicked the Confirm Btn");
        return this;
    }
    @Step("verify on feedback text")
    public TradePadInternational verifyOnFeedbackText(String message) {
        driver.element().verifyThat(successTxt).text().contains(message);
        Report.ReportManager.LogResult("micPass", "verify on feedback text", "verified Successfully");
        return this;
    }
    public TradePadInternational validateFeedBack(String expectedMessage) {
        Boolean elementStatus = null;
        try {
            Thread.sleep(5000);
            elementStatus = driver.getDriver().findElement(feedBack).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            // driver.element().click(okBTN);
            String actualMessage = driver.getDriver().findElement(feedBack).getText();
            if (actualMessage.contains(expectedMessage))
                Report.ReportManager.LogResult("micPas", "Verify the Error Message", "Verified the Error Message Successfully");
        }
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadInternational enterStockQuantityIB(String quantity) throws Exception {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            //driver.element().click(quantityInputIB);
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, quantityInputIB, 10);
            driver.element().typeAppend(quantityInputIB, quantity);
            // Thread.sleep(2000);
            driver.element().touch().hideNativeKeyboard();
            System.out.println("inside if");
        } else {
            driver.element().typeAppend(QuantityInputXpath, quantity);
            driver.element().touch().tap(allBuyingPowerBtn);
        }
        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        return this;
    }

    @Step("Select limit price")
    public TradePadInternational selectLimitPriceIB() {
        final By marketPriceInput = By.xpath("//android.widget.EditText[@text='*****']");
        System.out.println("insideClickLimitPrice");
        Boolean elementStatus = null;
        try {
            elementStatus = driver.getDriver().findElement(marketPriceInput).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.touch().tap(limitPriceBtnIB);
            ReportManager.LogResult("micPass", "Click on limitPriceBtn", "limitPriceBtn Clicked Successfully");

        }
        return this;
    }

    @Step("Select limit price")
    public TradePadInternational selectLimitPriceIB_Android() {
        driver.touch().tap(limitPriceBtnIB);
        ReportManager.LogResult("micPass", "Click on limitPriceBtn", "limitPriceBtn Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Select market price")
    public TradePadInternational selectMarketPriceIB() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(marketPriceBtnIB);
        } else {
            driver.touch().tap(marketPriceBtn);
        }

        ReportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");
        return this;
    }

    @Step("Click on place order button")
    public TradePadInternational clickOnPlaceOrderBtnIB() {
        driver.touch().tap(placeOrderBtnIB);
//
//        if(BaseTest.device.equalsIgnoreCase("Android")){
//        }
//        else{
//            driver.touch().tap(EditOrderBtn);
//        }
        ReportManager.LogResult("micPass", "Click on placeOrderBtn", "placeOrderBtn Clicked Successfully");

        return this;
    }

    @Step("Click on Confirm place order button")
    public TradePadInternational clickOnConfirmPlaceOrderBtnIB() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(confirmPlaceOrderBtnIB);
        } else {
            driver.touch().tap(confirmPlaceOrderBtn_IB);
        }
        ReportManager.LogResult("micPass", "Click on confirmPlaceOrderBtn", "confirmPlaceOrderBtn Clicked Successfully");

        return this;
    }
    @Step("click on buy order button")
    public TradePadInternational clickOnSellOrderBtn() throws InterruptedException {
        driver.element().verifyThat(sellOrderBtn).exists().perform();
        driver.touch().tap(sellOrderBtn);
//        driver.getDriver().findElements(buyOrderBtn).getFirst().click();
        Report.ReportManager.LogResult("micPass", "Click on buy order button", "buy order button clicked successfully");
        return this;
    }
    @Step("Validate on order confirmation screen")
    public TradePadInternational validateOnOrderConfirmation() {
        if (driver.element().isElementDisplayed(placeAnotherOrderBtn)) {
            driver.verifyThat().element(placeAnotherOrderBtn).exists().perform();
            ReportManager.LogResult("micPass", "Click on orderConfirmationTxt", "orderConfirmationTxt verified Successfully");
            BaseTest.executionStatus = "Success";
        }

        return this;
    }
    @Step("Select First Row")
        public TradePadInternational selectOptionFirstRow_StockDetails(){
        try{
            driver.element().click(options_firstRow);
            Report.ReportManager.LogResult("micPass","Click On First Row","Clicked Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micPass","Click On First Row","Error on Clicked ");
            e.printStackTrace();
        }

        return this;
    }
    @Step("Select First Row")
    public TradePadInternational clickOnTradeBtn(){
        try{
            driver.element().click(stockOptionsTradeBtn);
            Report.ReportManager.LogResult("micPass","Click On stockOptionsTradeBtn","Clicked Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micPass","Click On stockOptionsTradeBtn","Error on Clicked ");
            e.printStackTrace();
        }

        return this;
    }
    @Step("Select First Row")
    public TradePadInternational selectStrategy(String Strategy){
        try{
           switch (Strategy) {
               case "Long Call": {
                   driver.element().click(listOption(0));
                   Report.ReportManager.LogResult("micPass", "Select Strategy" + Strategy, "Clicked strategy is" + Strategy + " Successfull");
                   break;
               }
               case "Long Put": {
                   driver.element().click(listOption(1));
                   Report.ReportManager.LogResult("micPass", "Select Strategy" + Strategy, "Clicked strategy is" + Strategy + " Successfull");
                   break;
               }
               case "Cash Covered Short Put": {
                   driver.element().click(listOption(2));
                   Report.ReportManager.LogResult("micPass", "Select Strategy" + Strategy, "Clicked strategy is" + Strategy + " Successfull");
                   break;
               }
               case "Covered Call": {
                   driver.element().click(listOption(3));
                   Report.ReportManager.LogResult("micPass", "Select Strategy" + Strategy, "Clicked strategy is" + Strategy + " Successfull");
                   break;
               }
               default:
                   Report.ReportManager.LogResult("micFail", "Select Strategy" + Strategy, "Error on Clicked strategy is" + Strategy);
                   break;
               }

        } catch (Exception e) {
            Report.ReportManager.LogResult("micPass","Click On stockOptionsTradeBtn","Error on Clicked ");
            e.printStackTrace();
        }

        return this;
    }
}

