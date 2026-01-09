package Pages.Superapp.Android;

import Helper.utils;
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
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class TradePadValidity {
    private SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public TradePadValidity(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    private final By plusBtnUpdatePage = By.id("com.alrajhicapital:id/plus_quantity");

    private final By quickNavigationBtn = By.id("com.alrajhicapital:id/home_trade_button");


    //private final By quickNavigationBtn = By.xpath("//android.widget.TextView[@text='\uE977']");
    private final By aapleStock = By.xpath("//android.widget.TextView[@text='AAPL']");

    private final By marketPriceBtn = By.id("com.alrajhicapital:id/trade_pad_market_price_button");

    private final By quantityInput = By.id("com.alrajhicapital:id/trade_pad_quantity_input");

    private final By buyBtn = By.id("com.alrajhicapital:id/trade_pad_place_order_button");
    private final By quantityInputIOS = By.id("com.alrajhicapital:id/trade_pad_quantity_input");

    private final By allBuyingPowerBtn = By.id("com.alrajhicapital:id/trade_pad_all_button");
    private final By tradePade_ValidityDropDown = By.id("com.alrajhicapital:id/trade_pad_validity_dropdown");

    private final By tillCancellation = AppiumBy.id("com.alrajhicapital:id/list_item_2");

    @Step("click on quick navigation button")
    public TradePadValidity clickOnQuickNavigation() {
        driver.touch().tap(quickNavigationBtn);
        Report.ReportManager.LogResult("micPass", "click on quick navigation btn btn", "quick navigation btn clicked Successfully");
        return this;
    }

    @Step("click on Validity DropDaown")
    public TradePadValidity clickOnValidityDropDown() {
        driver.touch().tap(tradePade_ValidityDropDown);
        Report.ReportManager.LogResult("micPass", "click on Validity DropDown btn", " Validity DropDown btn clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("click on quick navigation button")
    public TradePadValidity clickOnTillCancellation() {
        driver.touch().tap(tillCancellation);
        Report.ReportManager.LogResult("micPass", "click on till cancellation btn", "till cancellation clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on trade global button")
    public TradePadValidity clickOnTradeGlobal() {

        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(563, 1726))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(563, 1726))
                .perform();

        Report.ReportManager.LogResult("micPass", "click on trade global btn btn", " trade global btn clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public TradePadValidity clickOnTradeLocal() {

        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(563, 1380))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(563, 1380))
                .perform();

        Report.ReportManager.LogResult("micPass", "click on trade global btn btn", " trade global btn clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on stock")
    public TradePadValidity clickOnStock() {
        driver.touch().tap(aapleStock);
        Report.ReportManager.LogResult("micPass", "click on apple stock", "apple stock clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Select market price")
    public TradePadValidity selectMarketPrice() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(marketPriceBtn);
            Thread.sleep(2000);
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");
            //BaseTest.executionStatus = "Success";
        } else {
            driver.touch().tap(marketPriceBtn);

            ReportManager.LogResult("micPass", "Click on marketPriceBtn", "marketPriceBtn Clicked Successfully");
            //BaseTest.executionStatus = "Success";
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public TradePadValidity enterStockQuantity(String quantity) throws Exception {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().click(quantityInput);
            Thread.sleep(5000);
            driver.element().typeAppend(quantityInput, quantity);
            // .touch();
            driver.element().touch().hideNativeKeyboard();
            System.out.println("inside if");
        } else {
            driver.element().typeAppend(quantityInputIOS, quantity)
                    .touch().tap(allBuyingPowerBtn);
        }

        Report.ReportManager.LogResult("micPass", "enter stock quantity", "stock quantity entered Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on Buy button")
    public TradePadValidity clickOnBuyBtn() {
        driver.touch().tap(buyBtn);
        Report.ReportManager.LogResult("micPass", "click on buy btn", "Buy btn clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("click on plus button in edit order page")
    public TradePadValidity clickOnPlusBtnEditPage() {
        driver.touch().tap(plusBtnUpdatePage).tap(plusBtnUpdatePage);
        Report.ReportManager.LogResult("micPass", "click on plus button", "plus btn clicked Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


}
