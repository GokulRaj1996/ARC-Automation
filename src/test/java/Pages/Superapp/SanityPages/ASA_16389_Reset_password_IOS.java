package Pages.Superapp.SanityPages;

import Pages.Superapp.IOS.CashTransfersPage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy;

import java.time.Duration;

public class ASA_16389_Reset_password_IOS {

    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16389_Reset_password_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;

    }

    public static final By forget_password = By.name("com.alrajhicapital:id/login_forgot_password");
    public static final By national_id = By.name("com.alrajhicapital:id/username_password_recovery_national_id_input");
    public static final By mobile_no = By.name("com.alrajhicapital:id/username_password_recovery_mobile_number_input");
    public static final By proceed_btn = By.name("com.alrajhicapital:id/username_password_recovery_proceed_button");
    public static final By otp_text = By.xpath("//android.widget.TextView[@text=\"One-Time Password\"]");
    public static final By password = By.name("com.alrajhicapital:id/password");
    public static final By confirm_password = By.name("com.alrajhicapital:id/confirm_password");
    public static final By submit = By.name("com.alrajhicapital:id/submit");
    public static final By click_anywhere = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[2]");
    public static final By sit_environment = AppiumBy.accessibilityId("com.alrajhicapital:id/login_environment_sit");
    public static final By english_language = AppiumBy.accessibilityId("com.alrajhicapital:id/login_language_button");
    public static final By alertAllow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Allow\"]");
    public static final By ViewPWD1 = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/input_eye_icon\"])[1]");
    public static final By ViewPWD2 = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/input_eye_icon\"])[2]");
    public static final By successMessage = By.name("com.alrajhicapital:id/submit");

    public void passwd(String newpassword) {
        try {
            ReportManager = new ReportManager(driver);
            Actions HideKeyboard = new Actions(driver.getDriver());
            boolean alertAllowFlag, sit_environmentFlag, english_languageFlag;
            try {
                driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                alertAllowFlag = driver.getDriver().findElement(alertAllow).isDisplayed();
            } catch (Exception e) {
                alertAllowFlag = false;
            }
            if (alertAllowFlag) {
                driver.element().click(alertAllow);
            }
            try {
                driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
                sit_environmentFlag = driver.getDriver().findElement(sit_environment).isDisplayed();
            } catch (Exception e) {
                sit_environmentFlag = false;
            }
            if (sit_environmentFlag) {
                driver.element().click(sit_environment);
            }

            try {
                driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
                english_languageFlag = driver.getDriver().findElement(english_language).isDisplayed();
            } catch (Exception e) {
                english_languageFlag = false;
            }
            if (english_languageFlag) {
                driver.element().click(english_language);
            }
            driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
            driver.element().click(forget_password);
            ReportManager.LogResult("micPass", "Click on Forget Password", "Forget Password is Clicked");
            driver.element().click(national_id).typeAppend(national_id, "1200343018");
            ReportManager.LogResult("micPass", "Enter the NIN Number of Customer", "Customer NIN Number Entered Successfuly");
            driver.element().click(click_anywhere);
            driver.element().click(mobile_no).typeAppend(mobile_no, "574639760");
            ReportManager.LogResult("micPass", "Enter the Customer Mobile Number", "Customer Mobile Number Entered Successfully");
            driver.element().click(click_anywhere);
            driver.element().click(proceed_btn);
            ReportManager.LogResult("micPass", "Click on Proceed Button", "Proceed Button is Clicked Successfully");
            Thread.sleep(30000);
//			Actions actions = new Actions(driver.getDriver());
//		    actions.sendKeys(OtpReader.otpReader()).perform();
            new CashTransfersPage(driver).enterOtp();
            driver.element().typeAppend(password, newpassword);
            HideKeyboard.sendKeys(Keys.RETURN);
            driver.element().click(ViewPWD1);
            ReportManager.LogResult("micPass", "Enter the New Password ", newpassword + " - New Password Entered Successfully");
            driver.element().typeAppend(confirm_password, newpassword);
            HideKeyboard.sendKeys(Keys.RETURN);
            driver.element().click(ViewPWD2);
            ReportManager.LogResult("micPass", "Enter the Confirm Password ", newpassword + " - Confirm Password Entered Successfully");
            driver.element().click(submit);
            ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
            Boolean elementstus = driver.element().isElementDisplayed(successMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                driver.element().click(submit);
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Reset Password");
            }
            BaseTest.executionStatus = "Success";


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Forget Password", "error in page /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
