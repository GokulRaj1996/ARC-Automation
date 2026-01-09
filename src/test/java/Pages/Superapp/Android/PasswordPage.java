package Pages.Superapp.Android;

import Helper.OtpReader;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class PasswordPage {
    private SHAFT.GUI.WebDriver driver;

    public PasswordPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators ///////////
    private final By oldPassowrd = By.id("com.alrajhicapital:id/password_screen_old_password");
    private final By newPassword = By.id("com.alrajhicapital:id/password_screen_password");
    private final By confirmPassowrd = By.id("com.alrajhicapital:id/password_screen_confirm_password");
    private final By saveBtn = By.id("com.alrajhicapital:id/password_screen_save_button");
    private final By confirmBtn = By.id("com.alrajhicapital:id/password_change_sheet_confirm_button");
    private final By cancelBtn = By.id("com.alrajhicapital:id/password_change_sheet_cancel_button");

    private final By doneBtn = By.id("com.alrajhicapital:id/password_screen_save_button");
    public static final By forget_password = By.id("com.alrajhicapital:id/login_forgot_password");
    public static final By national_id = By.id("com.alrajhicapital:id/username_password_recovery_national_id_input");
    public static final By mobile_no = By.id("com.alrajhicapital:id/username_password_recovery_mobile_number_input");
    public static final By proceed_btn = By.id("com.alrajhicapital:id/username_password_recovery_proceed_button");
    public static final By otp_text = By.xpath("//android.widget.TextView[@text=\"One-Time Password\"]");
    public static final By password = By.id("com.alrajhicapital:id/password");
    public static final By confirm_password = By.id("com.alrajhicapital:id/confirm_password");
    public static final By submit = By.id("com.alrajhicapital:id/submit");
    public static final By click_anywhere = AppiumBy.accessibilityId("Enter your National ID / Iqama No. and mobile number to reset your password.");
    public static final By sit_environment = By.xpath("//android.widget.TextView[@text=\"SIT\"]");
    public static final By english_language = By.id("com.alrajhicapital:id/login_language_button");
    public static final By successMessage = By.id("com.alrajhicapital:id/submit");
    public static final By nationalIdErrormsg = By.xpath("//android.widget.TextView[@text='Please enter a valid National ID/ Iqama number']");
    public static final By mobileNumbnerErrormsg = By.id("com.alrajhicapital:id/username_password_recovery_mobile_number_input_error");
    public static final By forget_username = By.id("com.alrajhicapital:id/login_forget_username");


    ////////// Actions //////////
    Report.ReportManager ReportManager;

    @Step("Enter old password")
    public PasswordPage enterOldPassword(String passowrd) {
        ReportManager = new ReportManager(driver);
        driver.element().verifyThat(oldPassowrd).exists().perform();
        driver.element().click(oldPassowrd).type(oldPassowrd, passowrd);
        ReportManager.LogResult("micPass", "Click on oldPassowrd", "oldPassowrd Clicked Sucessfully");

        return this;
    }

    @Step("Enter new password")
    public PasswordPage enterNewPassword(String password) {
        driver.element().click(newPassword).type(newPassword, password);
        ReportManager.LogResult("micPass", "Click on newPassword", "newPassword Clicked Sucessfully");

        return this;
    }

    @Step("Re-enter new password")
    public PasswordPage enterConfirmPassword(String password) {
        driver.element().click(confirmPassowrd).type(confirmPassowrd, password);
        ReportManager.LogResult("micPass", "Click on confirmPassowrd", "confirmPassowrd Clicked Sucessfully");
        driver.touch().hideNativeKeyboard();

        return this;
    }

    @Step("Click on save button")
    public PasswordPage clickOnSaveButton() {
        driver.element().click(saveBtn);
        ReportManager.LogResult("micPass", "Click on saveBtn", "saveBtn Clicked Sucessfully");

        return this;
    }

    @Step("Click on confirm button")
    public PasswordPage clickOnConfirmButton() {
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.element().click(confirmBtn);
        ReportManager.LogResult("micPass", "Click on confirmBtn", "confirmBtn Clicked Sucessfully");

        return this;
    }

    @Step("Click on cancel button")
    public PasswordPage clickOnCancelButton() {
        driver.element().click(cancelBtn);
        ReportManager.LogResult("micPass", "Click on cancelBtn", "cancelBtn Clicked Sucessfully");

        return this;
    }

    @Step("Click on done button")
    public PasswordPage clickOnDoneButton() {
        driver.element().click(doneBtn);
        ReportManager.LogResult("micPass", "Click on doneBtn", "doneBtn Clicked Sucessfully");

        return this;
    }

    @Step("validate on the success screen of change passowrd")
    public PasswordPage validateOnSuccessScreen() {
        driver.verifyThat().element(doneBtn).exists().perform();
        ReportManager.LogResult("micPass", "Verify  on doneBtn", "doneBtn verified");

        return this;
    }

    public void forgotPasswordFunctionality(String invalidNationalId) {
        LoginPage loginpage;
        loginpage = new LoginPage(driver);
        try {
            ReportManager = new ReportManager(driver);
            loginpage.switchToSIT();
            loginpage.switchLanguage();
            utils.waitForElementToPresent(driver, forget_password, 5);
            driver.element().click(forget_password);
            ReportManager.LogResult("micPass", "Click on Forget Password", "Forget Password is Clicked");
            driver.element().click(national_id).type(national_id, invalidNationalId);
            ReportManager.LogResult("micPass", "Enter the NIN Number of Customer", "Customer NIN Number Entered Successfuly");
            // driver.element().click(click_anywhere);
            driver.touch().hideNativeKeyboard();
            BaseTest.executionStatus = "Success";


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Forget Password", "error in page /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Step("validate on the National Id error screen of change passowrd")
    public PasswordPage nationalIdErrorScreen() {
        driver.element().isElementDisplayed(nationalIdErrormsg);
        ReportManager.LogResult("micPass", "Error Message National Id visible", "Customer Mobile Number Entered Successfully");
        return this;
    }

    @Step("validate on the National Id error screen of change passowrd")
    public PasswordPage mobilePageErrorMessage() {
        driver.element().isElementDisplayed(mobileNumbnerErrormsg);
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Error Message Mobile Number Id visible", "Customer Mobile Number Entered Successfully");
        //BaseTest.executionStatus="Success";
        return this;

    }

    @Step("send mobile number screen of change passowrd")
    public PasswordPage sendMobileNumber(String mobileNumber) {
        driver.element().click(mobile_no).type(mobile_no, mobileNumber);
        ReportManager.LogResult("micPass", "Enter the Customer Mobile Number", "Customer Mobile Number Entered Successfully");
        //driver.element().click(click_anywhere);
        driver.touch().hideNativeKeyboard();
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("send mobile number screen of change passowrd")
    public PasswordPage clickonProceedbtn() {
        driver.element().click(proceed_btn);
        ReportManager.LogResult("micPass", "Click on Proceed Button disabled", "Proceed Button is disabled Successfully");
        return this;
    }

    public void forgotUserNameFunctionality(String invalidNationalId) {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(sit_environment);
            //  Thread.sleep(6000);
            utils.waitForElementToPresent(driver, english_language, 5);
            driver.element().click(english_language);
            //   Thread.sleep(6000);
            utils.waitForElementToPresent(driver, forget_password, 5);
            driver.element().click(forget_username);
            ReportManager.LogResult("micPass", "Click on Forget Password", "Forget Password is Clicked");
            driver.element().click(national_id).type(national_id, invalidNationalId);
            ReportManager.LogResult("micPass", "Enter the NIN Number of Customer", "Customer NIN Number Entered Successfuly");
            driver.touch().hideNativeKeyboard();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Forget Password", "error in page /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}