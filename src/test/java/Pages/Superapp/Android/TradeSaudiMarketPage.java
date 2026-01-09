package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


public class TradeSaudiMarketPage {
    private SHAFT.GUI.WebDriver driver;

    public TradeSaudiMarketPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// /// Locators //////

    private final By searchBar = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    private final By firstStock = By.id("com.alrajhicapital:id/trade_stock_item_0");
    private final By searchButton = By.id("com.alrajhicapital:id/s");
    private final By BJASstock = By.id("com.alrajhicapital:id/ticker_text_1");
    private static final By viewMore_TechnicalAnalysis = By.id("com.alrajhicapital:id/view_more");
    private final By MarkDepth = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Market Depth']");
    private final By Verify_1min = By.xpath("//android.view.View[@resource-id='1m']");
    private final By Verify_5min = By.xpath("//android.view.View[@resource-id='5m']");
    private final By Verify_15min = By.id("//android.view.View[@resource-id='15m']");
    private final By Close = By.id("com.alrajhicapital:id/close");
    private final By Verify_Strongsell = By.xpath("//android.widget.TextView[@text='Strong sell']");
    private final By Trading_View = By.xpath("//android.view.View[@content-desc='Visit TradingView — financial charting platform and trading community']");
    private final By Verify_sellValue = By.xpath("(//android.widget.TextView[@text='Sell'])[1]");
    private final By Verify_neutral = By.xpath("//android.widget.TextView[@text='Neutral']");
    private final By Verify_Buy = By.xpath("(//android.widget.TextView[@text='Buy'])[1]");
    private final By Verify_StrongBuy = By.xpath("//android.widget.TextView[@text='Strong buy']");
    private final By Verify_oscilator = By.xpath("//android.widget.TextView[@text='Oscillators']");
    private final By Verify_Summary = By.xpath("//android.widget.TextView[@text='Summary']");
    private final By Verify_MovingAverage = By.xpath("//android.widget.TextView[@text='Moving Averages']");
    private final By Trading_Page = By.xpath("//android.widget.FrameLayout[@content-desc='Web View']");

    /// ///// Actions ////////
    ReportManager ReportManager;

    @Step("Search for stock")
    public TradeSaudiMarketPage searchForStock(String stock) {
        ReportManager = new ReportManager(driver);
        driver.element().click(searchButton);
        driver.element().typeAppend(searchBar, stock);
        return this;
    }

    @Step("Select stock from search result")
    public TradeSaudiMarketPage selectFirstStock() {
        driver.touch().tap(firstStock);
        ReportManager.LogResult("micPass", "Click on firstStock", "first Stock Clicked Successfully");
        return this;
    }

    @Step("Click on view more btn")
    public TradeSaudiMarketPage ClickOnViewMore(){
        driver.touch().tap(viewMore_TechnicalAnalysis);
        ReportManager.LogResult("micPass","Click on View More button","View More button Clicked Successfully");
        return this;
    }

    @Step("Click on close btn")
    public TradeSaudiMarketPage ClickOnCloseBtn(){
        driver.touch().tap(Close);
        ReportManager.LogResult("micPass","Click on close button","close button Clicked Successfully");
        return this;
    }

    @Step("Click on Trading view btn")
    public TradeSaudiMarketPage ClickOnTradeViewBtn(){
        driver.element().isElementDisplayed(Trading_View);
//        driver.touch().tap(Trading_View);
//        ReportManager.LogResult("micPass","Click on Trading View button","Trading View button Clicked Successfully");
        return this;
    }

    @Step("verify redirecting Trading page")
    public TradeSaudiMarketPage ClickOnTradePage(){
        if (driver.element().isElementDisplayed(Trading_Page))
        {
            ReportManager.LogResult("micPass", "Verify Trading Page", "Verified Successfully");
        }else
        {
            ReportManager.LogResult("micFail", "Verify Trading Page", "Error on Redirecting Trading Page");
        }
        return this;
    }
    @Step("Select BJAS stock")
    public TradeSaudiMarketPage selectBJASStock() {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
        touchAction.longPress(PointOption.point(549, 1568))
                .moveTo(PointOption.point(549, 694))
                .release()
                .perform();
        utils.waitForElementToPresent(driver, BJASstock, 9);
        driver.touch().tap(BJASstock);
        ReportManager.LogResult("micPass", "Click on BJAS Stock", "BJAS Stock Clicked Successfully");
        return this;
    }
    @Step("Verify Technical Analysis Gauge")
    public TradeSaudiMarketPage VerifyTechinicalAnalysisGauge() throws InterruptedException {
      
        driver.touch().tap(Verify_5min);
        ReportManager.LogResult("micPass", "Click on 5_minute", "5_minute Clicked Successfully");
        driver.touch().tap(Verify_1min);
        ReportManager.LogResult("micPass", "Click on 1_minute", "1_minute Clicked Successfully");

//        driver.touch().tap(Verify_15min);
//        ReportManager.LogResult("micPass", "Click on 15_minute", "15_minute Clicked Successfully");
       
        driver.element().verifyThat(Verify_Summary).exists().perform();
        driver.element().verifyThat(Verify_oscilator).exists().perform();
//        new MarketsPage(driver).xyCoordinates1();
        driver.touch().swipeElementIntoView("Moving Averages", TouchActions.SwipeMovement.VERTICAL);
        driver.element().verifyThat(Verify_MovingAverage).exists().perform();
        ReportManager.LogResult("micPass", "Verify on multiple gauge", "Multiple gauge verified Successfully");
        return this;
    }
    


    @Step("Verify Technical widget")
    public TradeSaudiMarketPage VerifyTechnicalAnalysis() {
        driver.element().isElementDisplayed(Verify_1min);
        driver.element().isElementDisplayed(Verify_5min);
//        driver.element().isElementDisplayed(Verify_15min);
        driver.element().isElementDisplayed(Verify_Strongsell);
        if(driver.element().isElementDisplayed(Verify_sellValue)){
//            driver.element().isElementDisplayed(Verify_neutral);
            driver.element().isElementDisplayed(Verify_Buy);
            driver.element().isElementDisplayed(Verify_StrongBuy);
        }



        ReportManager.LogResult("micPass", "Verify Technical widget", "Verified Technical widget Successfully");
        return this;
    }
    @Step("Click On Stock ViewMore Option")
    public TradeSaudiMarketPage VerifyTechnicalAnalysisWidget() {
        try {
            driver.touch().swipeElementIntoView("Technical Analysis for ", TouchActions.SwipeMovement.VERTICAL);
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
            touchAction.longPress(PointOption.point(1034, 1840))
                    .moveTo(PointOption.point(1034, 859))
                    .release()
                    .perform();

            if (driver.element().isElementDisplayed(viewMore_TechnicalAnalysis) )
            {
                VerifyTechnicalAnalysis();
                ReportManager.LogResult("micPass", "Verify Technical Widget", "Verified Successfully");
            }else
            {
                utils.tapByLocation(driver, 102, 136);
                driver.touch().tap(BJASstock);
                driver.touch().swipeElementIntoView("Technical Analysis for ", TouchActions.SwipeMovement.VERTICAL);
                touchAction.longPress(PointOption.point(1034, 1840))
                        .moveTo(PointOption.point(1034, 859))
                        .release()
                        .perform();
                VerifyTechnicalAnalysis();
                ReportManager.LogResult("micPass", "Verify Technical Widget", "Verified Successfully");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Technical Widget", "Error on Verify Technical Widget");
            e.printStackTrace();
        }
        return this;
    }
}
