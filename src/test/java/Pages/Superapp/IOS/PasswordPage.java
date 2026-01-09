package Pages.Superapp.IOS;

import Helper.RandomStrings;
import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import com.shaft.validation.Validations;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PasswordPage {
    private SHAFT.GUI.WebDriver driver;

    public  String NewPassword;
    public PasswordPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    private static final String PASSWORD_FILE = "password.properties";

    // Method to generate and store the password
    public static void storePassword(String password) throws IOException {
        Properties props = new Properties();
        props.setProperty("password", password);
        try (FileOutputStream outputStream = new FileOutputStream(PASSWORD_FILE)) {
            props.store(outputStream, "Stored Password");
        }
    }

    // Method to retrieve the stored password
    public static String getStoredPassword() throws IOException {
        Properties props = new Properties();
        try (FileInputStream inputStream = new FileInputStream(PASSWORD_FILE)) {
            props.load(inputStream);
        }
        return props.getProperty("password");
    }
    //////////// Locators ///////////
    private final By returnKeyboard_Btn = AppiumBy.accessibilityId("Return");
    private final By oldPassowrd = AppiumBy.accessibilityId("com.alrajhicapital:id/password_screen_old_password");
    private final By newPassword_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/password_screen_password");
    private final By confirmPassowrd_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/password_screen_confirm_password");
    private final By submit_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/submit");
    private final By login_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/login_login_button");

    private final By saveBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/password_screen_save_button");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/password_change_sheet_confirm_button");
    private final By cancelBtn = By.id("com.alrajhicapital:id/password_change_sheet_cancel_button");

    private final By doneBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By passwordSuccessMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/subtitle_text");

    ////////// Actions //////////
    @Step("Enter old password")
    public PasswordPage enterOldPassword(String passowrd){
        driver.element().verifyThat(oldPassowrd).exists().perform();
        driver.element().click(oldPassowrd).typeAppend(oldPassowrd,passowrd);
        ReportManager.LogResult("micPass","Click on oldPassowrd","oldPassowrd Clicked Sucessfully");
        return this;
    }

    @Step("Enter new password from profile Scr")
    public PasswordPage enterNewPassword(String password){
        driver.element().click(newPassword_IN).typeAppend(newPassword_IN,password);
        ReportManager.LogResult("micPass","Click on newPassword","newPassword Clicked Sucessfully");
        return this;
    }
    @Step("Enter new password from Login scr")
    public PasswordPage enterNewPassword_Login(){
        String NPassword = "Targ@" + RandomStrings.GeneratingRandomNumbers(4);
        NewPassword = NPassword;
        System.out.println("The new password is  "+NewPassword );
        driver.element().click(newPassword_IN).typeAppend(newPassword_IN,NewPassword);
        ReportManager.LogResult("micPass","Click on newPassword","newPassword Clicked Successfully");

        return this;
    }

    @Step("Re-enter new password from Profile")
    public PasswordPage enterConfirmPassword(String password){
        driver.element().click(confirmPassowrd_IN).typeAppend(confirmPassowrd_IN,password).click(confirmPassowrd_IN);
        clickOnReturnKeyboard();
        ReportManager.LogResult("micPass","Click on confirmPassowrd","confirmPassowrd Clicked Sucessfully");
        return this;
    }
    @Step("Click on return in the ios keyboard")
    public PasswordPage clickOnReturnKeyboard() {
        driver.element().click(returnKeyboard_Btn);
        ReportManager.LogResult("micPass", "Click on return Btn", "return Clicked Sucessfully");

        return this;
    }

    @Step("Re-enter new password from Login Scr")
    public PasswordPage enterConfirmPassword_Login(){
        System.out.println("The Confirm password is  "+ NewPassword );
        driver.element().click(confirmPassowrd_IN).typeAppend(confirmPassowrd_IN,NewPassword)
                .click(returnKeyboard_Btn);
        ReportManager.LogResult("micPass","Click on confirmPassowrd","confirmPassowrd Clicked Successfully");
        return this;
    }



    @Step("Validate Submit button is Disabled")
    public PasswordPage ValidateDisabledSubmitBTN(){

//        Boolean elementStatus = driver.getDriver().findElement(submit_BTN).isDisplayed();
        Validations.verifyThat().element(driver.getDriver(), submit_BTN).isDisabled().perform();
        ReportManager.LogResult("micPass","Validate Submit button is Disabled","SubmitBTN Clicked Successfully");

        return this;
    }

    @Step("Validate Submit button is Enabled")
    public PasswordPage ValidateEnabledSubmitBTN(){
        Assert.assertTrue(driver.element().getAttribute(submit_BTN,"enabled").equalsIgnoreCase("true"));
        ReportManager.LogResult("micPass","Validate Submit button is Enabled","SubmitBTN Enabled Successfully");
        return this;
    }


    @Step("Click on Submit button")
    public PasswordPage clickOnSubmitBTN(){
        driver.element().click(submit_BTN);
        ReportManager.LogResult("micPass","Click on SubmitBtn","SubmitBTN Clicked Successfully");

        return this;
    }
        @Step("Validate success change password")
    public PasswordPage validateSuccessForgetPass(){
        driver.element().verifyThat(login_BTN).exists().perform();
        ReportManager.LogResult("micPass","Validate success change password","Validated Successfully");

        return this;
    }




    @Step("Click on save button")
    public PasswordPage clickOnSaveButton() throws InterruptedException {
        Thread.sleep(3000);
        driver.element().click(saveBtn);
        Thread.sleep(3000);
        ReportManager.LogResult("micPass","Click on saveBtn","saveBtn Clicked Successfully");

        return this;
    }
    @Step("Click on confirm button")
    public PasswordPage clickOnConfirmButton(){
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.element().click(confirmBtn);
        ReportManager.LogResult("micPass","Click on confirmBtn","confirmBtn Clicked Sucessfully");

        return this;
    }
    @Step("Click on cancel button")
    public PasswordPage clickOnCancelButton(){
        driver.element().click(cancelBtn);
        ReportManager.LogResult("micPass","Click on cancelBtn","cancelBtn Clicked Sucessfully");

        return this;
    }
    @Step("Click on done button")
    public PasswordPage clickOnDoneButton() throws InterruptedException {
       driver.element().verifyThat(doneBtn).exists().perform();
       driver.element().verifyThat(passwordSuccessMssg).text().equalsIgnoringCaseSensitivity("Password has been changed successfully");
        driver.element().click(doneBtn);
//        driver.element().verifyThat(saveBtn).exists().perform();
//        driver.element().click(saveBtn);
        ReportManager.LogResult("micPass","Click on doneBtn","doneBtn Clicked Sucessfully");

        return this;
    }
    @Step("validate on the success screen of change passowrd")
    public PasswordPage validateOnSuccessScreen(){


        driver.verifyThat().element(submit_BTN).exists().perform();
        driver.element().click(submit_BTN);
        ReportManager.LogResult("micPass","Verify  on doneBtn","doneBtn verified");

        return this;
    }

}
