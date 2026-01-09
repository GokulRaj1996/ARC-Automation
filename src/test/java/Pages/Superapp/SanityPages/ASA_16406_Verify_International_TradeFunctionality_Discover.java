package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;

public class ASA_16406_Verify_International_TradeFunctionality_Discover {
    public SHAFT.GUI.WebDriver driver;

    public ASA_16406_Verify_International_TradeFunctionality_Discover(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

   // public static final By discoverBtn= By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/p, com.alrajhicapital:id/text_press']");
   public static final By discoverBtn=By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By gotItBtn=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/Got_it']");
   // public static final By explorerStocks=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/ib_explore_stocks']");
   public static final By explorerStocks=By.id("com.alrajhicapital:id/ib_explore_stocks");
    public static final By SidemenuScroll=By.id("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By skipBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/skip']");
    public static final By aAPLTradeStock=By.id("com.alrajhicapital:id/stock_row_press1");
    public static final By askBuyBtn=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/order_pressable']");
    public ASA_16406_Verify_International_TradeFunctionality_Discover verify_click_DiscoverBtn() {
    try {
        driver.element().click(discoverBtn);
        driver.element().click(gotItBtn);
        ReportManager.LogResult("micPass", "Click Discover Btn", "Clicked the Discover Btn Successful");
    } catch (Exception e) {
        ReportManager.LogResult("micFail", "Click Discover Btn", "Not Clicked the Discover Btn Successful");
        e.printStackTrace();
    }
        return this;
    }
public ASA_16406_Verify_International_TradeFunctionality_Discover verify_Click_ExploreStocks_InternationalBrokerage()
    {
       try{
           driver.getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"International Brokerage\"))")).click();
           driver.element().click(explorerStocks);
    ReportManager.LogResult("micPass","Click Explor Stocks under International Brokerage","Clicked the Explore Stocks");
       }catch (Exception e)
       {
           ReportManager.LogResult("micFail","Click Explor Stocks under International Brokerage","Not Clicked the Explore Stocks");
      e.printStackTrace();
       }
        return this;
    }
public ASA_16406_Verify_International_TradeFunctionality_Discover verify_Click_SkipBtn()
{
    try {

        driver.element().click(skipBtn);
        ReportManager.LogResult("micPass", "Verify Click on SkipBtn", "Skip Btn Clicked Successful");
    } catch (Exception e) {
        ReportManager.LogResult("micFail", "Verify Click on Skip Btn", "Skip Btn Not Clicked");
        e.printStackTrace();
    }
    return this;
}
public ASA_16406_Verify_International_TradeFunctionality_Discover verify_AskBuy()
{
    try{
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(760, 1980))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                .tap(PointOption.point(760, 1980))
                .perform();
        //driver.element().click(askBuyBtn);
        ReportManager.LogResult("micPass","Click AskBuyBtn","Clicked AskBuyBtn Suuccessful");
    } catch (Exception e) {
        ReportManager.LogResult("micFail","Click AskBuyBtn","Clicked AskBuyBtn Not Suuccessful");
   e.printStackTrace();
    }
    return this;
}
public ASA_16406_Verify_International_TradeFunctionality_Discover verify_Select_InternationalTRade_AAPL_Discover(){

        try {
          //  Thread.sleep(2000);
            utils.waitForElementToPresent(driver,aAPLTradeStock,5);
            driver.element().click(aAPLTradeStock);
                  } catch (Exception e) {
          e.printStackTrace();
        }
    return this;
}
    public ASA_16406_Verify_International_TradeFunctionality_Discover verify_AskSell()
    {
        try{
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(250, 1980))
                    .perform();
            ReportManager.LogResult("micPass","Click AskBuyBtn","Clicked AskBuyBtn Suuccessful");
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Click AskBuyBtn","Clicked AskBuyBtn Not Suuccessful");
            e.printStackTrace();
        }
        return this;
    }

}


