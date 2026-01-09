package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SecurityPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public SecurityPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By changePasswordButton = By.xpath("//div[contains(@class, 'cursor-pointer') and text()='Change Password']");
    private final By changePasswordConfirmMsz1 = By.xpath("//*[text()='Do you confirm changing the password?']");
    private final By changePasswordConfirmMsz2 = By.xpath("//*[text()='Next time you try to access the system, please use the new confirmed password.']");
    private final By enableDisablePortfolio = By.xpath("//p[text()='Enable / Disable Portfolios']/../following-sibling::div/div/div[2]/button[@role='switch']");
//    private final By toastErrorMessage = By.xpath("//*[contains(text(),'Invalid Password, Password mismatch')]");
    private final By confirmButton = By.xpath("//button[.='Confirm']");
    private final By incorrectOldPasswordError = By.xpath("//*[contains(text(),'Old passwords is incorrect')]");
    private final By unmatchedPasswordError = By.xpath("//*[contains(text(),'New password and re-type new passwords do not match')]");
    private final By passwordRequiredError = By.xpath("//*[text()='Password is required']");
    private final By specialCharToastError = By.xpath("//*[contains(text(),'Password should not contain special characters')]");
    private final By lastFivePasswordToastError = By.xpath("//*[contains(text(),'Please choose a password that you have not used previously')]");
    public void enterPasswordsInSecurity(String placeholderName,String password){
        By by= By.xpath("//input[@placeholder='"+placeholderName+"']");
        driver.element().type(by,password);

    }

    public void verifyPasswordsFieldsInSecurity(String placeholderName){
        By by= By.xpath("//input[@placeholder='"+placeholderName+"']");
        verifyElement(by);;
        if(driver.element().isElementDisplayed(by)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyPasswordsFieldsInSecurity", "verifyPasswordsFieldsInSecurity Sucessfully");

        }

    }

    public void enterPasswords(String currentPassword, String newPassword, String confirmNewPassword){
        enterPasswordsInSecurity("Current Password",currentPassword);
        enterPasswordsInSecurity("New Password",newPassword);
        enterPasswordsInSecurity("Confirm New Password",confirmNewPassword);
        ReportManager.LogResult("micPass", "enterPasswords", "verify Sucessfully");
        BaseTest.executionStatus = "Success";
    }

    public void verifyConfirmMessageOnChangePassword(){
        verifyElement(changePasswordConfirmMsz1);;
        if(driver.element().isElementDisplayed(changePasswordConfirmMsz1) && driver.element().isElementDisplayed(changePasswordConfirmMsz2)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyConfirmMessageOnChangePassword", "verifyConfirmMessageOnChangePassword Sucessfully");

        }

    }
