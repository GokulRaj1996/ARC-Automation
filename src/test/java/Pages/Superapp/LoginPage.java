package Pages.Superapp;
import Helper.OtpReader;
import Report.ReportManager;

import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

import javax.mail.MessagingException;

import static Tests.BaseTest.otpLogin;
//import utils.GlobalParams;
//import utils.JsonReader;


public class LoginPage {
//    JsonReader jsonReader = new JsonReader();

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    //// constructor ////
public LoginPage(SHAFT.GUI.WebDriver driver) {
    this.driver=driver;
}

    ///// locators /////
    private final By usernameTxtFld = By.xpath("//android.widget.EditText[@resource-id='com.alrajhicapital:id/login_username_input']");


    public  final By passwordTxtFld=By.xpath("//android.widget.EditText[@resource-id='com.alrajhicapital:id/login_password_input']");
    private final By forgotUsernameBtn = By.id("com.alrajhicapital:id/login_forget_username");
    private final By forgotPasswordBtn = By.id("com.alrajhicapital:id/login_forgot_password");
    private final By rememberMeBox = By.id("com.alrajhicapital:id/login_remember_me");
    private final By activateBiometricBtn = By.id("com.alrajhicapital:id/login_activate_biometric");
    private final By activateMpinBtn = By.id("com.alrajhicapital:id/login_password_input");
    public  final By loginBtn =By.xpath("//android.widget.TextView[@text='Login']");

    private final By openAccountBtn = By.id("com.alrajhicapital:id/login_open_account_register");
    private final By sitBtn = By.id("com.alrajhicapital:id/login_environment_sit");
    private final By switchLangBtn = By.id("com.alrajhicapital:id/login_language_button");
    private final By setMPIN_NoBiometricBtn = By.id("com.alrajhicapital:id/no");
    private final By switchUser = By.id("com.alrajhicapital:id/mpin_login_switch_user");

    //////// actions ///////

    @Step("Click on Sit Environment")
    public LoginPage clickSitSwitch(){
        ReportManager = new ReportManager(driver);
        JavascriptExecutor js = (JavascriptExecutor)driver.getDriver();

        js.executeScript("arguments[0].click();",driver.getDriver().findElement(sitBtn));
//        driver.element().click(sitBtn);
        ReportManager.LogResult("micPass","Click on sit Btn","sit Btn Clicked Sucessfully");

        return this;
    }
    @Step("Enter username")
    public LoginPage enterUsername(String username){
        driver.element().type(usernameTxtFld,username);
        ReportManager.LogResult("micPass","type Username text field","Username text field typed Sucessfully");

        return this;
    }
    @Step("Enter password")
    public LoginPage enterPassword(String password){
        driver.element().type(passwordTxtFld,password);
        ReportManager.LogResult("micPass","type Password text field","Password text field typed Sucessfully");


        return this;
    }
    @Step("Click on Login button")
    public LoginPage clickLogin(){
        driver.element().click(loginBtn);
        ReportManager.LogResult("micPass","Click on login Btn","login Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on Forget Username")
    public LoginPage clickForgotUsername(){
        driver.element().click(forgotUsernameBtn);
        ReportManager.LogResult("micPass","Click on forgot Username Btn","forgot Username Clicked Sucessfully");

        return this;
    }
    @Step("Click on Remember Me")
    public LoginPage clickRememberMe(){
        driver.element().click(rememberMeBox);
        ReportManager.LogResult("micPass","Click on remember Me Box","remember Me Box Clicked Sucessfully");

        return this;
    }
    @Step("Click on Activate MPIN")
    public LoginPage clickActivateMPIN(){
        driver.element().click(activateMpinBtn);
        ReportManager.LogResult("micPass","Click on activate Mpin Btn","activate Mpin Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on Activate Biometrics")
    public LoginPage clickActivateBiometrics(){
        driver.element().click(activateBiometricBtn);
        ReportManager.LogResult("micPass","Click on activate Biometric Btn","activate Biometric Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on Open Investment Account/Register")
    public LoginPage clickOpenAccount(){
        driver.element().click(openAccountBtn);
        ReportManager.LogResult("micPass","Click on open Account Btn","open Account Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on language")
    public LoginPage switchLanguage(){
            driver.element().click(switchLangBtn);
        ReportManager.LogResult("micPass","Click on switch Lang Btn","switch Lang Btn Clicked Sucessfully");
        return this;
    }
    @Step("Setup the 5-digit MPIN")
    public LoginPage setupMPIN(String MPIN)
    {
        new Actions(driver.getDriver()).sendKeys(MPIN);
        return this;
    }
    @Step("Re-enter the 5-digit MPIN")
    public LoginPage reEnterMPIN(String MPIN)
    {
        new Actions(driver.getDriver()).sendKeys(MPIN);
        return this;
    }
    @Step("Do not activate Biometric")
    public LoginPage clickNoBiometric(){
        driver.element().click(setMPIN_NoBiometricBtn);
        ReportManager.LogResult("micPass","Click on set MPIN No Biometric Btn","set MPIN No Biometric Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on switch user")
    public LoginPage clickSwitchUser(){
        driver.element().click(switchUser);
        ReportManager.LogResult("micPass","Click on switch User","switch User Clicked Sucessfully");

        return this;
    }
    @Step("Enter MPIN")
    public LoginPage enterMPIN(String MPIN){
        new Actions(driver.getDriver()).sendKeys(MPIN);
        return this;
    }
    @Step("enter otp")
    public LoginPage enterOtp() throws InterruptedException, MessagingException {
        if (otpLogin.equalsIgnoreCase("on")) {
            String OTP = OtpReader.otpReader(driver, "NotUCM");
            OtpReader.sendAction(driver, OTP);
        } else {
            System.out.println("The Login OTP is disabled");
        }
        Report.ReportManager.clickSkip();
        return this;
    }
}

