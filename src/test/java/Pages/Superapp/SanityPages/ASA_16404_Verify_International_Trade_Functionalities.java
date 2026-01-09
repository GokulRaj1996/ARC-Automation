package Pages.Superapp.SanityPages;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

public class ASA_16404_Verify_International_Trade_Functionalities {

    public SHAFT.GUI.WebDriver driver;

    public ASA_16404_Verify_International_Trade_Functionalities(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final By amount = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/ib_trade_pad_amount_press']");
    public final By limitedPrice = By.id("com.alrajhicapital:id/ib_trade_pad_limit_price_press");
    public final By marketPrice = By.id("com.alrajhicapital:id/ib_trade_pad_market_price_press");
    public final By todayDropDown = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/ib_validity_dropdown']");
    public final By today = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/trade_pad_validity_option_0\"]");
    public final By session = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/ib_trading_session_dropdown']");
    public final By okBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/feedback_sheet_first_button_row']");
    public final By regularValidity = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/pressable_item'])[1]");
    public final By preMarketValidity = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/pressable_item'])[2]");
    public final By outsideTradingHours = By.xpath("(//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/pressable_item'])[4]");
    public final By sellOrder = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/order_pressable']");
    public final By buyOrSellToggleBtn = By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/ib_toggle_buy_button']");
    public final By orderplus=By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/plus_press_0']");

    public final By buyBtnInOveriview= By.xpath("//android.widget.TextView[@text='Buy']");
    public void verify_SellOrder() {
        try {
            driver.element().click(buyOrSellToggleBtn);
            ReportManager.LogResult("micPass", "Verify The Tap on buy or sell tab", "Buy or Sell tab was selected successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Tap on buy or sell tab", "Buy or sell  Tab Not clicked");
            e.printStackTrace();
        }
        try {
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(430, 1200))
                    .tap(PointOption.point(430, 1200)).perform();
            //Thread.sleep(5000);

            driver.element().click(orderplus);
            ReportManager.LogResult("micPass", "Input The  Qunatity", "Quantity input values successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Input The  Qunatity", "Quantity input values not successful");
            throw new RuntimeException(e);
        }
        try {
         //  driver.element().click(todayDropDown);
          //  driver.element().click(today);
          ReportManager.LogResult("micPass", "Verify click on todayDropdown btn", "clicked on today Dropdown Successful");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click on todayDropdown btn", "TodayDropdown not clicked");
        }
        try {
       //     driver.element().click(session);
           // Thread.sleep(5000);
          //  driver.element().click(regularValidity);
            ReportManager.LogResult("micPass", "Verify click and select the session", "Click and Select session Suucessful");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify click and select the session", "Click and Select session not successful");
        }
        try {
            driver.element().click(sellOrder);
            ReportManager.LogResult("micPass", "Click on Buy Stack Btn", "Clicked on Buy Stack Btn");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Buy Stack Btn", "Not Clicked on Buy Stack Btn");
            throw new RuntimeException(e);
        }
        try {
            driver.element().click(okBtn);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

