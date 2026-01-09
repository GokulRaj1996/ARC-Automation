package Pages.UPM.Android;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class HomePage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    ReportManager reportManager;

    public HomePage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By avatarBtn = By.id("com.alrajhicapital:id/avatar_press");
    private final By logOutBtn = By.id("com.alrajhicapital:id/settings_accordions_logout");
    private final By confirmLogOutBtn = By.id("com.alrajhicapital:id/main_drawer_logout_sheet_confirm_button");
    public static final By scrollV = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By skipBTN = By.id("com.alrajhicapital:id/sheet_skip_button_2");
    public static final By updateKYC_BTN = By.id("com.alrajhicapital:id/kyc_expired_sheet_update_kyc_button");
    public static final By renewExpiryID_BTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_column");
    public static final By continue_BTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By success_TXT = By.id("com.alrajhicapital:id/feedback_sheet_title");
    public static final By discoverTab = By.id("com.alrajhicapital:id/homepage_tab_4");


    /// Actions ///

    @Step("Click on Avatar and logOut")
    public HomePage Logout() throws InterruptedException {
        reportManager = new ReportManager(driver);

        ReportManager.clickSkip();
        driver.element().verifyThat(avatarBtn).exists().perform();
        driver.touch().tap(avatarBtn);
        reportManager.clickGotit();
        driver.element().touch().swipeElementIntoView(scrollV, logOutBtn, TouchActions.SwipeDirection.DOWN);
        driver.element().verifyThat(logOutBtn).exists().perform();
        driver.element().click(logOutBtn).click(confirmLogOutBtn);

        Report.ReportManager.LogResult("micPass", "Click on Avatar and logOut", "LoggedOut Successfully");

        return this;
    }

    @Step("Click on Update KYC btn")
    public HomePage clickOnUpdateKYC() throws InterruptedException {
//        reportManager.clickSkip();
        driver.element().verifyThat(updateKYC_BTN).exists().perform();
        driver.element().click(updateKYC_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Update KYC btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on I have renewed it")
    public HomePage clickOnRenewID() throws InterruptedException {
        reportManager.clickSkip();
        driver.element().verifyThat(renewExpiryID_BTN).exists().perform();
        driver.element().click(renewExpiryID_BTN);
        Report.ReportManager.LogResult("micPass", "Click on i have renew it btn", "Clicked Successfully");
        driver.element().verifyThat(continue_BTN).exists().perform();
        driver.element().assertThat(success_TXT).text().equalsIgnoringCaseSensitivity("Your ID/Iqama has been updated successfully!");
        Report.ReportManager.LogResult("micPass", "Validate success message", "Clicked Successfully");
        BaseTest.executionStatus = "Success";
        driver.element().click(continue_BTN);
        Report.ReportManager.LogResult("micPass", "Click on continue btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on Discover Tab")
    public HomePage clickOnDiscoverTab() throws InterruptedException {
        driver.element().verifyThat(discoverTab).exists().perform();
        driver.element().click(discoverTab);
        ReportManager.clickGotit();
        Report.ReportManager.LogResult("micPass", "Click on Discover Tab", "Clicked Successfully");
        return this;
    }

}
