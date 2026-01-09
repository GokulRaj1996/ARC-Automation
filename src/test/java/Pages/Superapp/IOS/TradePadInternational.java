package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class TradePadInternational {
    private SHAFT.GUI.WebDriver driver;
    ReportManager reportManager;

    public TradePadInternational(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////// Locators ///////
    private final By sellBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_toggle_buy_button");
    private final By quantityInput = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    private final By quantityInputIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    private final By quantityInputtrader = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_quantity_input");
    private final By buyBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/pressable_item");
    private final By placOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/order_pressable");
    private final By placOrderTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By buyOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_tradepad_buy_sell_btn");
    private final By sellOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_tradepad_buy_sell_btn");
    private final By scrollableView = By.xpath("(//android.widget.ScrollView/android.view.ViewGroup)[1]");
    private final By confirmBtnIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[129]");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_place_order_confirm");
    private final By confirmBtnTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_place_order_confirm");
    private final By viewActiveOrdersBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/view_active_orders_button");
    private final By tradingSessionDropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trading_session_view");
    private final By postMarketSession = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_2");
    private final By quantityPlusBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/plus_press_0");
    private final By pricePlusBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/p");
    private final By pricevalue = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_price_input_press");
    private final By sellInternationalBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_toggle_buy_button");
    private final By limitPriceInput = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_price_input");
    private final By limitPriceTrader = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_price_input");
    private final By limitPriceInputIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_price_input_press");
    private final By marketPriceTab = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_market_price_press");
    private final By markettrader = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_market_price_button");
    private final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By insufficient = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By insufficientTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_trade_pad_warning");
    private final By subTitleMessg = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By portfolioAmount = AppiumBy.xpath("//*[@label=\"Buying Power USD\"]");
    private final By okBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By keyDelete = AppiumBy.accessibilityId("Delete");
    private final By keyNumTwo = AppiumBy.accessibilityId("2");
//    private final By sellOrderBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/sell_order");
//    private final By keyNumTwo = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_place_order_confirm");

    private By tradingSessions(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    private By searchResult(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/stock_row_press" + index);
    }

    private By listOption(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index);
    }

    //////// Actions ////////
    public TradePadInternational buyOrderWithDefaultSession() {
        try {
            reportManager = new ReportManager(driver);
            enterStockQuantityIOS("1").clickOnPlaceOrderBtn().clickOnConfirmBtn().clickOnViewActiveOrdersBtn();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Buy GTN order", "Error on Buy GTN order: /n" + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }

    public TradePadInternational buyOrderTrader() {
        try {
            reportManager = new ReportManager(driver);
            enterStockQuantityTrader("1").selectMarketPrice().clickOnPlaceOrderTrader().clickOnConfirmTrader().clickOnViewActiveOrdersBtn();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Buy GTN order", "Error on Buy GTN order: /n" + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }

    @Step("click on sell btn")
    public TradePadInternational clickOnSellBtn() {
        driver.element().verifyThat(sellBtn).exists().perform();
        driver.element().click(sellBtn);
        Report.ReportManager.LogResult("micPass", "click on sell btn", "clicked Successfully");
        return this;
    }

    @Step("remove and enter new quantity")
    public TradePadInternational enterQuantity() {
        driver.element().click(keyDelete);
        driver.element().click(keyNumTwo);
        Report.ReportManager.LogResult("micPass", "remove and enter new quantity", "clicked Successfully");
        return this;
    }

    @Step("verify on portfolio amount")
    public TradePadInternational verifyOnPortfolioAmount(String text) {
        driver.element().verifyThat(portfolioAmount).text().contains(text);
        Report.ReportManager.LogResult("micPass", "verify on portfolio amount", "verified Successfully");
        return this;
    }

    @Step("Click on stock")
    public TradePadInternational clickOnStock(String index) {
        driver.element().verifyThat(searchResult(index));
        driver.element().click(searchResult(index));
        Report.ReportManager.LogResult("micPass", "Click on international tab", "international tab Clicked Successfully");
        return this;
    }

    @Step("verify on insufficient text")
    public TradePadInternational verifyInsufficientTxt() {
       /* int count =driver.element().getElementsCount(insufficientTxt);
        if(count == 0){
            driver.assertThat().element(successTxt).exists().perform();
        }*/
        driver.assertThat().element(insufficientTxt).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify on insufficient text", "verified Successfully");
        return this;
    }

    @Step("verify on feedback text")
    public TradePadInternational verifyOnFeedbackText(String message) {
        driver.element().verifyThat(successTxt).text().contains(message);
        Report.ReportManager.LogResult("micPass", "verify on feedback text", "verified Successfully");
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadInternational enterStockQuantity(String quantity) throws InterruptedException {
//        driver.element().click(quantityInput);
        utils.doubleTap(driver,quantityInput);
        driver.element().typeAppend(quantityInput, quantity);
        Report.ReportManager.LogResult("micPass", "Enter stock quantity", "quantity entered successfully");
        return this;
    }

    @Step("Enter stock limit price")
    public TradePadInternational enterStockPrice(String price) {
        reportManager = new ReportManager(driver);
        driver.element().type(limitPriceInput, price)
                .touch().tap(pricePlusBtn);
        Report.ReportManager.LogResult("micPass", "Enter stock price", "quantity entered successfully");
        return this;
    }

    @Step("Enter stock limit price")
    public TradePadInternational enterStockPriceTrader(String price) {
        driver.element().type(limitPriceInput, price)
                .touch().tap(pricePlusBtn);
        Report.ReportManager.LogResult("micPass", "Enter stock price", "quantity entered successfully");
        return this;
    }

    @Step("Enter stock limit price")
    public TradePadInternational enterStockPriceIOS(String price) throws InterruptedException {
//        driver.element().touch().tap(limitPriceInputIOS);
//        utils.tapOnNativeDelete(driver, 5, "Trade");
        utils.doubleTap(driver,limitPriceInputIOS);
        driver.element().typeAppend(limitPriceInputIOS, price);
        Report.ReportManager.LogResult("micPass", "Enter stock price", "quantity entered successfully");
        return this;
    }

    @Step("click on quantity plus button")
    public TradePadInternational clickOnQtyPlusBtn() {
        reportManager = new ReportManager(driver);
        driver.element().touch().tap(quantityPlusBtn);
        Report.ReportManager.LogResult("micPass", "click on quantity plus button", "quantity plus button clicked successfully");
        return this;
    }

    @Step("click on price plus button")
    public TradePadInternational clickOnPricePlusBtn() {
        reportManager = new ReportManager(driver);
        driver.verifyThat().element(pricevalue).exists();
        String currentValue = driver.element().get().domAttribute(pricevalue,"label");
        System.out.println(currentValue);
        double value = Double.parseDouble(currentValue);
        double increasedValue = value + 1.00;
        System.out.println(increasedValue);
        driver.element().typeAppend(pricevalue, String.format("%.2f", increasedValue));
        Report.ReportManager.LogResult("micPass", "click on quantity plus button", "quantity plus button clicked successfully");
        return this;
    }

    @Step("click on market price tab")
    public TradePadInternational clickOnMarketPriceTab() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(marketPriceTab);
        Report.ReportManager.LogResult("micPass", "click on Market price button", "market price button clicked successfully");
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadInternational enterStockQuantityIOS(String quantity) {
        driver.element().typeAppend(quantityInputIOS, quantity)
                .touch();
        Report.ReportManager.LogResult("micPass", "Enter stock quantity", "quantity entered successfully");
        return this;
    }

    @Step("Enter stock quantity")
    public TradePadInternational enterStockQuantityTrader(String quantity) {
        reportManager = new ReportManager(driver);
        driver.element().typeAppend(quantityInputtrader, quantity)
                .touch();
        Report.ReportManager.LogResult("micPass", "Enter stock quantity", "quantity entered successfully");
        return this;
    }

    @Step("Select market price")
    public TradePadInternational selectMarketPrice() {
        reportManager = new ReportManager(driver);
        driver.touch().tap(markettrader).tap(markettrader);
        reportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");
        return this;
    }

    @Step("Select post market session")
    public TradePadInternational selectPostMarketSession() throws InterruptedException {
        driver.element().click(tradingSessionDropDown);
        utils.tapByLocation(driver,tradingSessionDropDown);
        driver.touch().tap(postMarketSession);
        Report.ReportManager.LogResult("micPass", "select post market session", "post market session selected successfully");
        return this;
    }

    @Step("click On Trading Sessions drop down")
    public TradePadInternational clickOnTradingSessionsDrpDwn() throws InterruptedException {
        utils.tapByLocation(driver, tradingSessionDropDown);
        for (int i = 0; i < 4; i++) {
            driver.element().verifyThat(tradingSessions(i)).exists().perform();
        }
        driver.touch().tap(tradingSessions(0));
        Report.ReportManager.LogResult("micPass", "trading session are available", "Sessions validated successfully");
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
    @Step("click on buy order button")
    public TradePadInternational clickOnPlaceOrderBtn() throws InterruptedException {
        driver.element().verifyThat(buyOrderBtn).exists().perform();
        driver.touch().tap(buyOrderBtn);
//        driver.getDriver().findElements(buyOrderBtn).getFirst().click();
        Report.ReportManager.LogResult("micPass", "Click on buy order button", "buy order button clicked successfully");
        return this;
    }

    @Step("click on buy order button")
    public TradePadInternational clickOnPlaceOrderTrader() throws InterruptedException {
        reportManager = new ReportManager(driver);
        Thread.sleep(20000);
        driver.touch().tap(placOrderTrader);
        Report.ReportManager.LogResult("micPass", "Click on buy order button", "buy order button clicked successfully");
        return this;
    }

    @Step("click on confirm order button")
    public TradePadInternational clickOnConfirmBtn() {
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.touch().tap(confirmBtn);
        Report.ReportManager.LogResult("micPass", "Click on Confirm order button", "Confirm order button clicked successfully");
        return this;
    }


    @Step("click on confirm order button")
    public TradePadInternational clickOnOK(){
        reportManager = new ReportManager(driver);
        driver.element().verifyThat(okBTN).exists().perform();
        driver.touch().tap(okBTN);
        Report.ReportManager.LogResult("micPass","Click on OK button","OK button clicked successfully");
        return this;
    }
    @Step("click on confirm order button")
    public TradePadInternational clickOnConfirmTrader() {
        driver.element().verifyThat(confirmBtnTrader).exists().perform();
        driver.touch().tap(confirmBtnTrader);
        Report.ReportManager.LogResult("micPass", "Click on Confirm order button", "Confirm order button clicked successfully");
        return this;
    }

    @Step("click on view active orders button")
    public TradePadInternational clickOnViewActiveOrdersBtn() throws InterruptedException {
        driver.element().verifyThat(viewActiveOrdersBtn).exists().perform();
        driver.touch().tap(viewActiveOrdersBtn);
        ReportManager.clickSkip();
        Report.ReportManager.LogResult("micPass", "Click on view active orders button", "View active orders button clicked successfully");
        return this;
    }

    @Step("validate on success text")
    public TradePadInternational validateSuccessTxt() {
        driver.element().verifyThat(successTxt).text().isEqualTo("Order Confirmation");
        Report.ReportManager.LogResult("micPass", "validate on success text", "success text validated successfully");
        return this;
    }

    @Step("validate on text")
    public TradePadInternational ValidateTheMessage(String message) {
        driver.element().verifyThat(subTitleMessg).text().isEqualTo(message);
        Report.ReportManager.LogResult("micPass", "validate on text", " text validated successfully");
        return this;
    }

    @Step("Select First Row")
    public Pages.Superapp.IOS.TradePadInternational selectStrategy(String Strategy){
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
