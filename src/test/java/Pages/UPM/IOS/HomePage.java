package Pages.UPM.IOS;

import Pages.Superapp.IOS.PopUps;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class HomePage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    ReportManager reportManager;

    public HomePage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By avatarBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/avatar_press");
    private final By logOutBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_logout");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_logout_sheet_confirm_button");
    public static final By skipBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/sheet_skip_button_2");
    public static final By updateKYC_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/kyc_expired_sheet_update_kyc_button");
    public static final By renewExpiryID_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    public static final By continue_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By success_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");

    /// Actions ///

    @Step("Click on Avatar and logOut")
    public HomePage Logout() throws InterruptedException {
        reportManager = new ReportManager(driver);
        ReportManager.clickSkip();
        driver.element().verifyThat(avatarBtn).exists().perform();
        driver.touch().tap(avatarBtn);
        ReportManager.clickGotit();
        driver.element().verifyThat(logOutBtn).exists().perform();
        driver.element().click(logOutBtn);
        driver.element().click(confirmBtn);
        ReportManager.LogResult("micPass", "Click on Avatar and logOut", "LoggedOut Successfully");
        return this;
    }

    @Step("Click on Update KYC btn")
    public HomePage clickOnUpdateKYC() {
        driver.element().verifyThat(updateKYC_BTN).exists().perform();
        driver.element().click(updateKYC_BTN);
        new PopUps(driver).waitForLoaderToDisappear();
        ReportManager.LogResult("micPass", "Click on Update KYC btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on I have renewed it")
    public HomePage clickOnRenewID() throws InterruptedException {
        ReportManager.clickSkip();
        driver.element().verifyThat(renewExpiryID_BTN).exists().perform();
        driver.element().click(renewExpiryID_BTN);
        Report.ReportManager.LogResult("micPass", "Click on i have renew it btn", "Clicked Successfully");
        driver.element().verifyThat(continue_BTN).exists().perform();
        driver.element().verifyThat(success_TXT).text().equalsIgnoringCaseSensitivity("Your ID/Iqama has been updated successfully!");
        Report.ReportManager.LogResult("micPass", "Validate success message", "Clicked Successfully");
        driver.element().click(continue_BTN);
        Report.ReportManager.LogResult("micPass", "Click on continue btn", "Clicked Successfully");
        return this;
    }

}
