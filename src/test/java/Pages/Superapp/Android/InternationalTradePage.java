package Pages.Superapp.Android;


import Helper.utils;
import Pages.Superapp.IOS.InternationalBrokeragePage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

import static Pages.Superapp.Android.InvestPortfolioPage.scrollView;

public class InternationalTradePage {

    public static SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;


    public InternationalTradePage(SHAFT.GUI.WebDriver driver) {

        this.driver = driver;
    }


    public final By portfolio1 = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0_portfolio_name");
    public final By sellBtn = By.id("com.alrajhicapital:id/ib_stock_details_button_0");
    public final By sellBtn2 = By.id("com.alrajhicapital:id/sell_order");
    public final By abuDhabi = By.id("com.alrajhicapital:id/home_tab_7");
    public final By dubai = By.id("com.alrajhicapital:id/home_tab_6");
    public final By popular = By.id("com.alrajhicapital:id/home_tab_0");
    public static final By stockQTY = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    private final By maximize = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_stocks_control_1");
    private final By Profile = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_detail_view_option_3");
    private final By range = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_detail_view_option_2");
    public static final By tradeBtn = By.id("com.alrajhicapital:id/home_trade_button");
    private final By searchBar = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    public static final By tradeGlobal = By.xpath("//android.view.ViewGroup[@text='Trade Global']");
    public static final By symbol = By.xpath("//android.widget.TextView[@text='Symbol']");
    public static final By name = By.xpath("//android.widget.TextView[@text='Name']");
    public static final By bidOrAsk = By.xpath("//android.widget.TextView[@text='Bid/Ask']");
    public static final By bidOrAskQty = By.xpath("//android.widget.TextView[@text='Bid/Ask Qty']");
    public static final By lastPrice = By.xpath("//android.widget.TextView[@text='Last Price']");
    public static final By volume = By.xpath("//android.widget.TextView[@text='Volume']");
    public static final By performance = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press' and @text='Performance']");
    public static final By burderMenu = By
            .xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/home_trade_button']");
    public static final By skipBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/skip']");
    public static final By appleStocks = By.xpath("//android.widget.TextView[@text='AAPL']");
    public static final By overview = By.xpath("//android.widget.TextView[@text='Overview']");
    public static final By priceRange = By.xpath("//android.widget.TextView[@text='Price Range']");
    //private static final By skipBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    private final By buyBtnPopup = By.id("com.alrajhicapital:id/overview_action_1");
    private final By buyInternationalBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[5]");
    private final By IB_input = By.id("com.alrajhicapital:id/ib_trade_pad_quantity_input");
    public final By buyBtn2 = AppiumBy.accessibilityId("Buy Order, Button");

    private final By IB_price = By.id("com.alrajhicapital:id/ib_trade_pad_price_input");
    private final By IB_buyOrder = By.id("com.alrajhicapital:id/order_pressable");
    public static final By tradeButton = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");
    public static final By aapl = By.xpath("//android.widget.TextView[@text=\"AAPL\"]");
    public static final By sell = By.xpath("//android.widget.TextView[@text=\"Sell\"]");
    public static final By buy = By.xpath("//android.widget.TextView[@text=\"Buy\"]");
    public static final By decreasing = By.xpath("//android.widget.TextView[@text=\"-\"]");
    public static final By increasing = By.xpath("//android.widget.TextView[@text=\"+\"]");
    public static final By orderPad = By.xpath("//android.widget.TextView[@text=\"\uE966\"]");
    public static final By portfolio = By.xpath("//android.widget.TextView[@text=\"Portfolio\"]");
    public static final By placeOrder = By.xpath("//android.widget.TextView[@text=\"Place Order\"]");
    //public static final By tradeGlobal = By.xpath("");
    private final By profileTab = By.id("com.alrajhicapital:id/profile");
    private final By ExpandButton = By.id("com.alrajhicapital:id/saudi_stocks_control_0");
    private static final By oscilator = By.xpath("//android.widget.TextView[@text='Oscillators']");
    private static final By sell_TechnicalAnalysis = By.xpath("(//android.widget.TextView[@text='Sell'])[1]");
    private static final By neutral = By.xpath("(//android.widget.TextView[@text='Neutral'])[1]");
    private static final By buy_TechnicalAnalysis = By.xpath("(//android.widget.TextView[@text='Buy'])[1]");
    private static final By viewMore_TechnicalAnalysis = By.id("com.alrajhicapital:id/view_more");
    public final By sector = AppiumBy.accessibilityId("Sector:");
    public final By industry = AppiumBy.accessibilityId("Industry:");
    public final By employee = AppiumBy.accessibilityId("Employees (FY):");
    public final By T_analysis = AppiumBy.accessibilityId("Technical Analysis for");
    public final By T_analysis_view_more = AppiumBy.accessibilityId("com.alrajhicapital:id/view_more");
    public final By T_analysis_close = AppiumBy.accessibilityId("com.alrajhicapital:id/close");