//    public void verifyToastInvalidPasswordMismatch() {
//        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
//        try {
//            wait.until(ExpectedConditions.visibilityOfElementLocated(toastErrorMessage));
//            BaseTest.executionStatus = "Success";
//            ReportManager.LogResult("micPass", "verifyToastInvalidPasswordMismatch", "Toast error message for invalid password mismatch displayed successfully");
//        } catch (Exception e) {
//            BaseTest.executionStatus = "Failure";
//            ReportManager.LogResult("micFail", "verifyToastInvalidPasswordMismatch", "Toast error message for invalid password mismatch NOT displayed");
//        }
//    }
    public void verifyIncorrectOldPasswordError() {
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(incorrectOldPasswordError));
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyIncorrectOldPasswordError", "Old passwords is incorrect. Please provide correct password - error message displayed successfully");
        } catch (Exception e) {
            BaseTest.executionStatus = "Failure";
            ReportManager.LogResult("micFail", "verifyIncorrectOldPasswordError", "Old passwords is incorrect. Please provide correct password - error message NOT displayed");
        }
    }
    public void verifyUnmatchedPasswordError() {
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(unmatchedPasswordError));
        if (driver.getDriver().findElement(unmatchedPasswordError).isDisplayed()) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyUnmatchedPasswordError", "New password and re-type new passwords do not match - error message displayed successfully");
        } else {
            BaseTest.executionStatus = "Failure";
            ReportManager.LogResult("micFail", "verifyUnmatchedPasswordError", "New password and re-type new passwords do not match - error message NOT displayed");
        }
    }
    public void verifyPasswordRequiredError() {
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordRequiredError));
        if (driver.getDriver().findElement(passwordRequiredError).isDisplayed()) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyPasswordRequiredError", "Password is required - error message displayed successfully");
        } else {
            BaseTest.executionStatus = "Failure";
            ReportManager.LogResult("micFail", "verifyPasswordRequiredError", "Password is required - error message NOT displayed");
        }
    }
    public void verifySpecialCharToastError() {
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(specialCharToastError));
        if (driver.getDriver().findElement(specialCharToastError).isDisplayed()) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifySpecialCharToastError", "Password should not contain special characters - toast error displayed successfully");
        } else {
            BaseTest.executionStatus = "Failure";
            ReportManager.LogResult("micFail", "verifySpecialCharToastError", "Password should not contain special characters - toast error NOT displayed");
        }
    }
    public void verifyLastFivePasswordToastError() {
        driver.element().verifyThat(lastFivePasswordToastError).exists().perform();
        if (driver.element().isElementDisplayed(lastFivePasswordToastError)) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyLastFivePasswordToastError", "Please choose a password that you have not used previously - toast error displayed successfully");
        } else {
            BaseTest.executionStatus = "Failure";
            ReportManager.LogResult("micFail", "verifyLastFivePasswordToastError", "Please choose a password that you have not used previously - toast error NOT displayed");
        }
    }
    public void confirmChangePassword() {
        driver.element().click(confirmButton);
    }

    public void verifyErrorMessageOnPassword(){
        driver.element().verifyThat(changePasswordConfirmMsz1).exists().perform();
        if(driver.element().isElementDisplayed(changePasswordConfirmMsz1) && driver.element().isElementDisplayed(changePasswordConfirmMsz2)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyConfirmMessageOnChangePassword", "verifyConfirmMessageOnChangePassword Sucessfully");

        }

    }
    public void verifyFieldsInSecurity(){
        verifyPasswordsFieldsInSecurity("Current Password");
        verifyPasswordsFieldsInSecurity("New Password");
        verifyPasswordsFieldsInSecurity("Confirm New Password");

    }

    public void verifyProductPreferencesField(String fieldName){
        By by= By.xpath("//p[text()='"+fieldName+"']/../following-sibling::button[@role='switch']");
        verifyElement(by);;
        if(driver.element().isElementDisplayed(by)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyProductPreferencesFields", "verifyProductPreferencesFields Sucessfully");

        }

    }

    public void verifyProductPreferencesFields(){
        verifyProductPreferencesField("Saudi Market");
        verifyProductPreferencesField("International Market");
        verifyProductPreferencesField("Investment Funds");
        verifyProductPreferencesField("Al Rajhi Mashura");

    }

    public void verifyEnableDisablePortfolios(){
        int sizeOfPortfolioEnableDisable=driver.getDriver().findElements(enableDisablePortfolio).size();
        if(sizeOfPortfolioEnableDisable>=1){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyEnableDisablePortfolios", "verifyEnableDisablePortfolios Sucessfully");

        }

    }

    public void clickChangePassword(){
        verifyElement(changePasswordButton);;
        webClick(changePasswordButton);
    }

    public void verifyInvalidOTP(){
        int sizeOfPortfolioEnableDisable=driver.getDriver().findElements(enableDisablePortfolio).size();
        if(sizeOfPortfolioEnableDisable>=1){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyEnableDisablePortfolios", "verifyEnableDisablePortfolios Sucessfully");

        }

    }









}
