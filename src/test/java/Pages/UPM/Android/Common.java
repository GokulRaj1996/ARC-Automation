package Pages.UPM.Android;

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
    private final By openAccount_BTN = By.id("com.alrajhicapital:id/login_open_account_register");
    private final By BackBtn = AppiumBy.id("com.alrajhicapital:id/app_bar_back_button");
    private final By XBtn = AppiumBy.id("com.alrajhicapital:id/kyc_lms_stepper_close_button");
    private final By noExitBtn = AppiumBy.id("com.alrajhicapital:id/no");
    private final By yesExitBtn = AppiumBy.id("com.alrajhicapital:id/yes");
    private final By personalInfo_TXT = By.id("Personal information");
    //    private final By personalInfo_TXT = AppiumBy.accessibilityId("Authentication");
    private final By mailingDetails_TXT = By.id("com.alrajhicapital:id/upm_step_subtitle");
    private final By somethingWrongOk_BTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    // screen title
    private final By scrTitle_TXT = By.id("com.alrajhicapital:id/upm_step_title");
    private final By authenScrHeader_TXT = By.id("com.alrajhicapital:id/upm_header_title");
    //     private final By scrTitle_TXT = By.id("com.alrajhicapital:id/upm_step_subtitle");
    private final By doneBtn = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_first_button_row");

    private By ScrTitleAccessibilityID(String ScreenNameTitle) {
        return AppiumBy.id("com.alrajhicapital:id/upm_step_title");
    }

    /// Actions ///
    @Step("tap on Open Account ")
    public Common clickOpenAccountBtn() {

        driver.touch().tap(openAccount_BTN);
        Report.ReportManager.LogResult("micPass", "tap on Open Account Btn", "Open Account Btn Clicked Successfully");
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
    public Common ValidateUserMovedToScr(String ScrNameTitle) {

//            driver.element().verifyThat(personalInfo_TXT).text().isEqualTo("Personal information");
        driver.element().verifyThat(scrTitle_TXT).text().isEqualTo(ScrNameTitle);
        Report.ReportManager.LogResult("micPass", "Validate user back to personal information scr", "Back Successfully");
        return this;
    }

    @Step("Validate user back to personal information scr")
    public Common ValidateUserMovedToAuthenticationScr(String ScrNameTitle) {

//            driver.element().verifyThat(personalInfo_TXT).text().isEqualTo("Personal information");
        driver.element().verifyThat(authenScrHeader_TXT).text().isEqualTo(ScrNameTitle);
        Report.ReportManager.LogResult("micPass", "Validate user back to personal information scr", "Back Successfully");
        return this;
    }


    @Step("Validate user proceed to Mailing Details scr")
    public Common validateUserProceedToMailingDetails() {

        driver.element().verifyThat(mailingDetails_TXT).text().isEqualTo("Mailing Details");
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

        driver.element().verifyThat(noExitBtn).exists().perform();
        driver.touch().tap(noExitBtn);
        Report.ReportManager.LogResult("micPass", "tap on No EXIT btn", "Clicked Successfully");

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
        boolean eleStatus;

        try {
            Thread.sleep(3000);
            eleStatus = driver.getDriver().findElement(somethingWrongOk_BTN).isDisplayed();
        } catch (Exception e) {
            eleStatus = false;
        }

        if (eleStatus) {
            driver.touch().tap(somethingWrongOk_BTN);
            Report.ReportManager.LogResult("micPass", "click on ok btn in something went wrong btn", "Clicked Successfully");
        }
        return this;
    }


    public Common BackToHome() throws InterruptedException {
        System.out.println("Inside navigate Home ");
//        utils.tapByLocation(driver,doneBtn);
        final By HomeBtn = AppiumBy.id("com.alrajhicapital:id/homepage_tab_0");
//        Boolean homeBtnStatus = null;

        for (int i = 0; i < 5; i++) {
            System.out.println("Iteration # " + i);
            if(!utils.waitForElementToPresentBoolean(driver, HomeBtn, 2)) {
                driver.getDriver().navigate().back();
            }else {
                break;
            }
//            try {
//                Thread.sleep(2000);
//                homeBtnStatus = driver.getDriver().findElement(HomeBtn).isDisplayed();
//            } catch (Exception e) {
//                homeBtnStatus = false;
//            }
//            if (!homeBtnStatus) {
//                driver.getDriver().navigate().back();
//                System.out.println("Clicked Navigate Back");
//            } else {
//                break;
//            }
        }
        return this;
    }


}
