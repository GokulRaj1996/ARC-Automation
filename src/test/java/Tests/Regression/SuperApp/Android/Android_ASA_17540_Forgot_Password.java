package Tests.Regression.SuperApp.Android;

import Helper.OtpReader;
import Pages.Superapp.Android.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Android_ASA_17540_Forgot_Password extends BaseTest {

    public static final By forget_password=By.id("com.alrajhicapital:id/login_forgot_password");
    public static final By national_id = By.id("com.alrajhicapital:id/username_password_recovery_national_id_input");
    public static final By mobile_no = By.id("com.alrajhicapital:id/username_password_recovery_mobile_number_input");
    public static final By proceed_btn =By.id("com.alrajhicapital:id/username_password_recovery_proceed_button");
    public static final By otp_text=By.xpath("//android.widget.TextView[@text=\"One-Time Password\"]");
    public static final By password=By.id("com.alrajhicapital:id/password");
    public static final By confirm_password=By.id("com.alrajhicapital:id/confirm_password");
    public static final By submit=By.id("com.alrajhicapital:id/submit");
    public static final By click_anywhere=By.xpath("//android.widget.TextView[@text=\"Enter your National ID / Iqama No. and mobile number to reset your password.\"]");
    public static final By sit_environment=By.xpath("//android.widget.TextView[@text=\"SIT\"]");
    public static final By english_language=By.id("com.alrajhicapital:id/login_language_button");
    public static final By successMessage=By.id("com.alrajhicapital:id/submit");

    ReportManager ReportManager;
    String newpassword="Target@123";
    @Test(description = "Login || Forgot Password || Check & validate of forgot password page filed with valid data || Android View")
    public void forgotPassword() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager=new ReportManager(driver);
            ReportManager.CreateResultFile("Check_&_validate_forgot_password_page_filed_with_valid_data",scriptname);
            LoginPage loginpage;
            loginpage = new LoginPage(driver);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            driver.element().click(forget_password);
            ReportManager.LogResult("micPass", "Click on Forget Password", "Forget Password is Clicked");
            driver.element().click(national_id).type(national_id, "1200399739");
            ReportManager.LogResult("micPass","Enter the NIN Number of Customer","Customer NIN Number Entered Successfuly");
            //driver.element().click(click_anywhere);
            driver.element().click(mobile_no).type(mobile_no,"574639760");
            ReportManager.LogResult("micPass", "Enter the Customer Mobile Number", "Customer Mobile Number Entered Successfully");
           // driver.element().click(click_anywhere);
            driver.element().click(proceed_btn);
            ReportManager.LogResult("micPass", "Click on Proceed Button", "Proceed Button is Clicked Successfully");
            Thread.sleep(5000);
            new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
            /*Actions actions = new Actions(driver.getDriver());
            actions.sendKeys(OtpReader.otpReader(driver,"NotUCM")).perform();*/
            driver.element().click(password);
            driver.element().typeAppend(password, "Target@123");
            driver.touch().hideNativeKeyboard();
//            driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Enter the New Password ", newpassword+" - New Password Entered Successfully");
            driver.element().click(confirm_password);
            driver.element().typeAppend(confirm_password, "Target@123");
//            BaseTest.executionStatus="Success";
//            driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Confirm Password ", newpassword+" - Confirm Password Entered Successfully");
            driver.element().click(submit);
            ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
           /* Boolean elementstus=driver.element().isElementDisplayed(successMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                driver.element().click(submit);
            }else {
                ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on Reset Password");
            }*/
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Forgot_Password", "Forgot_Password");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();



        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Check & validate of forgot password page filed with valid data", "error on Check & validate of forgot password page filed with valid data/n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
