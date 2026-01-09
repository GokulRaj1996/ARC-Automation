package Pages.UPM.IOS;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NafathPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public NafathPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By openNafath_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/nafath_screen_continue_button");


    /// Actions ///

    @Step("Click on Open Nafath App")
    public NafathPage clickOpenAccountBtn() {
        if (device.equalsIgnoreCase("Android")) {
            driver.touch().tap(openNafath_BTN);
            Report.ReportManager.LogResult("micPass", "tap on Open Nafath Btn", "Open Nafath Btn Clicked Successfully");
        } else {
            System.out.println("IOS Code will be written here");
        }
        return this;
    }

    @Step("validate on nafath button")
    public NafathPage validateOnNafathButton() {
        driver.element().verifyThat(openNafath_BTN).exists().perform();
        Report.ReportManager.LogResult("micPass", "validate on nafath button", "Nafath Btn verified Successfully");
        return this;
    }


}
