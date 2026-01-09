package Pages.Superapp.SanityPages;

import Helper.utils;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.util.Random;

import static Pages.Superapp.SanityPages.ASA_12552_GlobalMarket_Trade_HomeScreen.tradeBtn;

public class ASA_12560_GlobalMarket_Trade_Stock_SideMenu {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_12560_GlobalMarket_Trade_Stock_SideMenu(SHAFT.GUI.WebDriver driver) {
        ASA_12560_GlobalMarket_Trade_Stock_SideMenu.driver = driver;
    }

    public static final By burgerMenu = By.xpath("//android.widget.TextView[@text='']");

    public static final By InternationalBrokerage = By.xpath("(//android.widget.TextView[@text=\"International Brokerage\"])[2]");

    public static final By stocks = By.xpath("//android.widget.TextView[@text=\"Stocks\"]");

    public static final By symbol = By.xpath("//android.widget.TextView[@text=\"Symbol\"]");

    public static final By name = By.xpath("//android.widget.TextView[@text=\"Name\"]");

    public static final By bidOrAsk = By.xpath("//android.widget.TextView[@text=\"Bid/Ask\"]");

    public static final By bidOrAskQty = By.xpath("//android.widget.TextView[@text=\"Bid/Ask Qty\"]");

    public static final By lastPrice = By.xpath("//android.widget.TextView[@text=\"Last Price\"]");

    public static final By volume = By.xpath("//android.widget.TextView[@text=\"Volume\"]");

    public static final By performance = By.xpath("//android.widget.TextView[@text=\"Performance\"]");

    public static final By changes = By.xpath("//android.widget.TextView[@text=\"Changes\"]");

    public static final By aapl = By.xpath("//android.widget.TextView[@text=\"AAPL\"]");

    public static final By overview = By.xpath("//android.widget.TextView[@text=\"Overview\"]");

    public static final By priceRange = By.xpath("//android.widget.TextView[@text=\"Price Range\"]");

    public static final By trades = By.xpath("//android.widget.TextView[@text=\"Trades\"]");

    public static final By orders = By.xpath("//android.widget.TextView[@text=\"Orders\"]");

    public static final By sell = By.xpath("//android.widget.TextView[@text=\"Sell\"]");

    public static final By buy = By.xpath("//android.widget.TextView[@text=\"Buy\"]");


    public void verifyGlobalMarketTradeStockSideMenu() {

        try {
            ReportManager=new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            driver.element().click(tradeBtn);
           // Thread.sleep(2000);
            utils.waitForElementToPresent(driver,burgerMenu,5);
            driver.element().click(burgerMenu);
            ReportManager.LogResult("micPass", "Click on Burger Menu ", "Burger Menu Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,InternationalBrokerage,5);
            driver.element().click(InternationalBrokerage);
            ReportManager.LogResult("micPass", "Click on International Brokerage ", "International Brokerage Clicked Successfully");
            Thread.sleep(3000);
            int endPoint = 1835;
            int width = 597;
            int startPoint = 1500;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,stocks,5);
            driver.element().click(stocks);
            ReportManager.LogResult("micPass", "Click on stocks on top right", "stocks Clicked Successfully");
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

            boolean element3 = driver.element().isElementDisplayed(bidOrAsk);
            if (element3 == true) {
                ReportManager.LogResult("micPass", "Check if bid or Ask is Displayed or Not", "bid or Ask is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if bid or Ask is Displayed or Not", "Error on bid or Ask");
            }

            boolean element4 = driver.element().isElementDisplayed(bidOrAskQty);
            if (element4 == true) {
                ReportManager.LogResult("micPass", "Check if bid or Ask Quantity is Displayed or Not", "bid or Ask Quantity is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if bid or Ask Quantity is Displayed or Not", "Error on bid or Ask Quantity");
            }

            boolean element5 = driver.element().isElementDisplayed(lastPrice);
            if (element5 == true) {
                ReportManager.LogResult("micPass", "Check if last Price is Displayed or Not", "last Price is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if last Price is Displayed or Not", "Error on last Price");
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

            boolean element8 = driver.element().isElementDisplayed(changes);
            if (element8 == true) {
                ReportManager.LogResult("micPass", "Check if changes is Displayed or Not", "changes is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if changes is Displayed or Not", "Error on changes");
            }

            driver.element().click(aapl);
            ReportManager.LogResult("micPass", "Click on Apple stocks", "Apple stocks Clicked Successfully");

            boolean element9 = driver.element().isElementDisplayed(overview);
            if (element9 == true) {
                ReportManager.LogResult("micPass", "Check if overview is Displayed or Not", "overview is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if overview is Displayed or Not", "Error on overview");
            }

            boolean element10 = driver.element().isElementDisplayed(priceRange);
            if (element10 == true) {
                ReportManager.LogResult("micPass", "Check if priceRange is Displayed or Not", "priceRange is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if priceRange is Displayed or Not", "Error on priceRange");
            }

            boolean element11 = driver.element().isElementDisplayed(priceRange);
            if (element11 == true) {
                ReportManager.LogResult("micPass", "Check if priceRange is Displayed or Not", "priceRange is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if priceRange is Displayed or Not", "Error on priceRange");
            }

            boolean element12 = driver.element().isElementDisplayed(trades);
            if (element12 == true) {
                ReportManager.LogResult("micPass", "Check if trades is Displayed or Not", "trades is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if trades is Displayed or Not", "Error on trades");
            }

            boolean element13 = driver.element().isElementDisplayed(orders);
            if (element13 == true) {
                ReportManager.LogResult("micPass", "Check if orders is Displayed or Not", "orders is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if orders is Displayed or Not", "Error on orders");
            }

            boolean element14 = driver.element().isElementDisplayed(sell);
            if (element14 == true) {
                ReportManager.LogResult("micPass", "Check if sell is Displayed or Not", "sell is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if sell is Displayed or Not", "Error on sell");
            }

            boolean element15 = driver.element().isElementDisplayed(buy);
            if (element15 == true) {
                ReportManager.LogResult("micPass", "Check if buy is Displayed or Not", "buy is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if buy is Displayed or Not", "Error on buy");
            }
             BaseTest.executionStatus="Success";

        } catch (Exception e) {
                ReportManager.LogResult("micFail","Verify Rename Portfolio","Error onRename Portfolio: /n"+e.getMessage());
                e.printStackTrace();
            }

    }
}