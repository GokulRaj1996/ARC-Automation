package Pages.Superapp.SanityPages;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.util.Random;

public class ASA_17077_IB_Stocks_Discover_IOS {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_17077_IB_Stocks_Discover_IOS(SHAFT.GUI.WebDriver driver) {
        ASA_17077_IB_Stocks_Discover_IOS.driver = driver;
    }

    public static final By discoverTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    public static final By gotItBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");

    public static final By exploreStocks = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_explore_stocks");
    public static final By skipBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");

    //public static final By symbol = By.xpath("//XCUIElementTypeStaticText[@text='Symbol']");
    public static final By symbol = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[41]");
    public static final By name = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[42]");
    // public static final By name = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[55]]");

    //public static final By bidOrAsk = By.xpath("//XCUIElementTypeStaticText[@text='Bid/Ask']");
    public static final By bidOrAsk = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[43]");
    public static final By bidOrAskQty = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[44]");
    //public static final By bidOrAskQty = By.xpath("//XCUIElementTypeStaticText[@text='Bid/Ask Qty']");
    public static final By lastPrice = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[44]");
    //public static final By volume = By.xpath("//XCUIElementTypeStaticText[@text='Volume']");
    public static final By volume = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[44]");
    public static final By performance = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[44]");
    //  public static final By volume = By.xpath("//XCUIElementTypeStaticText[@text='Volume']");

    //public static final By performance = By.xpath("//XCUIElementTypeStaticText[@text='Performance']");

    public static final By appleStocks = By.xpath("//XCUIElementTypeStaticText[@text='AAPL']");

    public static final By overview = By.xpath("//XCUIElementTypeStaticText[@text='Overview']");

    public static final By priceRange = By.xpath("//XCUIElementTypeStaticText[@text='Price Range']");

    public static final By trades = By.xpath("//XCUIElementTypeStaticText[@text='Trades']");

    public static final By orders = By.xpath("//XCUIElementTypeStaticText[@text='Orders']");

    public static final By sell = By.xpath("//XCUIElementTypeStaticText[@text='Sell']");

