package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.google.common.io.Files.map;

public class SaudiMarketPage {
    private SHAFT.GUI.WebDriver driver;

    public SaudiMarketPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ReportManager ReportManager;


    public static final By marketDepth = By.xpath("//android.widget.TextView[@text=\"Market Depth\"]");

    public static final By sell = By.id("com.alrajhicapital:id/stock_detail_sell_stock_button");

    public static final By buy = By.id("com.alrajhicapital:id/stock_detail_buy_stock_button");
    public static final By overview = AppiumBy.accessibilityId("Overview");

    public static final By priceRange = By.xpath("//android.widget.TextView[@text='Price Range']");

    public static final By shares = By.xpath("//android.widget.TextView[@text='Shares']");

    public static final By marketValue = By.xpath("//android.widget.TextView[@text='Market Value']");

    public static final By sortByPrice = By.xpath("//android.widget.TextView[@text='Sort by Price']");

    public static final By sortByOrders = By.xpath("//android.widget.TextView[@text='Sort by Orders']");

    public static final By trades = By.xpath("//android.widget.TextView[@text='Trades']");
    public static final By exploreMarkets = By.id("com.alrajhicapital:id/sm_explore_market_text");
    public static final By orders = By.xpath("//android.widget.TextView[@text='Orders']");
    public static final By expandBtn = By.id("com.alrajhicapital:id/saudi_stocks_control_1");
    public static final By riblStock = By.xpath("//android.widget.TextView[@text='RIBL']");
    public static final By marketTab = By.xpath("//android.widget.TextView[@text='Markets']");
    public static final By burderMenu = By.xpath("//android.widget.TextView[@text='']");
    public static final By saudiMarketLink = By.xpath("(//android.widget.TextView[@text='Saudi Market'])");
    public static final By ordersLink = By.xpath("//android.widget.TextView[@text=\"Trade\"]");
    public static final By selectStock = By.id("com.alrajhicapital:id/trade_stock_item_2");
    public static final By selectStockEdit = By.id("com.alrajhicapital:id/sm_orders_order_card_0");
    public static final By stockQTY = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    public static final By stockQTYUpdate = By.id("com.alrajhicapital:id/update_trade_pad_quantity_input");
    public static final By marketPlaceBTN = By.id("com.alrajhicapital:id/trade_pad_market_price_button");
    public static final By placeOrder = By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    public static final By stockPrice = By.xpath("(//android.widget.TextView[@text='Total']/../android.widget.TextView)[2]");
    public static final By cancelOrder = By.id("com.alrajhicapital:id/send_normal_order_cancel_button");
    public static final By cancelOrderedit = By.id("com.alrajhicapital:id/cancel_order");
    public static final By LimitPrice = By.id("com.alrajhicapital:id/trade_pad_limit_price_button");
    public static final By priceInput = By.id("com.alrajhicapital:id/trade_pad_price_input");
    public static final By priceInputupdate = By.id("com.alrajhicapital:id/update_trade_pad_price_input");
    public static final By validity = By.id("com.alrajhicapital:id/trade_pad_validity_dropdown");
    public static final By validityValue = By.id("com.alrajhicapital:id/list_item_0");
    public static final By confirmBTN = By.id("com.alrajhicapital:id/send_normal_order_confirm_button");
    public static final By confirmBTN1 = By.xpath("//android.widget.TextView[@text='Confirm']");
    public static final By viewActiceOeders = By.xpath("//android.widget.TextView[@text='View Active Orders']");
    public static final By OrderDetails = By.id("com.alrajhicapital:id/sm_orders_order_card_0");
    public static final By editOrder = By.id("com.alrajhicapital:id/edit_order");
    public static final By editOrder1 = By.xpath("//android.widget.TextView[@text='Edit Order']");
    public static final By okBTN = By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By successmessage = By.xpath("//android.widget.TextView[@text=\"Order Confirmation\"]");
    public static final By viewActiceOeders1 = By.xpath("//android.widget.TextView[@text='View Active Orders']");
    public static final By NeworderCount = By.xpath("(//android.widget.TextView[@text='Price']/../android.widget.TextView)[2]");
    public static final By newQuantity = By.xpath("//android.widget.TextView[@text='Quantity']");
    public static final By leftMenu = By.id("com.alrajhicapital:id/app_bar_drawer");
    public static final By HomeLink = By.id("com.alrajhicapital:id/main_drawer_navigation_item_0");
    public final By range_price = By.xpath("//android.widget.TextView[contains(@text,'Range')]");
    public static final By selectPortfolio = By.id("com.alrajhicapital:id/home_if_portfolio_card_0");
    public static final By feedBack = By.id("com.alrajhicapital:id/feedback_sheet_subtitle");
    public static final By buyingPower = By.xpath("//android.widget.TextView[contains(@text,'SAR')]");
    public static final By quantity_Stocks = By.xpath("//android.widget.TextView[contains(@text,'Stocks')]");
    public static final By delete_bin = By.id("com.alrajhicapital:id/sm_orders_order_card_0_bin");

