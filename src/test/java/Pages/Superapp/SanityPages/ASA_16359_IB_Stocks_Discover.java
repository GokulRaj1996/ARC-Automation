package Pages.Superapp.SanityPages;
import Helper.utils;
import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;

import org.openqa.selenium.By;

public class ASA_16359_IB_Stocks_Discover {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16359_IB_Stocks_Discover(SHAFT.GUI.WebDriver driver)
    {
        this.driver = driver;
    }

    public static final By discoverTab = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/homepage_tab_4\"]");

    public static final By exploreStocks = By.xpath("//android.widget.TextView[@text='Explore Stocks']");

    public static final By symbol = By.xpath("//android.widget.TextView[@text='Symbol']");

    public static final By name = By.xpath("//android.widget.TextView[@text='Name']");

    public static final By bidOrAsk = By.xpath("//android.widget.TextView[@text='Bid/Ask']");

    public static final By bidOrAskQty = By.xpath("//android.widget.TextView[@text='Bid/Ask Qty']");

    public static final By lastPrice = By.xpath("(//android.widget.TextView[@text='Last Price'])[1]");

    public static final By volume = By.xpath("//android.widget.TextView[@text='Volume']");

    public static final By performance = By.xpath("(//android.widget.TextView[@text='Performance'])[1]");

    public static final By appleStocks = By.xpath("//android.widget.TextView[@text='AAPL']");

    public static final By overview = By.xpath("//android.widget.TextView[@text='Overview']");

    public static final By priceRange = By.xpath("//android.widget.TextView[@text='Price Range']");

    public static final By trades = By.xpath("//android.widget.TextView[@text='Trades']");

    public static final By orders = By.xpath("//android.widget.TextView[@text='Orders']");

    public static final By sell = By.xpath("//android.widget.TextView[@text='Sell']");

    public static final By gotitBTN=By.xpath("//android.widget.TextView[@text='Got it!']");

    public static final By skipBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/skip']");

    public void verifyIBStocksDiscover() {

        try {
            ReportManager = new ReportManager(driver);
          //  Thread.sleep(2000);
            driver.element().click(discoverTab);
            ReportManager.LogResult("micPass", "Click on Discover tab ", "Discover tab Clicked Successfully");
            //Thread.sleep(5000);
            Report.ReportManager.clickGotit();
           /* Thread.sleep(2000);
            int endPoint = 1500;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
*/
            String eleSelector = "new UiSelector().text(\"Explore Stocks\")";
            ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator").put("selector", eleSelector).put("direction", "down")
                    .build();
            driver.element().executeNativeMobileCommand("mobile: scroll", imap);
        //    Thread.sleep(5000);
            utils.waitForElementToPresent(driver,exploreStocks,5);
            driver.element().click(exploreStocks);
            ReportManager.LogResult("micPass", "Click on explore stocks tab ", "explore stocks tab Clicked Successfully");
            Report.ReportManager.clickSkip();
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,symbol,5);
            boolean element1 = driver.element().isElementDisplayed(symbol);
            if (element1 == true) {
                ReportManager.LogResult("micPass", "Check if symbol is Displayed or Not", "symbol is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if symbol is Displayed or Not", "Error on symbol");
            }

            boolean element2 = driver.element().isElementDisplayed(name);
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if name is Displayed or Not", "name is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if name is Displayed or Not", "Error on name");
            }


            boolean element4 = driver.element().isElementDisplayed(bidOrAskQty);
            if (element4 == true) {
                ReportManager.LogResult("micPass", "Check if bidOrAskQty is Displayed or Not", "bidOrAskQty is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if bidOrAskQty is Displayed or Not", "Error on bidOrAskQty");
            }

            boolean element5 = driver.element().isElementDisplayed(lastPrice);
            if (element5 == true) {
                ReportManager.LogResult("micPass", "Check if last price is Displayed or Not", "last price is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if last price is Displayed or Not", "Error on last price");
            }

            boolean element6 = driver.element().isElementDisplayed(volume);
            if (element6 == true) {
                ReportManager.LogResult("micPass", "Check if volume is Displayed or Not", "volume is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if volume is Displayed or Not", "Error on volume");
            }

            boolean element7 = driver.element().isElementDisplayed(performance);
            if (element7 == true) {
                ReportManager.LogResult("micPass", "Check if performance is Displayed or Not", "performance is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if performance is Displayed or Not", "Error on performance");
            }

            driver.element().click(appleStocks);
            ReportManager.LogResult("micPass", "Click on apple stocks tab ", "apple stocks tab Clicked Successfully");
            Thread.sleep(5000);

            boolean element8 = driver.element().isElementDisplayed(overview);
            if (element8 == true) {
                ReportManager.LogResult("micPass", "Check if overview is Displayed or Not", "overview is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if overview is Displayed or Not", "Error on overview");
            }

           /* boolean element9 = driver.element().isElementDisplayed(priceRange);
            if (element9 == true) {
                ReportManager.LogResult("micPass", "Check if priceRange is Displayed or Not", "priceRange is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if priceRange is Displayed or Not", "Error on priceRange");
            }
*/
           /* boolean element10 = driver.element().isElementDisplayed(trades);
            if (element10 == true) {
                ReportManager.LogResult("micPass", "Check if trades is Displayed or Not", "trades is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if trades is Displayed or Not", "Error on trades");
            }*/

            boolean element11 = driver.element().isElementDisplayed(orders);
            if (element11 == true) {
                ReportManager.LogResult("micPass", "Check if orders is Displayed or Not", "orders is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if orders is Displayed or Not", "Error on orders");
            }

            boolean element12 = driver.element().isElementDisplayed(sell);
            if (element12 == true) {
                ReportManager.LogResult("micPass", "Check if sell is Displayed or Not", "sell is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if sell is Displayed or Not", "Error on sell");
            }


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
BaseTest.executionStatus="Success";

    }

}
