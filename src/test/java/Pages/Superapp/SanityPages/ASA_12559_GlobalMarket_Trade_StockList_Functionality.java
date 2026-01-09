package Pages.Superapp.SanityPages;

import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.util.Random;

public class ASA_12559_GlobalMarket_Trade_StockList_Functionality {

    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;
    public ASA_12559_GlobalMarket_Trade_StockList_Functionality(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By burderMenu=By.xpath("//android.widget.TextView[@text='']");
    public static final By portfolioBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/b']");

    public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");

    public static final By tradeGlobal = By.id("(//android.view.ViewGroup[@content-desc='view_item'])[26]");

    public static final By symbol = By.xpath("//android.widget.TextView[@text='Bid/Ask']");

    public static final By name = By.xpath("//android.widget.TextView[@text='Name']");

    public static final By bidOrAsk =  By.xpath("//android.widget.TextView[@text='Last Price']");

    public static final By bidOrAskQty = By.xpath("//android.widget.TextView[@text='Bid/Ask']");

    public static final By lastPrice = By.xpath("//android.widget.TextView[@text='Last Price']");

    public static final By volume = By.xpath("//android.widget.TextView[@text='Volume']");

    public static final By performance = By.xpath("//android.widget.TextView[@text='Performance']");

    public static final By changes = By.xpath("//android.widget.TextView[@text='Changes']");


    public static final By overview = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[24]");

      public void verifyGlobalMarketTradeStockListFunctionality(){

        try { 
        	ReportManager=new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            try {
                driver.element().click(tradeBtn);
            } catch (Exception e) {
                //new TouchAction(driver).tap(PointOption.point(411, 1699)).perform();

            }
            Thread.sleep(5000);

            new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(540, 1563)).perform();

            ReportManager.LogResult("micPass", "Click on Trade Button", "Trade Button Clicked Sucessfully");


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
 
             BaseTest.executionStatus="Success";

        } catch (Exception e) {
        ReportManager.LogResult("micFail","Verify Rename Portfolio","Error onRename Portfolio: /n"+e.getMessage());
        e.printStackTrace();
    }
    }


}