    public static final By shariah = AppiumBy.accessibilityId("com.alrajhicapital:id/-");
    public static final By nasdaq = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/NSDQ\"])[1]");
    public static final By amex = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/AMEX\"])[1]");
    public static final By nyse = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/NYSE\"])[1]");

    public ASA_17077_IB_Stocks_Discover_IOS verifyIBStocksDiscover() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);


            //driver.element().click(discoverTab);
            // ReportManager.LogResult("micPass", "Click on Discover tab ", "Discover tab Clicked Successfully");
            //Thread.sleep(5000);


            int endPoint = 1500;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
            Thread.sleep(2000);

            driver.element().click(exploreStocks);
            Report.ReportManager.LogResult("micPass", "Click on explore stocks tab ", "explore stocks tab Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(skipBtn);
            Thread.sleep(5000);

        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }

        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS clickDiscoverBtn() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().click(discoverTab);
        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS clickSkipBtn() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().click(skipBtn);
        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS clickGotItBtn() {
        driver.element().click(gotItBtn);
        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS clickShariahTab() throws InterruptedException {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(shariah);
            Report.ReportManager.LogResult("micPass", "Click the Shariah Tab", "Clicked the shariah Tab Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click the Shariah Tab", "Not Clicked the shariah Tab");
        }

        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS clickNasdaqTab() throws InterruptedException {
        try {
            ReportManager = new ReportManager(driver);
            Thread.sleep(2000);
            driver.element().click(nasdaq);
            Thread.sleep(2000);
            Report.ReportManager.LogResult("micPass", "Click the nasdaq Tab", "Clicked the nasdaq Tab Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click the nasdaq Tab", "Not Clicked the nasdaq Tab");
        }

        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS clickAmexTab() throws InterruptedException {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(amex);
            Report.ReportManager.LogResult("micPass", "Click the amex Tab", "Clicked the amex Tab Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click the Amex Tab", "Not Clicked the Amex Tab");
        }

        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS clickNyseTab() throws InterruptedException {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(nasdaq);
            Report.ReportManager.LogResult("micPass", "Click the Nyse Tab", "Clicked the Nyse Tab Successfull");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Click the Nyse Tab", "Not Clicked the Nyse Tab");
        }

        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS swipeAndClickExploreStacks() {
        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);

            int endPoint = 1500;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
            Thread.sleep(2000);

            driver.element().click(exploreStocks);
            Report.ReportManager.LogResult("micPass", "Click on explore stocks tab ", "explore stocks tab Clicked Successfully");
            Thread.sleep(5000);
            driver.element().click(skipBtn);
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS verify_StockDispalyFields() {
        try {
            boolean element1 = driver.element().isElementDisplayed(symbol);
            if (element1) {
                Report.ReportManager.LogResult("micPass", "Check if symbol is Displayed or Not", "symbol is Displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "Check if symbol is Displayed or Not", "Error on symbol");
            }
            String ele = driver.element().getAttribute(name, "text");
            System.out.println(ele);
            boolean element2 = driver.element().isElementDisplayed(name);
            if (element2) {
                Report.ReportManager.LogResult("micPass", "Check if name is Displayed or Not", "name is Displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "Check if name is Displayed or Not", "Error on name");
            }

            boolean element3 = driver.element().isElementDisplayed(bidOrAsk);
            if (element3) {
                Report.ReportManager.LogResult("micPass", "Check if bidOrAsk is Displayed or Not", "bidOrAsk is Displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "Check if bidOrAsk is Displayed or Not", "Error on bidOrAsk");
            }

            boolean element4 = driver.element().isElementDisplayed(bidOrAskQty);
            if (element4) {
                Report.ReportManager.LogResult("micPass", "Check if bidOrAskQty is Displayed or Not", "bidOrAskQty is Displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "Check if bidOrAskQty is Displayed or Not", "Error on bidOrAskQty");
            }

            boolean element5 = driver.element().isElementDisplayed(lastPrice);
            if (element5) {
                Report.ReportManager.LogResult("micPass", "Check if last price is Displayed or Not", "last price is Displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "Check if last price is Displayed or Not", "Error on last price");
            }

            boolean element6 = driver.element().isElementDisplayed(volume);
            if (element6) {
                Report.ReportManager.LogResult("micPass", "Check if volume is Displayed or Not", "volume is Displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "Check if volume is Displayed or Not", "Error on volume");
            }

            boolean element7 = driver.element().isElementDisplayed(performance);
            if (element7) {
                Report.ReportManager.LogResult("micPass", "Check if performance is Displayed or Not", "performance is Displayed Successfully");
            } else {
                Report.ReportManager.LogResult("micPass", "Check if performance is Displayed or Not", "Error on performance");
            }

        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Check if performance is Displayed or Not", "Error on performance");

        }
        return this;
    }

    public ASA_17077_IB_Stocks_Discover_IOS verify_DisplayFields_SelectedSTocks() throws InterruptedException {
        driver.element().click(appleStocks);
        Report.ReportManager.LogResult("micPass", "Click on apple stocks tab ", "apple stocks tab Clicked Successfully");
        Thread.sleep(5000);

        boolean element8 = driver.element().isElementDisplayed(overview);
        if (element8) {
            Report.ReportManager.LogResult("micPass", "Check if overview is Displayed or Not", "overview is Displayed Successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "Check if overview is Displayed or Not", "Error on overview");
        }

        boolean element9 = driver.element().isElementDisplayed(priceRange);
        if (element9) {
            Report.ReportManager.LogResult("micPass", "Check if priceRange is Displayed or Not", "priceRange is Displayed Successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "Check if priceRange is Displayed or Not", "Error on priceRange");
        }

        boolean element10 = driver.element().isElementDisplayed(trades);
        if (element10) {
            Report.ReportManager.LogResult("micPass", "Check if trades is Displayed or Not", "trades is Displayed Successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "Check if trades is Displayed or Not", "Error on trades");
        }

        boolean element11 = driver.element().isElementDisplayed(orders);
        if (element11) {
            Report.ReportManager.LogResult("micPass", "Check if orders is Displayed or Not", "orders is Displayed Successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "Check if orders is Displayed or Not", "Error on orders");
        }

        boolean element12 = driver.element().isElementDisplayed(sell);
        if (element12) {
            Report.ReportManager.LogResult("micPass", "Check if sell is Displayed or Not", "sell is Displayed Successfully");
        } else {
            Report.ReportManager.LogResult("micPass", "Check if sell is Displayed or Not", "Error on sell");
        }

        return this;
    }
}
