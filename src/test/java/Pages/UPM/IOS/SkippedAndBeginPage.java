package Pages.UPM.IOS;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SkippedAndBeginPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public SkippedAndBeginPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By skip_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/open_account_open_account_skip_button");
    private final By skipIOS_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/open_account_open_account_skip_button");
    private final By proceed_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/open_account_open_account_button");


    /// Actions ///
    @Step("Click on Skip button")
    public SkippedAndBeginPage clickOnSkipBtn() {
        driver.element().verifyThat(skip_BTN).exists().perform();
        driver.touch().tap(skip_BTN);
        Report.ReportManager.LogResult("micPass", "tap on Skip Btn", "SkipBtn Clicked Successfully");
        return this;
    }

    @Step("Click on Proceed button")
    public SkippedAndBeginPage clickOnProceedBtn() {
        driver.element().verifyThat(proceed_BTN).exists().perform();
        driver.touch().tap(proceed_BTN);
        Report.ReportManager.LogResult("micPass", "tap on Proceed Btn", "Proceed btn Clicked Successfully");
        return this;
    }


}