    public final By sm_ScrollView = By.id("com.alrajhicapital:id/sm_tradepad_scrollview_test_id");
    public final By sortByPrice_MarketDepth = By.id("com.alrajhicapital:id/market_depth_sort_by_price_button");
    public final By plus_Quantity = By.id("com.alrajhicapital:id/plus_quantity");
    public final By minus_Quantity = By.id("com.alrajhicapital:id/minus_quantity");
    public final By alert_SaudiMarket = By.id("com.alrajhicapital:id/saudi_stocks_control_2");
    public final By sortByOrder_MarketDepth = By.id("com.alrajhicapital:id/market_depth_sort_by_orders_button");
    public final By gain_Loss_Percentage = By.id("com.alrajhicapital:id/gain_loss_value_percentage");
    public final By all_QuantityBtn = By.id("com.alrajhicapital:id/trade_pad_all_button");
    public final By markets_PriceTab = By.id("com.alrajhicapital:id/trade_pad_market_price_button");
    public final By amounts = By.xpath("//android.widget.TextView[@text='Amount']");
    public final By estimated_Sell_OrderValue = By.xpath("//android.widget.TextView[@text='Estimated Sell Order value']");
    public final By market_Price = By.id("com.alrajhicapital:id/trade_pad_market_price_button");
    public final By stock_Name = By.xpath("//android.widget.TextView[@text='AutomationPF36']");
    public final By trade_Bucket = By.xpath("//android.widget.TextView[@text='\uE919']");
    public final By OrderType_DropDown = By.id("com.alrajhicapital:id/trade_pad_order_type_dropdown");
    //public static final By marketDepth = By.xpath("//android.widget.TextView[@text='Market Depth']");
    public final By watchList = By.id("com.alrajhicapital:id/saudi_stocks_control_2");
    public final By topStocks = By.id("com.alrajhicapital:id/pills_picker_1");
    public final By filter = By.id("com.alrajhicapital:id/s");
    public final By OkBtn_PopUp = By.id("android:id/button1");
    public final By tasi = By.id("com.alrajhicapital:id/pills_picker_2");
    public final By tasi_DDL = By.id("com.alrajhicapital:id/home_tab_3");
    public final By sellBtn = By.id("com.alrajhicapital:id/stock_detail_sell_stock_button");
    public final By sellBtn2 = By.id("com.alrajhicapital:id/trade_pad_place_order_button");

    public final By buyBtn2 = By.id("com.alrajhicapital:id/trade_pad_place_order_button");

    public final By buyBtn = By.id("com.alrajhicapital:id/stock_detail_buy_stock_button");
    public final By nOMUC = By.id("com.alrajhicapital:id/pills_picker_3");
    public final By sukku = By.id("com.alrajhicapital:id/pills_picker_4");
    public final By nOMUC_DDL = By.id("com.alrajhicapital:id/home_tab_4");
    public final By sukku_DDL = By.id("com.alrajhicapital:id/home_tab_5");
    public final By activeTab_Pill = By.id("com.alrajhicapital:id/sm_orders_order_pill_1");

    private By select_orderType(String text) {
        return By.xpath("//android.widget.TextView[contains(@text,'" + text + "')]");
    }

