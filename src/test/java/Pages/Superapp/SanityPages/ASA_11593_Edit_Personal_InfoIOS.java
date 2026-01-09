package Pages.Superapp.SanityPages;

import java.time.Duration;

import Pages.Superapp.IOS.TopBar;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class ASA_11593_Edit_Personal_InfoIOS {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_11593_Edit_Personal_InfoIOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

   public static final By personalinfoLink = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_0");
    public static final By editEmail = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_information_edit_email_button");
    public static final By emailInput = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_email_email_input");
    public static final By confirmEmailInput = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_email_confirm_email_input");
    public static final By DoneBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By emailSaveBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_email_save_button");
    public static final By editMobile = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_information_edit_phone_number_button");
    public static final By backLink = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    public static final By gotitBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
    public static final By KeyboaredReturn = AppiumBy.accessibilityId("Return");
    public static final By OTPContainer = AppiumBy.accessibilityId("com.alrajhicapital:id/otp_verification_sheet_otp_container");
    public static final By HomeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
    public static final By burderMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");

    public void editpersonalInfo() {

        try {
            ReportManager = new ReportManager(driver);
          new TopBar(driver).clickOnProfileIcon();
            ReportManager.LogResult("micPass", "Click on Personal Info Link", "Personal Info Link Clicked Sucessfully");
            driver.element().click(personalinfoLink);
            ReportManager.LogResult("micPass", "Click on profile icon", "icon Clicked Successfully");
            driver.element().click(editEmail);
            ReportManager.LogResult("micPass", "Edit Email", "User can Edit Email");
            driver.element().click(backLink);
            driver.element().click(editMobile);
            ReportManager.LogResult("micPass", "Edit Mobile Number", "User can Edit Mobile Number");
            driver.element().click(backLink).click(backLink).click(backLink);
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Edit Personal Info", "Error on Edit Personal Info: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
