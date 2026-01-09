package Pages.Superapp.SanityPages;

import Helper.utils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;


public class ASA_16445_Superapp_Password_To_validate_Password_functionality_IOS {

    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16445_Superapp_Password_To_validate_Password_functionality_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discover_icon = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");//new element
    public static final By got_it = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
    public static final By setting = AppiumBy.accessibilityId("com.alrajhicapital:id/discover_settings");
    public static final By password_text = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_1");
    public static final By old_password_text = AppiumBy.accessibilityId("com.alrajhicapital:id/password_screen_old_password");
    public static final By new_password_text = AppiumBy.accessibilityId("com.alrajhicapital:id/password_screen_password");
    public static final By confirm_new_password_text = AppiumBy.accessibilityId("com.alrajhicapital:id/password_screen_confirm_password");
    public static final By click_any_where = AppiumBy.accessibilityId("com.alrajhicapital:id/i");
    public static final By save_button = AppiumBy.accessibilityId("com.alrajhicapital:id/password_screen_save_button");
    public static final By confirm_button = AppiumBy.accessibilityId("com.alrajhicapital:id/password_change_sheet_confirm_button");


    public void changepassword_ios() {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "discover_icon", "discover_icon is clicked");
            driver.element().click(got_it);
            //	Thread.sleep(3000);
            utils.waitForElementToPresent(driver, setting, 5);
            driver.element().click(setting);
            ReportManager.LogResult("micPass", "setting ", "setting button is clicked");
            driver.element().click(got_it);
            driver.element().click(password_text);
            ReportManager.LogResult("micPass", "password", "password is clicked");
            //	Thread.sleep(3000);
            utils.waitForElementToPresent(driver, old_password_text, 5);
            driver.element().click(old_password_text).typeAppend(old_password_text, "Qwe123");
            ReportManager.LogResult("micPass", "old password field", "old password is typed");
            driver.element().click(new_password_text).typeAppend(new_password_text, "Abc123");
            ReportManager.LogResult("micPass", "new passowrd field", "New password is entered");
            driver.element().click(confirm_new_password_text).typeAppend(confirm_new_password_text, "Abc123");
            ReportManager.LogResult("micPass", "new passowrd field", "New password is entered");
            driver.element().click(click_any_where);
            driver.element().click(save_button);
            ReportManager.LogResult("micPass", "Save Button ", "Save Button is clicked");
            driver.element().click(confirm_button);
            ReportManager.LogResult("micPass", "Confirm Button", "Confirm Button is Clicked");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate Password Functionality", "errror in  Validate Password Functionality /n" + e.getMessage());
            e.printStackTrace();


        }


    }

}