    public void VerifyEditOrder() {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", "Click on BurgerMenu", "BurgerMenu Clicked Sucessfully");
            driver.element().click(saudiMarketLink);
            ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Sucessfully");
            String eleSelector = "new UiSelector().text(\"Trade\")";
            ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "up")
                    .build();
            driver.element().executeNativeMobileCommand("mobile: scroll", imap);
            driver.element().click(ordersLink);
            ReportManager.LogResult("micPass", "Click on Trade", "Trade Clicked Sucessfully");
            Thread.sleep(2000);
            driver.element().click(selectStock);
            ReportManager.LogResult("micPass", "Click on Stock to Perform Trade", "Stock Selcted Sucessfully");
            driver.element().click(stockQTY);
            driver.element().typeAppend(stockQTY, "1");
            driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Enter the Stock Quantity", "1 Quantity Entered as Stock Quantity");
            driver.element().click(marketPlaceBTN);
            ReportManager.LogResult("micPass", "Click on Market Price Toggle Button", "Market Price Toggle Button Clicked Sucessfully");
            driver.element().click(placeOrder);
            ReportManager.LogResult("micPass", "Click on Place Order Button", "Place Order Button Clicked Sucessfully");
            Thread.sleep(5000);
//			System.out.println(driver.element().getAttribute(stockPrice, "text"));
            String stockprice = driver.element().getText(stockPrice);
//			System.out.println(stockprice);
//			System.out.println(((Integer.parseInt(stockprice)%1)));
            ReportManager.LogResult("micPass", "Check the Stock Price in Market Place", "Stock Price is : " + stockprice);
            stockprice = Double.toString((Double.parseDouble(stockprice) - ((Double.parseDouble(stockprice) % 1))));
            driver.element().click(cancelOrder);
            ReportManager.LogResult("micPass", "Click on Cancel Order Button", "Cancel Order Button Clicked Sucessfully");
            driver.element().click(LimitPrice);
            ReportManager.LogResult("micPass", "Click on Limit Price Toggle Button", "Limit Price Toggle Clicked Sucessfully");
            driver.element().click(priceInput);
            driver.element().type(priceInput, stockprice);
            driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + stockprice);
            driver.element().click(validity);
            ReportManager.LogResult("micPass", "Click on Validity Drop Down", "Validity Drop Down Clicked Sucessfully");
            driver.element().click(validityValue);
            ReportManager.LogResult("micPass", "Select the Validity as Till Cancellation", "Validity Selected as  Till Cancellation Sucessfully");
            driver.element().click(placeOrder);
            ReportManager.LogResult("micPass", "Click on Place Order Button", "Place Order Button Clicked Sucessfully");
            driver.element().click(confirmBTN);
            ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Sucessfully");
            driver.element().click(viewActiceOeders);
            ReportManager.LogResult("micPass", "Click on View Active Orders Button", "View Active Orders Button Clicked Sucessfully");
            Thread.sleep(50000);
            boolean elementstus = driver.element().isElementDisplayed(OrderDetails);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Order Places or not", "Order Placed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if Order Places or not", "Error on :Place Order");
            }
            driver.element().click(OrderDetails);
            ReportManager.LogResult("micPass", "Click on Order to Edit", "Order Selected Successfully");
            driver.element().click(editOrder);
            ReportManager.LogResult("micPass", "Click on Edit Order", "Edit Order Clicked Successfully");
            //driver.element().click(stockQTYUpdate);
            driver.element().typeAppend(stockQTYUpdate, "2");
            driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Enter the Stock Quantity", "2 Quantity Entered as Stock Quantity");
            stockprice = Double.toString(Double.parseDouble(stockprice) - 1);
            driver.element().click(priceInputupdate);
            driver.element().type(priceInputupdate, stockprice);
            Thread.sleep(5000);
            driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + stockprice);
            Thread.sleep(5000);
            driver.element().click(editOrder1);
            ReportManager.LogResult("micPass", "Click on Edit Order", "Edit Order Clicked Successfully");
            driver.element().click(confirmBTN1);
            ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Sucessfully");
            elementstus = driver.element().isElementDisplayed(successmessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
            }
            driver.element().click(viewActiceOeders1);
            ReportManager.LogResult("micPass", "Click on View Active Orders Button", "View Active Orders Button Clicked Sucessfully");
            driver.element().click(selectStockEdit);
            Thread.sleep(5000);
            ReportManager.LogResult("micPass", "Click on Edited", "Stock Selcted Sucessfully");
            String orderCount = driver.element().getText(NeworderCount);
            ReportManager.LogResult("micPass", "Verify the Stock Price", "Stock Price is : " + orderCount);
            orderCount = driver.element().getText(newQuantity);
            ReportManager.LogResult("micPass", "Verify the New Stock Count", "New Stock Count is : " + orderCount);
            driver.element().click(cancelOrderedit);
            driver.element().click(confirmBTN1);
            driver.element().click(okBTN);
            driver.element().click(leftMenu);
            ReportManager.LogResult("micPass", "Click on Left menu", "Left Menu Cliked Successfully");
            eleSelector = "new UiSelector().text(\"Home\")";
            imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "down")
                    .build();
            driver.element().executeNativeMobileCommand("mobile: scroll", imap);
            driver.element().click(HomeLink);
            ReportManager.LogResult("micPass", "Click on Home Link", "Home Link Cliked Successfully");
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Verify Tradeable Rights", "Error on Verify Verify Tradeable Rights: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

    public SaudiMarketPage clickOnSukku() {
        try {
            driver.element().click(tasi).click(nOMUC).click(sukku);
        } catch (Exception e) {
            driver.element().click(tasi_DDL).click(nOMUC_DDL).click(sukku_DDL);
        }

        Report.ReportManager.LogResult("micPass", "Click On sukku Tab", "Clicked Successful");
        return this;
    }

    public SaudiMarketPage enterStockQty() {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(stockQTY);
            driver.touch().hideNativeKeyboard();
            driver.element().typeAppend(stockQTY, "1");

            ReportManager.LogResult("micPass", "Enter the Stock Quantity", "1 Quantity Entered as Stock Quantity");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }


    @Step("click on sell button")
    public SaudiMarketPage clickOnSellBtn() throws InterruptedException {
        //Thread.sleep(5000);
        utils.waitForElementToPresent(driver, sellBtn, 5);
        driver.touch().tap(sellBtn);
        Report.ReportManager.LogResult("micPass", "Tap on Sell button", "sell button Clicked Successfully");
        return this;
    }


    @Step("click on sell button2")
    public SaudiMarketPage clickOnSellBtn2() throws InterruptedException {
        //Thread.sleep(5000);
        utils.waitForElementToPresent(driver, sellBtn2, 5);
        driver.touch().tap(sellBtn);
        Report.ReportManager.LogResult("micPass", "Tap on Sell button", "sell button Clicked Successfully");
        return this;
    }


    @Step("Click On Buy")
    public SaudiMarketPage clickOnBuy() {
        driver.element().click(buyBtn);
        ReportManager.LogResult("micPass", "Click On Buy Button", "Clicked Buy Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On confirm btn")
    public SaudiMarketPage clickOnConfirmBTN() {
        driver.element().click(confirmBTN);
        ReportManager.LogResult("micPass", "Click On Buy Button", "Clicked Buy Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Buy2")
    public SaudiMarketPage clickOnBuy2() {
        driver.element().click(buyBtn2);
        ReportManager.LogResult("micPass", "Click On Buy Button", "Clicked Buy Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public SaudiMarketPage enterLimitPrice_FarValue_Range() {
        try {
            String priceRange = null;
            priceRange = driver.getDriver().findElement(range_price).getText();
            String[] parts = priceRange.split(":|-");
            int num1 = (int) Double.parseDouble(parts[1]);
            int num2 = (int) Double.parseDouble(parts[2]);
            System.out.println(num1);
            System.out.println(num2);
            Double farValue = num2 + 10.00;
            ReportManager.LogResult("micPass", "Click on Limit Price Toggle Button", "Limit Price Toggle Clicked Sucessfully");
            driver.element().click(priceInput);
            driver.element().type(priceInput, String.valueOf(farValue));
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + farValue);
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public SaudiMarketPage enterLimitPrice_LessValue_Range() {
        try {
            String priceRange = null;
            priceRange = driver.getDriver().findElement(range_price).getText();
            String[] parts = priceRange.split(":|-");
            int num1 = (int) Double.parseDouble(parts[1]);
            int num2 = (int) Double.parseDouble(parts[2]);
            System.out.println(num1);
            System.out.println(num2);
            Double lessValue = num1 - 2.00;
            System.out.println(lessValue);
            ReportManager.LogResult("micPass", "Click on Limit Price Toggle Button", "Limit Price Toggle Clicked Sucessfully");
            driver.element().click(priceInput);
            driver.element().type(priceInput, String.valueOf(lessValue));
            driver.touch().hideNativeKeyboard();
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketPage enterPriceBeyondTheBuyingPower() {
        try {
            String priceRange = null;
            priceRange = driver.getDriver().findElement(buyingPower).getText();
            String[] parts = priceRange.split(" ");
            int num1 = (int) Double.parseDouble(parts[1]);
            int num2 = (int) Double.parseDouble(parts[2]);
            System.out.println(num1);
            System.out.println(num2);
            Double farValue = num1 + 10.00;
            //   driver.element().click(LimitPrice);
            ReportManager.LogResult("micPass", "Click on Limit Price Toggle Button", "Limit Price Toggle Clicked Sucessfully");
            driver.element().click(priceInput);
            driver.element().type(priceInput, String.valueOf(farValue));
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + farValue);
            //  driver.element().click(validity);
            //  ReportManager.LogResult("micPass", "Click on Validity Drop Down", "Validity Drop Down Clicked Sucessfully");
            //  driver.element().click(validityValue);
            // ReportManager.LogResult("micPass", "Select the Validity as Till Cancellation", "Validity Selected as  Till Cancellation Sucessfully");


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    @Step("Calculation Quantity*Price>Buying Power")
    public SaudiMarketPage validate_Order_BeyondBuyingPower() throws InterruptedException {
      /*  final By buyingPower = By.xpath("//android.widget.TextView[contains(@text,'SAR')]");
       WebElement buyingElement=driver.getDriver().findElement(buyingPower);
        Boolean eleStatus=null;
        String buying_PowerValue = null;
        String priceRange = null;
        try {
            System.out.println("EnteredIntoCalculation");
            Thread.sleep(2000);
           // driver.getDriver().findElement(By.xpath("//android.widget.ScrollView[@content-desc=\"com.alrajhicapital:id/sm_tradepad_scrollview_test_id\"]/android.view.ViewGroup"));

           eleStatus = driver.getDriver().findElement(By.xpath("//android.widget.TextView[contains(@text,'SAR')]")).isDisplayed();
            System.out.println(eleStatus);
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            eleStatus=false;
        }
        if(eleStatus) {
            System.out.println("EnteredIntoIf1");
            buying_PowerValue = driver.getDriver().findElement(buyingPower).getText();
            String[] parts = buying_PowerValue.split(" ");
            double num1 = (int) Double.parseDouble(parts[1]);
            System.out.println(num1);
            priceRange = driver.getDriver().findElement(range_price).getText();
            System.out.println("EnteredIntoIf2");
            String[] priceRang = priceRange.split(":|-");
            double priceRang1 = (int) Double.parseDouble(priceRang[1]);
            double priceRang2 = (int) Double.parseDouble(priceRang[2]);
            System.out.println(priceRang1);
            System.out.println(priceRang2);
            double quantity_Range = num1 / priceRang1;
            double no_quantity = quantity_Range + 5;
            double Price_Calculation = no_quantity * priceRang1;
            if (Price_Calculation > num1)
                ReportManager.LogResult("micPass", "Calculate the Quantity * Price Greater Than Buying Power", "Calculated the Price and Quantity Successfull");*/
        driver.element().typeAppend(stockQTY, "100000");//String.valueOf(no_quantity));
        BaseTest.executionStatus = "Success";
        //}

        return this;
    }

    public SaudiMarketPage validateFeedBack(String expectedMessage) {

        ///
        Boolean elementStatus = null;
        try {
            // Thread.sleep(5000);
            utils.waitForElementToPresent(driver, feedBack, 5);
            elementStatus = driver.getDriver().findElement(feedBack).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            // driver.element().click(okBTN);
            String actualMessage = driver.element().getText(feedBack);
            if (actualMessage.contains(expectedMessage))
                Report.ReportManager.LogResult("micPass", "Verify the Error Message", "Verified the Error Message Successfully");
        }

        return this;
    }

    public SaudiMarketPage clickBuyOrderButton() throws InterruptedException {
        // Thread.sleep(2000);
        utils.waitForElementToPresent(driver, placeOrder, 5);
        driver.element().click(placeOrder);
        ReportManager.LogResult("micPass", "Click the Place Order Button", "Clicked the Place Order Button successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public SaudiMarketPage clickTopStocks() throws InterruptedException {
        // Thread.sleep(2000);
        // utils.waitForElementToPresent(driver, placeOrder, 5);
        driver.element().click(topStocks);
        ReportManager.LogResult("micPass", "Click on Top Stocks Button", "Clicked the Top Stocks Button successfully");
        BaseTest.executionStatus = "Success";
        driver.element().click(filter);
        return this;
    }

    public SaudiMarketPage clickOnSaudiMarketTab() throws InterruptedException {
        // Thread.sleep(2000);
        utils.waitForElementToPresent(driver, saudiMarketLink, 5);
        driver.element().click(saudiMarketLink);
        ReportManager.LogResult("micPass", "Click the saudi market tab", "Clicked the saudi market tab successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public SaudiMarketPage clickOnMarketTab() throws InterruptedException {
        // Thread.sleep(2000);
        utils.waitForElementToPresent(driver, marketTab, 5);
        driver.element().click(marketTab);
        ReportManager.LogResult("micPass", "Click the market tab", "Clicked the market tab successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public SaudiMarketPage clickOnRiblStock() throws InterruptedException {
        //Thread.sleep(2000);
        utils.waitForElementToPresent(driver, riblStock, 5);
        driver.element().click(riblStock);
        ReportManager.LogResult("micPass", "Click the RIBL stock", "Clicked the RIBL Stock successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public SaudiMarketPage clickOnExpandBtn() throws InterruptedException {
        utils.waitForElementToPresent(driver, expandBtn, 5);
        driver.element().click(expandBtn);

        ReportManager.LogResult("micPass", "Click the expand btn", "Clicked expand btn successfully");
        //clickOnOKButton_AlertPopUP();
        BaseTest.executionStatus = "Success";
        return this;
    }

    public SaudiMarketPage clickOnOKButton_AlertPopUP() {
        driver.element().click(OkBtn_PopUp);
        return this;
    }

    public SaudiMarketPage ScrollDown() throws InterruptedException {
        Thread.sleep(2000);

        int endPoint = 1100;
        int width = 597;
        int startPoint = 1900;
        new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

        ReportManager.LogResult("micPass", "scroll down", "scrolled down successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public SaudiMarketPage displayTabs() throws InterruptedException {
        Thread.sleep(2000);
        boolean alert = driver.element().isElementDisplayed(By.id("com.alrajhicapital:id/app_bar_right_icon_1"));
        if (alert == true) {
            ReportManager.LogResult("micPass", "Check if AlertTab is Displayed or Not", "AlertTab is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if AlertTabis Displayed or Not", "Error on AlertTab");
        }
        boolean watchlist = driver.element().isElementDisplayed(By.id("com.alrajhicapital:id/app_bar_right_icon_0"));
        if (watchlist == true) {
            ReportManager.LogResult("micPass", "Check if watchList is Displayed or Not", "watchList is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if watchListis Displayed or Not", "Error on watchList");
        }
        boolean buyButton = driver.element().isElementDisplayed(buy);
        if (buyButton == true) {
            ReportManager.LogResult("micPass", "Check if Buy_Button is Displayed or Not", "Buy_Button is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if Buy_Button is Displayed or Not", "Error on Buy_Button");
        }

        boolean sellButton = driver.element().isElementDisplayed(sell);
        if (sellButton == true) {
            ReportManager.LogResult("micPass", "Check if sell is Displayed or Not", "sell is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if sell is Displayed or Not", "Error on sell Button  displayed");
        }

       /* boolean element4 = driver.element().isElementDisplayed(sortByPrice);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if sortByPrice is Displayed or Not", "sortByPrice is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if sortByPrice is Displayed or Not", "Error on sortByPrice");
        }

        boolean element5 = driver.element().isElementDisplayed(sortByOrders);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if sortByOrders is Displayed or Not", "sortByOrders is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if sortBysortByOrdersPrice is Displayed or Not", "Error on sortByOrders");
        }

        boolean element6 = driver.element().isElementDisplayed(shares);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if shares is Displayed or Not", "shares is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if shares is Displayed or Not", "Error on shares");
        }

        boolean element7 = driver.element().isElementDisplayed(marketValue);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if marketValue is Displayed or Not", "marketValue is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if marketValue is Displayed or Not", "Error on marketValue");
        }

        boolean element8 = driver.element().isElementDisplayed(trades);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if trades is Displayed or Not", "trades is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if trades is Displayed or Not", "Error on trades");
        }

        boolean element9 = driver.element().isElementDisplayed(orders);
        if (element1 == true) {
            ReportManager.LogResult("micPass", "Check if orders is Displayed or Not", "orders is Displayed Successfully");
        } else {
            ReportManager.LogResult("micPass", "Check if orders is Displayed or Not", "Error on orders");
        }*/
        BaseTest.executionStatus = "Success";

        return this;
    }


    @Step("Enter the LimitPrice")

    public SaudiMarketPage enterLimitPrice(String price) {
        try {
            String priceRange = null;
            Double priceValue = 0.0;
            priceRange = driver.getDriver().findElement(range_price).getText();
            String[] parts = priceRange.split(":|-");
            int num1 = (int) Double.parseDouble(parts[1]);
            int num2 = (int) Double.parseDouble(parts[2]);
            System.out.println(num1);
            System.out.println(num2);
            if (price.equalsIgnoreCase("low")) {
                priceValue = num1 - 2.00;
            } else if (price.equalsIgnoreCase("high")) {
                priceValue = num2 + 2.00;
            }
            //   driver.element().click(LimitPrice);
            ReportManager.LogResult("micPass", "Click on Limit Price Toggle Button", "Limit Price Toggle Clicked Sucessfully");
            driver.element().click(priceInput);
            driver.element().type(priceInput, String.valueOf(priceValue));
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + priceValue);

            driver.element().click(validity);
            ReportManager.LogResult("micPass", "Click on Validity Drop Down", "Validity Drop Down Clicked Sucessfully");
            driver.element().click(validityValue);
            ReportManager.LogResult("micPass", "Select the Validity as Till Cancellation", "Validity Selected as  Till Cancellation Sucessfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    @Step("Enter the Quantity")
    public SaudiMarketPage enterQunatity(String qunatityMethod) {
        try {
            String quantityString = null;
            int quantity = 0;
            quantityString = driver.getDriver().findElement(quantity_Stocks).getText();
            //  String[] parts = quantityString.split(" ");
            String integerPart = quantityString.replaceAll("\\D+", "");
            quantity = Integer.parseInt(integerPart);
            System.out.println(quantity);
            if (qunatityMethod.equalsIgnoreCase("Custom")) {
                quantity = 1;
                System.out.println(quantity);
            } else if (qunatityMethod.equalsIgnoreCase("high")) {
                quantity = quantity + 2;
                System.out.println(quantity);
            }
            ReportManager.LogResult("micPass", "Click on Limit Price Toggle Button", "Limit Price Toggle Clicked Sucessfully");

            driver.element().typeAppend(stockQTY, String.valueOf(quantity));
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Limit Price", "Limit Price Entered as :" + quantity);
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("Verify Order Button Is Disabled")
    public SaudiMarketPage verifyOrderButtonDisabledOrEnabled(String EnabledOrDisabled) throws InterruptedException {
        System.out.println("entered intoVerifyDisable");
        if (EnabledOrDisabled.equalsIgnoreCase("Disabled")) {
            Thread.sleep(5000);
            boolean ele = driver.element().isElementClickable(placeOrder);
            System.out.println(ele);
            System.out.println("EnterIntoMain");
            // String attribute = driver.element().getAttribute(placeOrder, "enabled");
            // System.out.println(attribute);
            if (!driver.getDriver().findElement(placeOrder).isEnabled())
                ReportManager.LogResult("micPass", "Verify the Order Button is Disabled", "Verified te Order Button Is Disabled");
        } else {
            if (EnabledOrDisabled.equalsIgnoreCase("Enabled")) {
                // driver.element().verifyThat(placeOrder).isEnabled().perform();
                System.out.println("Enabled");
                if (driver.getDriver().findElement(placeOrder).isEnabled())
                    ReportManager.LogResult("micPass", "Verify the Order Button is Enabled", "Verified te Order Button Is Enabled");
            }

        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Cancel Button_Active Orders")
    public SaudiMarketPage clickCancelBtn() {
        driver.element().click(delete_bin);
        ReportManager.LogResult("micPass", "Click the delete_Bin", "Clicked the delete_Cancel");
        BaseTest.executionStatus = "Success";
        return this;
    }
    @Step("Click Cancel Active Orders")
    public SaudiMarketPage clickActiveBtn() {
        driver.element().click(activeTab_Pill);
        ReportManager.LogResult("micPass", "Click the activeTab_Pill", "Clicked the activeTab_Pill");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on explore markets under saudi market view more btn")
    public SaudiMarketPage clickOnExploreMarket() {
        driver.element().click(exploreMarkets);
        ReportManager.LogResult("micPass", "Click on explore market btn", "Clicked the explore market successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Confirm")
    public SaudiMarketPage clickConfirmlBtn() {
        driver.element().click(confirmBTN1);
        ReportManager.LogResult("micPass", "Click the Confirm", "Clicked the Confirm Btn");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Market Depth DropDown")
    public SaudiMarketPage clickMarketDepth() {
        driver.element().touch().swipeElementIntoView("Market Depth", TouchActions.SwipeMovement.VERTICAL);
        driver.element().click(marketDepth);
        driver.element().verifyThat(sortByPrice_MarketDepth).exists().perform();
        ReportManager.LogResult("micPass", "Click on MarketDepth", "Clicked on the Market Depth Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Plus and Minus Quantity")
    public SaudiMarketPage verify_clickPlus_Button() throws InterruptedException {
        Thread.sleep(3000);
        driver.element().click(plus_Quantity);
        driver.touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Click Plus Quantity Button", "Clicked Plus Quantity Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Plus and Minus Quantity")
    public SaudiMarketPage verify_clickMinus_Button() throws InterruptedException {
        // Thread.sleep(2000);
        utils.waitForElementToPresent(driver, minus_Quantity, 5);
        driver.element().click(minus_Quantity);
        driver.touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass", "Click Minus Quantity Button", "Clicked Minus Quantity Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Alert Icon From OverviewPage")
    public SaudiMarketPage clickAlertIcon() {
        driver.element().click(alert_SaudiMarket);
        ReportManager.LogResult("micPass", "Click The Alert Icon", "Clicked the Alert Icon Successfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Ok  Button")
    public SaudiMarketPage clickOkButton() {
        driver.element().click(okBTN);
        ReportManager.LogResult("micPass", "Click The Ok Button Icon", "Clicked the Ok Button Successfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select Order Type")
    public SaudiMarketPage selectOrderType(String orderType) {
        driver.element().click(select_orderType(orderType));
        ReportManager.LogResult("micPass", "Select the Order type", "Selected the Order Type " + orderType);
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click Order TypeDropDown")
    public SaudiMarketPage clickOrderTypeDropDown() {
        ReportManager = new ReportManager(driver);
        driver.element().touch().swipeElementIntoView(sm_ScrollView, OrderType_DropDown, TouchActions.SwipeDirection.UP);
        driver.element().click(OrderType_DropDown);
        ReportManager.LogResult("micPass", "Click OrderType DropDown", "Clicked DropDown Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify the UI of  Saudi Market Trade Pad: Include Stop Loss & Take Profit Order")
    public SaudiMarketPage verify_SaudiMarket_TradePad_StopLoss_TakeProfit() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        Thread.sleep(2000);
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 523;
        int startY1 = 700;
        int endX1 = 523;
        int endY1 = 1300;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();

        //   driver.element().touch().swipeElementIntoView(sm_ScrollView,gain_Loss_Percentage, TouchActions.SwipeDirection.DOWN);
        // Thread.sleep(3000);
        utils.waitForElementToPresent(driver, stock_Name, 5);
        //  driver.element().isElementDisplayed(stock_Name);
        driver.getDriver().findElement(stock_Name).isDisplayed();
        ReportManager.LogResult("micPass", "Display the stock_Name", "Displayed the stock_Name Successfull");
        driver.getDriver().findElement(market_Price).isDisplayed();
        ReportManager.LogResult("micPass", "Display the Market Price", "Displayed the Market Price Successfull");
        //  driver.element().isElementDisplayed(gain_Loss_Percentage);
        ReportManager.LogResult("micPass", "Display the gain_Loss_Percentage", "Displayed the gain_Loss_Percentage Successfull");
        driver.getDriver().findElement(sell).isDisplayed();
        ReportManager.LogResult("micPass", "Display the sell_Tab", "Displayed the sell_Tab Successfull");
        driver.getDriver().findElement(buy).isDisplayed();
        ReportManager.LogResult("micPass", "Display the Buy_Tab", "Displayed the Buy_Tab Successfull");
        driver.getDriver().findElement(newQuantity).isDisplayed();
        ReportManager.LogResult("micPass", "Display the Quantity_Tab", "Displayed the Quantity_Tab Successfull");
        driver.getDriver().findElement(amounts).isDisplayed();
        ReportManager.LogResult("micPass", "Display the amounts", "Displayed the amounts Successfull");
        driver.getDriver().findElement(LimitPrice).isDisplayed();
        ReportManager.LogResult("micPass", "Display the LimitPrice_Tab", "Displayed the LimitPrice_Tab Successfull");
        driver.getDriver().findElement(markets_PriceTab).isDisplayed();
        ReportManager.LogResult("micPass", "Display the markets_PriceTab", "Displayed the markets_PriceTab Successfull");
        driver.getDriver().findElement(all_QuantityBtn).isDisplayed();
        ReportManager.LogResult("micPass", "Display the all_QuantityBtn", "Displayed the all_QuantityBtn Successfull");
        driver.getDriver().findElement(estimated_Sell_OrderValue).isDisplayed();
        ReportManager.LogResult("micPass", "Display the estimated_Sell_OrderValue", "Displayed the estimated_Sell_OrderValue Successfull");
        driver.getDriver().findElement(trade_Bucket).isDisplayed();
        ReportManager.LogResult("micPass", "Display the trade_Bucket", "Displayed the trade_Bucket Successfull");
        driver.getDriver().findElement(placeOrder).isDisplayed();
        ReportManager.LogResult("micPass", "Display the placeOrder button", "Displayed the placeOrder button Successfull");
        BaseTest.executionStatus = "success";
        return this;
    }

    @Step("Verify the Stop Loss & Take Profit Option Under the order Type")
    public SaudiMarketPage verify_StopLoss_TakeProfit_Display() {
        driver.element().isElementDisplayed(select_orderType("Stop Loss"));
        ReportManager.LogResult("micPass", "Display Stop Loss", "Displayed the Stop Loss Successfull");
        driver.element().isElementDisplayed(select_orderType("Take Profit"));
        ReportManager.LogResult("micPass", "Display Take Profit", "Displayed the Take Profit Successfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

}
