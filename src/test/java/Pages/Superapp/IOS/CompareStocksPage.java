package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CompareStocksPage {

    private final SHAFT.GUI.WebDriver driver;
    public CompareStocksPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    ReportManager reportManager;

    /////////// Locators ///////////

    private final By placeOrderBtn1 = AppiumBy.accessibilityId("com.alrajhicapital:id/place_order_0");
    private final By placeOrderBtn2 = AppiumBy.accessibilityId("com.alrajhicapital:id/place_order_1");

    ////////// Actions //////////

    @Step("Click on Compare button")
    public CompareStocksPage verifyOnPlaceOrderBtn() throws InterruptedException {
        driver.element().verifyThat(placeOrderBtn1).exists().perform();
        driver.element().verifyThat(placeOrderBtn2).exists().perform();
        ReportManager.LogResult("micPass", "Click on Compare button", "Clicked Successfully");
        return this;
    }

}
