package Pages.UPM.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Common extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public Common(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By openAccount_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/login_open_account_register");
    private final By BackBtn =  AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    private final By XBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/kyc_lms_stepper_close_button");
    private final By noExitBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/no");
    private final By yesExitBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/yes");
    private final By personalInfo_TXT = AppiumBy.accessibilityId("Personal information");
    //    private final By personalInfo_TXT = AppiumBy.accessibilityId("Authentication");
    private final By mailingDetails_TXT = By.xpath("(//android.widget.TextView[@content-desc=\"Mailing Details\"])[1]");
    private final By somethingWrongOk_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By screenSubtitle_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/upm_step_subtitle");
    private final By screenTitle_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/upm_step_title");
    private final By authenticationTitle_txt = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"Authentication\"]");
    private final By MaritalStatus_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/marital_status");



    /// Actions ///
    @Step("tap on Open Account ")
    public Common clickOpenAccountBtn() {
        if (device.equalsIgnoreCase("Android")) {
            driver.touch().tap(openAccount_BTN);
            Report.ReportManager.LogResult("micPass", "tap on Open Account Btn", "Open Account Btn Clicked Successfully");
        } else {
            System.out.println("IOS Code will be written here");
        }
        return this;
    }

    @Step("tap on Back btn")
    public Common clicOnBack() {
            driver.element().verifyThat(BackBtn).exists().perform();
            driver.touch().tap(BackBtn);
            Report.ReportManager.LogResult("micPass", "tap on Back btn", "Clicked Successfully");
        return this;
    }

    @Step("Validate user back to personal information scr")
    public Common validateMartialStatusBtn() {
            driver.element().verifyThat(MaritalStatus_DM).exists().perform();
            Report.ReportManager.LogResult("micPass", "Validate user back to personal information scr", "Back Successfully");
        return this;
    }
    @Step("Validate user back to personal information scr")
    public Common validateOnAuthenticationText() {
            driver.element().verifyThat(authenticationTitle_txt).exists().perform();
            Report.ReportManager.LogResult("micPass", "Validate user back to personal information scr", "Back Successfully");
        return this;
    }
    @Step("Validate user back to personal information scr")
    public Common validateOnTitleText(String ScrNameTitle) {
//            driver.element().verifyThat(personalInfo_TXT).text().isEqualTo("Personal information");
            driver.element().verifyThat(screenTitle_txt).text().isEqualTo(ScrNameTitle);
            Report.ReportManager.LogResult("micPass", "Validate user back to personal information scr", "Back Successfully");
        return this;
    }
    @Step("Validate user back to personal information scr")
    public Common ValidateUserMovedToScr(String ScrNameTitle) {
//            driver.element().verifyThat(personalInfo_TXT).text().isEqualTo("Personal information");
            driver.element().verifyThat(screenSubtitle_txt).text().isEqualTo(ScrNameTitle);
            Report.ReportManager.LogResult("micPass", "Validate user back to personal information scr", "Back Successfully");
        return this;
    }

    @Step("Validate user proceed to Mailing Details scr")
    public Common validateUserProceedToMailingDetails() {
            driver.element().verifyThat(screenSubtitle_txt).text().isEqualTo("Mailing Details");
            Report.ReportManager.LogResult("micPass", "Validate user proceed to Mailing Details scr", "Back Successfully");
        return this;
    }

    @Step("tap on X btn")
    public Common clicOnXMark() {
            driver.element().verifyThat(XBtn).exists().perform();
            driver.touch().tap(XBtn);
            Report.ReportManager.LogResult("micPass", "tap on X btn", "Clicked Successfully");
        return this;
    }

    @Step("tap on No EXIT btn")
    public Common clicOnNoExitBtn() {
        if (device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(noExitBtn).exists().perform();
            driver.touch().tap(noExitBtn);
            Report.ReportManager.LogResult("micPass", "tap on No EXIT btn", "Clicked Successfully");
        } else {
            System.out.println("IOS Code will be written here");
        }
        return this;
    }

    @Step("tap on Yes EXIT btn")
    public Common clicOnYesExitBtn() {
            driver.element().verifyThat(yesExitBtn).exists().perform();
            driver.touch().tap(yesExitBtn);
            Report.ReportManager.LogResult("micPass", "tap on Yes EXIT btn", "Clicked Successfully");
        return this;
    }

    @Step("click on ok btn in something went wrong btn")
    public Common clickOnOKSomethingWrong() {
        if (utils.waitForElementToPresentBoolean(driver,somethingWrongOk_BTN,5)) {
            driver.touch().tap(somethingWrongOk_BTN);
            Report.ReportManager.LogResult("micPass", "click on ok btn in something went wrong btn", "Clicked Successfully");
        }
        return this;
    }


}