    @Step("Click on Skip button")
    public InternationalTradePage clickOnSkipBtn() {
        driver.touch().tap(skipBtn);
        Report.ReportManager.LogResult("micPass", "Click on Skip button", "Skip button Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Skip button")
    public InternationalTradePage VeriryProfilrDetails() {
        try {

            driver.touch().swipeElementIntoView(employee, TouchActions.SwipeDirection.DOWN);
            driver.verifyThat().element(sector).exists();
            driver.verifyThat().element(industry).exists();
            driver.verifyThat().element(employee).exists();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.LogResult("micPass", "Verify that Profile details", "Verified Successfully");
        }
        catch (Exception e){
            Report.ReportManager.LogResult("micFail", "Verify that Profile details", "Verification Failed");
            BaseTest.executionStatus = "Fail";
        }
        return this;
    }

    @Step("Click On Buy2")
    public InternationalTradePage clickOnBuy2() {
        driver.element().isElementDisplayed(buyBtn2);
        ReportManager.LogResult("micPass", "Click On Buy Button", "Clicked Buy Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InternationalTradePage verify_Technical_analysis() throws InterruptedException {
        utils.swipeIOS(driver,"UP");
        utils.swipeIOS(driver,"UP");
        driver.verifyThat().element(T_analysis).exists();
        driver.element().click(T_analysis);
        driver.verifyThat().element(T_analysis_view_more).exists();
        driver.element().click(T_analysis_view_more);
        utils.waitForElementToPresent(driver,T_analysis_close,2);
        driver.element().click(T_analysis_close);
        ReportManager.LogResult("micPass", "Click On Buy Button", "Clicked Buy Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Swipe and Click On Dubai tab")
    public InternationalTradePage clickOnDubaiTab() {
        driver.touch().swipeElementIntoView(popular, dubai, TouchActions.SwipeDirection.RIGHT);
        driver.element().click(dubai);
        ReportManager.LogResult("micPass", "Click On dubai tab", "Clicked dubai tab Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click On Maximize")
    public InternationalTradePage clickonMaximize() {
        utils.waitForElementToPresent(driver,maximize,10);
        driver.element().click(maximize);
        ReportManager.LogResult("micPass", "Click On Maximize Button", "Clicked Buy Button Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Swipe and Click On Profile tab")
    public InternationalTradePage clickOnProfile() throws InterruptedException {
        utils.swipeIOS(driver,"UP");
        driver.element().click(Profile);
        ReportManager.LogResult("micPass", "Click On Profile tab", "Clicked dubai tab Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Swipe and Click On Abu dhabi tab")
    public InternationalTradePage clickOnAbuDhabiTab() {
        driver.touch().swipeElementIntoView(dubai, abuDhabi, TouchActions.SwipeDirection.RIGHT);
        driver.element().click(abuDhabi);
        ReportManager.LogResult("micPass", "Click On abu dhabi tab", "Clicked abu dhabi tab Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    public InternationalTradePage enterStockQty() {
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

    @Step("Click on Trade button")
    public InternationalTradePage clickOnTradeBtn() {
        driver.touch().tap(tradeBtn);
        Report.ReportManager.LogResult("micPass", "Click on Trade button", "Trade Type is displayed");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on portfolio")
    public InternationalTradePage clickOnPortfolio() {
        driver.touch().tap(portfolio1);
        Report.ReportManager.LogResult("micPass", "Click on portfolio", "portfolio is displayed");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on Trade button")
    public InternationalTradePage clickOnGlobalTrade() {
        //driver.touch().tap(tradeGlobal);

        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(590, 1737)).perform();
        Report.ReportManager.LogResult("micPass", "Click on Global Trade  button", "IB page is displayed Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    private By searchResult(String index) {
        return By.id("com.alrajhicapital:id/stock_row_press" + index);

    }

    @Step("select Stock")
    public InternationalTradePage selectStock(String index) throws InterruptedException {
        Thread.sleep(2000);
        //driver.element().typeAppend(searchBar,"AAPL");
        driver.touch().tap(searchResult(index));
        Report.ReportManager.LogResult("micPass", "select a Stock", "select a Stock Successfully");
        return this;
    }

    @Step("Click on Buy international button")
    public InternationalTradePage clickOnBuyIntBtn() {
        driver.touch().tap(buyInternationalBtn);
        Report.ReportManager.LogResult("micPass", "Click on buy international button", "buy button Clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on sell button")
    public InternationalTradePage clickOnSellBtn() throws InterruptedException {
        //Thread.sleep(5000);
        utils.waitForElementToPresent(driver, sellBtn, 5);
        driver.touch().tap(sellBtn);
        Report.ReportManager.LogResult("micPass", "Tap on Sell button", "sell button Clicked Successfully");
        return this;
    }

    @Step("click on sell button2")
    public InternationalTradePage clickOnSellBtn2() throws InterruptedException {
        //Thread.sleep(5000);
        utils.waitForElementToPresent(driver, sellBtn2, 5);
        driver.touch().tap(sellBtn);
        Report.ReportManager.LogResult("micPass", "Tap on Sell button", "sell button Clicked Successfully");
        return this;
    }

    @Step("Click on Buy stock button")
    public InternationalTradePage clickOnBuyStockBtn() throws InterruptedException {

        boolean elementStatus = false;
        try {
            // Thread.sleep(5000);
            utils.waitForElementToPresent(driver, buyBtnPopup, 5);
            elementStatus = driver.getDriver().findElement(buyBtnPopup).isDisplayed();
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        if (elementStatus) {
            driver.touch().tap(buyBtnPopup);
            Report.ReportManager.LogResult("micPass", "Click on Buy stock button", "Buy Stock button Clicked Successfully");
            driver.element().click(IB_input);
            driver.element().type(IB_input, "1");
            Report.ReportManager.LogResult("micPass", "Enter Stock quantity", "Stock quantity Successfully");
            //driver.element().click(IB_buyOrder);
            //Report.ReportManager.LogResult("micPass", "Click on BuyOrder", "BuyOrder Successfully");

        }
        return this;

    }

    public InternationalTradePage verifyIBPlaceMarketOrder() {
        try {

            utils.waitForElementToPresent(driver, name, 5);
            boolean element2 = driver.element().isElementDisplayed(name);
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if name is Displayed or Not",
                        "name is Displayed Successfully");
            } else {
                ReportManager.LogResult("micFail", "Check if name is Displayed or Not", "Error on name");
            }

            boolean element4 = driver.element().isElementDisplayed(bidOrAskQty);
            if (element4 == true) {
                ReportManager.LogResult("micPass", "Check if bidOrAskQty is Displayed or Not",
                        "bidOrAskQty is Displayed Successfully");
            } else {
                ReportManager.LogResult("micFail", "Check if bidOrAskQty is Displayed or Not", "Error on bidOrAskQty");
            }

            boolean element5 = driver.element().isElementDisplayed(lastPrice);
            if (element5 == true) {
                ReportManager.LogResult("micPass", "Check if last price is Displayed or Not",
                        "last price is Displayed Successfully");
            } else {
                ReportManager.LogResult("micFail", "Check if last price is Displayed or Not", "Error on last price");
            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio",
                    "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }

        return this;
    }

    @Step("Click On Stock ProfileTab")
    public InternationalTradePage clickOnProfileTab() {
        try {
            utils.MoveToByCoordinates(driver,490,1427,476,279);
            //driver.element().scrollToElement(profileTab);
            driver.element().click(profileTab);
            ReportManager.LogResult("micPass", " click on Profile Tab", "Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", " click on Profile Tab", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Stock ExpandOption")
    public InternationalTradePage clickOnExpand() {
        try {
            driver.element().click(ExpandButton);
            ReportManager.LogResult("micPass", " click on Expand Option", "Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", " click on Expand option", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click On Stock ViewMore Option")
    public InternationalTradePage clickOnViewMore_TechnicalAnalysis() {
        try {
           driver.element().touch().swipeElementIntoView("View More", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(viewMore_TechnicalAnalysis);
            ReportManager.LogResult("micPass", " click on View More Option", "Clicked Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", " click on View More option", "Error on Clicked ");
            e.printStackTrace();
        }
        return this;
    }
    @Step("Verify Expand Widget single gauge, Multiple Gauge Option")
    public InternationalTradePage verifyDisplays_TechnicalAnalysis() {
        try {
           driver.verifyThat().element(oscilator).exists().perform();
            ReportManager.LogResult("micPass", " Display Oscilator", "Displayed Successfull");
           driver.verifyThat().element(sell_TechnicalAnalysis).exists().perform();
            ReportManager.LogResult("micPass", " Display Sell", "Displayed Successfull");
            driver.verifyThat().element(neutral).exists().perform();
            ReportManager.LogResult("micPass", " Display neutral", "Displayed Successfull");
            driver.verifyThat().element(buy_TechnicalAnalysis).exists().perform();
            ReportManager.LogResult("micPass", " Display Buy", "Displayed Successfull");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", " verifyDisplays_TechnicalAnalysis", "Error on verifyDisplays_TechnicalAnalysis ");
            e.printStackTrace();
        }
        return this;
    }
}



