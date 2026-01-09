package Pages.UPM.Android;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SkippedAndBeginPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public SkippedAndBeginPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By skip_BTN = By.id("com.alrajhicapital:id/open_account_open_account_skip_button");
    private final By skipIOS_BTN = By.id("com.alrajhicapital:id/open_account_open_account_skip_button");
    private final By Proceed_BTN = By.id("com.alrajhicapital:id/open_account_open_account_button");


    /// Actions ///
    @Step("Click on Skip button")
    public SkippedAndBeginPage clickOnSkipBtn() {
//        if (device.equalsIgnoreCase("Android")) {
            driver.touch().tap(skip_BTN);
            Report.ReportManager.LogResult("micPass", "tap on Skip Btn", "SkipBtn Clicked Successfully");
//        } else {
//            System.out.println("IOS Code will be written here");
//        }
        return this;
    }

    @Step("Click on Proceed button")
    public SkippedAndBeginPage clickOnProceedBtn() {
        if (device.equalsIgnoreCase("Android")) {
            driver.touch().tap(Proceed_BTN);
            Report.ReportManager.LogResult("micPass", "tap on Proceed Btn", "Proceed btn Clicked Successfully");
        } else {
            driver.touch().tap(Proceed_BTN);
            Report.ReportManager.LogResult("micPass", "tap on Proceed Btn", "Proceed btn Clicked Successfully");
            System.out.println("IOS Code will be written here");
        }
        return this;
    }


}
