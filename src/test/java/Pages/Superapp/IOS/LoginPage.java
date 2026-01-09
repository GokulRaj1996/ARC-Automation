package Pages.Superapp.IOS;

import Helper.OtpReader;
import Helper.RandomStrings;
import Helper.utils;
import Pages.Web.BasePage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.ElementActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import javax.mail.MessagingException;

import org.testng.Assert;

import java.io.IOException;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import static Helper.utils.*;
import static Pages.Superapp.IOS.PasswordPage.getStoredPassword;
import static Tests.BaseTest.configEnv;

import Report.ReportManager;

import static Tests.BaseTest.*;


public class LoginPage extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    ReportManager reportManager;

    //// constructor ////
    public LoginPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    ///// locators /////
    private final By switchToLoginBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_switch_user");
    private final By subscribeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/subscribe");
    private final By homeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
    private final By homeBtn_android = AppiumBy.id("com.alrajhicapital:id/homepage_tab_0");
    private final By hideMarketStatus = AppiumBy.id("com.alrajhicapital:id/market_status_toggle");
    private final By hideMarketStatus_ios = AppiumBy.accessibilityId("com.alrajhicapital:id/market_status_toggle");
    public static final By errorMsg = AppiumBy.accessibilityId("com.alrajhicapital:id/login_error");
    public static final By errorMsg_android = AppiumBy.id("com.alrajhicapital:id/login_error");
    private final By returnKeyboard_Btn = AppiumBy.accessibilityId("Return");
    private final By username_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/login_username_input");
    public final By password_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/login_password_input");
    public final By password_IN_android = AppiumBy.id("com.alrajhicapital:id/login_password_input");
    private final By forgotUsernameBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_forget_username");
    private final By forgotPasswordBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_forgot_password");
    private final By rememberMeBox = AppiumBy.accessibilityId("com.alrajhicapital:id/login_remember_me");
    private final By IOSactivateBiometric_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_activate_biometric");
    private final By passActivateBiometric_Btn = AppiumBy.accessibilityId("Pass");
    private final By noOption_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/no");
    private final By activateMpinBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_activate_mpin");
    public final By loginBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_login_button");
    public final By loginBtn_android = AppiumBy.id("com.alrajhicapital:id/login_login_button");
    public final By switchToLogin = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_switch_user");
    public final By ok_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By openAccountBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_open_account_register");
    private final By set_Env = AppiumBy.accessibilityId("com.alrajhicapital:id/login_environment_sit");
    private final By switchUser = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_switch_user");
    private final By set_Env_android = AppiumBy.id("com.alrajhicapital:id/login_environment_sit");
    private final By disable_VPN_Btn =  AppiumBy.xpath("//android.widget.TextView[@text=\"Disable VPN\"]");
    private final By alertAllow = AppiumBy.accessibilityId("Allow");
    private final By select_Language = AppiumBy.accessibilityId("com.alrajhicapital:id/login_language_button");
    private final By select_Language_android = AppiumBy.id("com.alrajhicapital:id/login_language_button");
    private final By ForgotPassword = By.xpath("com.alrajhicapital:id/login_forgot_password");
    private final By forgotMPIN = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_forgot_mpin");
    private final By recoverMPIN = AppiumBy.accessibilityId("com.alrajhicapital:id/reset_mpin_password_input");
    private final By subTitleMssg_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/reset_mpin_password_input_error");
    private final By proceed = By.id("com.alrajhicapital:id/reset_mpin_proceed_button");
    private final By incorpassval = By.id("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By username_android = By.id("com.alrajhicapital:id/login_username_input");
    private final By password_android = By.id("com.alrajhicapital:id/login_password_input");
    private final By hideMarketStatusBTN = By.id("com.alrajhicapital:id/market_status_toggle");
    private final By incorrectNinPass_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/login_error");
    private final By otpContainer = By.id("com.alrajhicapital:id/otp_verification_otp_container");
    private final By mpinContainer = AppiumBy.accessibilityId("com.alrajhicapital:id/set_mpin_set_mpin_container");
    private final By confirm_btn_ios = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By confirm_btn = AppiumBy.id("com.alrajhicapital:id/btn_confirm");
    private final By loader = AppiumBy.accessibilityId("com.alrajhicapital:id/rajhi_loader_container");
    private final By claimGift_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/_claim_gift_collect_btn");
    private final By Trade_toggle = AppiumBy.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/pressable_item' and @label='وضع المتداول']");
    private final By warningTriangle_ios = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_server_alerts");
    private final By warningTriangle = AppiumBy.id("com.alrajhicapital:id/app_bar_server_alerts");

    //XCUIElementTypeOther[@name="com.alrajhicapital:id/pressable_item" and @label="وضع المتداول"]
    String digits;
    //////// actions ///////


    @Step("enter username and password then login")
    public LoginPage login(String username, String password) throws Exception {
        reportManager = new ReportManager(driver);
        disableVPNAndroid();
        allowAlert();
//        clickOnConfirmBtn();
        ReportManager.LogResult("micPass", "Open the AlRajhi Capital App", "AlRajhi Capital App Opened Successfully");
        switchToEnglish();
        disableVPNAndroid();
        if (BaseTest.AppEnv.equalsIgnoreCase("SIT")) {
            switchToSIT();
            disableVPNAndroid();
            hideMarketStatus();
        }
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        enterOtp();
        new PopUps(driver).waitForLoaderToDisappear();
        verifyOnErrorMsg();
        if (BaseTest.loginStatus) {
            ReportManager.clickOnRemindmeLater();
            ReportManager.clickSkip();
            ReportManager.clickOk();
            verifyOnHomePage();
        }
        return this;
    }

    @Step("enter username and password then login")
    public LoginPage localLogin(String username, String password) throws Exception {
        switchToEnglish();
        if (BaseTest.AppEnv.equalsIgnoreCase("SIT")) {
            switchToSIT();
            hideMarketStatus();
        }
        Report.ReportManager.LogResult("micPass", "Open the AlRajhi Capital App", "AlRajhi Capital App Opened Successfully");
//        clickOnConfirmBtn();
        enterUsername(username);
        enterPassword(password);
        hideMarketStatus();
        // Record start time
        long startTime = System.currentTimeMillis();
        clickLogin();
        enterOtp();
        new PopUps(driver).waitForLoaderToDisappear();
        // Record end time
        long endTime = System.currentTimeMillis();
        // Calculate duration in seconds
        double durationInSeconds = (endTime - startTime) / 1000.0;
        // Print the duration
        System.out.println("Time taken: " + durationInSeconds + " seconds");
        // verifyOnHomePage();
        verifyOnErrorMsg();
        if (BaseTest.loginStatus) {
            ReportManager.clickOnRemindmeLater();
            ReportManager.clickSkip();
            ReportManager.clickOk();
            verifyOnHomePage();
        }
        return this;
    }

    @Step("enter username and password then reLogin")
    public LoginPage reLogin(String username, String password, String executionDevice) throws Exception {
        reportManager = new ReportManager(driver);
        utils.killAndLaunchApp(driver);
        if (!appState) {
            configEnv(executionDevice);
            disableVPNAndroid();
            allowAlert();
            switchToEnglishLoginCases();
            disableVPNAndroid();
            switchToSITLoginCases();
            disableVPNAndroid();
            hideMarketStatus();
        }
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        enterOtp();
        ReportManager.clickSkip();
//        verifyOnErrorMsg();
//        if (BaseTest.loginStatus) {}
//            reportManager.clickOnRemindmeLater();
//            reportManager.clickSkip();
        verifyOnHomePage();

        return this;
    }

    @Step("enter username and password then reLogin")
    public LoginPage reLoginWithoutAppKill(String username, String password, String executionDevice) throws Exception {
        reportManager = new ReportManager(driver);
        if (!appState) {
            configEnv(executionDevice);
            allowAlert();
            switchToEnglishLoginCases();
            switchToSITLoginCases();
            hideMarketStatus();
        }
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        enterOtp();
        ReportManager.clickSkip();
        verifyOnErrorMsg();
        if (BaseTest.loginStatus) {
            ReportManager.clickOnRemindmeLater();
            ReportManager.clickSkip();
            verifyOnHomePage();

        }
        return this;
    }

    @Step("Allow Alert")
    public LoginPage allowAlert() throws InterruptedException {
        if (device.equalsIgnoreCase("IOS") && executionLocation.equalsIgnoreCase("browserstack")) {
            try {
                tapOnElement(driver, alertAllow, 10);
            } catch (Exception e) {
                System.out.println("can't find allow alert button");
            }
        }
        return this;
    }

    @Step("verify on error message")
    public LoginPage verifyOnHomePage() throws InterruptedException {
        try {
            if (BaseTest.device.equalsIgnoreCase("IOS")) {
                if (utils.waitForElementToPresentBoolean(driver,homeBtn,120)) {
                    BaseTest.loginStatus = true;
                    BaseTest.executionStatus = "Success";
                    System.out.println(Boolean.toString(BaseTest.loginStatus));
                } else {
                    BaseTest.loginStatus = false;
//            driver.element().assertThat(homeBtn).exists().perform();
                }
                System.out.println("verifyOnHomePage loginStatus: " + BaseTest.loginStatus);
            } else if (BaseTest.device.equalsIgnoreCase("Android")){
                System.out.println("Entered into Android HomePage");
                if (utils.waitForElementToPresentBoolean(driver,homeBtn_android,120)) {
                    BaseTest.loginStatus = true;
                    BaseTest.executionStatus = "Success";
                    System.out.println(Boolean.toString(BaseTest.loginStatus));
                    new Pages.Superapp.Android.TopBar(driver).checkDDLDefaultValue();
                } else {
                    BaseTest.loginStatus = false;
                }
                System.out.println("verifyOnHomePage loginStatus: " + BaseTest.loginStatus);
            }
            {

            }
        } catch (Exception e) {
            System.out.println("verifyOnHomePage loginStatus: " + BaseTest.loginStatus);
        }
        return this;
    }

    @Step("verify on error message")
    public LoginPage verifyOnErrorMsg() throws InterruptedException {
        boolean Elestatus;
        try {
//            Elestatus = driver.element().isElementDisplayed(errorMsg);
            if (BaseTest.device.equalsIgnoreCase("IOS")) {
                utils.waitForElementToPresent(driver, errorMsg, 40);
                Elestatus = driver.getDriver().findElement(errorMsg).isDisplayed();
            } else {
                utils.waitForElementToDisappear(driver,loader,20);
                utils.waitForElementToPresent(driver, errorMsg_android, 3);
                Elestatus = driver.getDriver().findElement(errorMsg_android).isDisplayed();
            }
        } catch (Exception e) {
            Elestatus = false;
        }
        System.out.println("errorMsg: " + Elestatus);
        if (Elestatus) {
            BaseTest.loginStatus = false;
            if (BaseTest.device.equalsIgnoreCase("IOS")) {
                BaseTest.errorText = driver.getDriver().findElement(errorMsg).getText();
            } else {
                BaseTest.errorText = driver.getDriver().findElement(errorMsg_android).getText();
            }
            System.out.println(BaseTest.errorText);
            System.out.println("Error Message appeared & login status is : " + Boolean.toString(BaseTest.loginStatus));
//            driver.quit();
        } else {
            BaseTest.loginStatus = true;
            System.out.println("Error Message not appeared & login status is : " + Boolean.toString(BaseTest.loginStatus));
        }
        System.out.println("verifyOnErrorMsg loginStatus: " + BaseTest.loginStatus);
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
        return this;
    }

    @Step("hide market status")
    public LoginPage hideMarketStatus() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("android")) {
            utils.waitForElementToPresentBoolean(driver, warningTriangle, 20);
            driver.element().click(warningTriangle);
            if (utils.waitForElementToPresentBoolean(driver, hideMarketStatus, 10)) {
                if (!driver.getDriver().findElement(hideMarketStatus).getAttribute("checked").equals("true"))  {
                    driver.element().click(hideMarketStatus);

                }
                new Pages.Superapp.Android.TopBar(driver).clickOnBackBtn();
            }
        } else if (BaseTest.device.equalsIgnoreCase("ios")) {
            driver.element().click(warningTriangle_ios);
            if (utils.waitForElementToPresentBoolean(driver, hideMarketStatus_ios, 10)) {
                if (!driver.getDriver().findElement(hideMarketStatus_ios).getText().equals("checked")) {
                    driver.element().click(hideMarketStatus_ios);
                }
                new Pages.Superapp.IOS.TopBar(driver).clickOnBackBtn();
            }
        }
        return this;
    }

    @Step("Switch To Login")
    public LoginPage switchToLogin() throws InterruptedException {
        Boolean Elestatus;

        try {
            Elestatus = driver.getDriver().findElement(switchToLogin).isDisplayed();
        } catch (Exception e) {
            Elestatus = false;
        }

        if (Elestatus) {
            driver.element().click(switchToLogin);
        } else {
            Thread.sleep(1000);
        }

        ReportManager.LogResult("micPass", "Click on sit Btn", "sit Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on Sit Environment")
    public LoginPage switchToSIT() throws InterruptedException {
        try {
            System.out.println("Entered into Try Block");
            if (BaseTest.device.equalsIgnoreCase("IOS")) {
                utils.waitForElementToPresent(driver, set_Env, 10);
                driver.element().click(set_Env);
            } else {
                utils.waitForElementToPresent(driver, set_Env_android, 60);
                driver.element().click(set_Env_android);
            }
        } catch (Exception e) {
            System.out.println("Entered into catch Block");
            driver.getDriver().findElement(By.id("com.alrajhicapital:id/login_environment_sit")).click();
            e.printStackTrace();
        }
        ReportManager.LogResult("micPass", "Click on sit Btn", "sit Btn Clicked Successfully");
        return this;
    }

    @Step ("Click on DisableVPN")
    public LoginPage disableVPNAndroid() throws InterruptedException {
        if (executionLocation.equalsIgnoreCase("browserstack")) {
            if (device.equalsIgnoreCase("Android")) {
                utils.tapOnElement(driver, disable_VPN_Btn, 50);
            } else if (device.equalsIgnoreCase("IOS")) {
            }
        }
        ReportManager.LogResult("micPass", "Click on disable Btn", "sit Btn Clicked Successfully");
        return this;
        }


    @Step("Click on Sit Environment")
    public LoginPage switchToSITLoginCases() throws InterruptedException {
        if (executionLocation.equalsIgnoreCase("browserstack")) {
            if (device.equalsIgnoreCase("Android")) {
                utils.tapOnElement(driver, set_Env_android, 50);
            } else if (device.equalsIgnoreCase("IOS")) {
                utils.tapOnElement(driver, set_Env, 15);
            }
        }
        ReportManager.LogResult("micPass", "Click on sit Btn", "sit Btn Clicked Successfully");
        return this;
    }

    @Step("Click on En Languege")
    public LoginPage switchToEnglish() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            utils.tapOnElement(driver,select_Language,6);
//            driver.element().verifyThat(select_Language).exists().perform();
//            driver.element().click(select_Language);
        } else {
            utils.tapOnElement(driver,select_Language_android,6);
//            driver.element().click(select_Language_android);
        }
        ReportManager.LogResult("micPass", "Select the language as English", "English Selected as App Launguage");
        return this;
    }
    @Step("Click on confirm btn")
    public LoginPage clickOnConfirmBtn() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            utils.tapOnElement(driver, confirm_btn_ios, 7);
        } else {
            utils.tapOnElement(driver,confirm_btn,7);
        }
        ReportManager.LogResult("micPass", "Click on confirm btn", "Click on confirm btn");
        return this;
    }

    @Step("Click on En Languege")
    public LoginPage switchToEnglishLoginCases() throws InterruptedException {
        if (executionLocation.equalsIgnoreCase("browserstack")) {
            if (device.equalsIgnoreCase("Android")) {
                utils.tapOnElement(driver, select_Language_android, 15);
            } else if (device.equalsIgnoreCase("IOS")) {

                utils.tapOnElement(driver, select_Language, 15);
            }
        }
        ReportManager.LogResult("micPass", "Select the language as English", "English Selected as App Launguage");
        return this;
    }

    @Step("Enter username")
    public LoginPage enterUsername(String username) {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            driver.element().typeAppend(username_IN, username);
        } else {
            driver.element().typeAppend(username_android, username);
        }
        ReportManager.LogResult("micPass", "type Username text field", "Username text field typed Sucessfully");
        return this;
    }


    @Step("Enter password")
    public LoginPage enterPassword(String password) throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            driver.element().typeAppend(password_IN, password);
            clickOnReturnKeyboard();
//            utils.clickOnReturnKey(driver);
        } else if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().typeAppend(password_IN_android, password);
            driver.touch().hideNativeKeyboard();
        }
        ReportManager.LogResult("micPass", "type Password text field", "Password text field typed Sucessfully");
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPasswordUpm(String password) throws InterruptedException {

        if (BaseTest.device.equalsIgnoreCase("IOS")) {
//            clickOnReturnKeyboard();
            driver.element().verifyThat(password_IN).exists().perform();
            driver.element().typeAppend(password_IN, password);
            utils.clickOnReturnKeyUpm(driver);
        } else if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(password_IN_android).exists().perform();
            driver.element().typeAppend(password_IN_android, password);
            driver.touch().hideNativeKeyboard();
        }
        reportManager.LogResult("micPass", "type Password text field", "Password text field typed Sucessfully");
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String pass, String ChangePassFlag) throws IOException {
        if (ChangePassFlag == "Y") {
            String NewPass = getStoredPassword();
            System.out.println("The new pass from Properties file" + NewPass);
            driver.element().typeAppend(password_IN, NewPass);
            clickOnReturnKeyboard();
        } else {
            driver.element().typeAppend(password_IN, pass);
            clickOnReturnKeyboard();
        }
        ReportManager.LogResult("micPass", "type Password text field", "Password text field typed Sucessfully");
        return this;
    }

    @Step("Click on Login button")
    public LoginPage clickLoginBtn(){
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            driver.element().click(loginBtn);
        } else {
            driver.element().click(loginBtn_android);
        }
        ReportManager.LogResult("micPass", "Click on login Btn", "login Btn Clicked Sucessfully");
        return this;
    }
    @Step("Click on Login button")
    public LoginPage clickLogin() throws Exception {
        if (BaseTest.device.equalsIgnoreCase("IOS")) {
            driver.element().click(loginBtn);
        } else {
            driver.element().click(loginBtn_android);
        }
//        reportManager.acceptTila();
        ReportManager.LogResult("micPass", "Click on login Btn", "login Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on Login button")
    public LoginPage clickLoginUpm() throws Exception {
        if (device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(loginBtn_android).exists().perform();
            driver.getDriver().findElement(loginBtn_android).click();
            new Pages.Superapp.IOS.LoginPage(driver).enterOTPUPM();
        } else {
            driver.element().verifyThat(loginBtn).exists().perform();
//        driver.element().click(loginBtn);
            driver.getDriver().findElement(loginBtn).click();
            new Pages.Superapp.IOS.LoginPage(driver).enterOTPUPM();
            new TopBar(driver).checkAndSelectProduct("all products");
        }
        ReportManager.LogResult("micPass", "Click on login Btn", "login Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on Forget Username")
    public LoginPage clickForgotUsername() throws InterruptedException {
        utils.waitForElementToPresent(driver,forgotUsernameBtn,5);
        driver.element().click(forgotUsernameBtn);
        reportManager.LogResult("micPass", "Click on forgot Username Btn", "forgot Username Clicked Sucessfully");
        return this;
    }

    @Step("Click on return in the ios keyboard")
    public LoginPage clickOnReturnKeyboard() {
        driver.element().click(returnKeyboard_Btn);
        ReportManager.LogResult("micPass", "Click on return Btn", "return Clicked Sucessfully");

        return this;
    }

    @Step("Click on Forget Password")
    public LoginPage clickForgotPassword() throws InterruptedException {
        utils.waitForElementToPresent(driver,forgotPasswordBtn,5);
        driver.element().click(forgotPasswordBtn);
        ReportManager.LogResult("micPass", "Click on forgot Password Btn", "forgot Password Clicked Sucessfully");
        return this;
    }


    @Step("Click on Remember Me")
    public LoginPage clickRememberMe() {
        driver.element().click(rememberMeBox);
        reportManager.LogResult("micPass", "Click on remember Me Box", "remember Me Box Clicked Sucessfully");

        return this;
    }

    @Step("Click on Activate MPIN")
    public LoginPage clickActivateMPIN() throws InterruptedException {
        driver.element().click(activateMpinBtn);
        OtpReader.sendAction(driver, OtpReader.otpReader(driver, "NotUCM"));
        ReportManager.LogResult("micPass", "Click on activate Mpin Btn", "activate Mpin Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on Activate Biometrics")
    public LoginPage clickActivateBiometricsIOS() throws InterruptedException {
        utils.waitForElementToPresent(driver,IOSactivateBiometric_Btn,5);
        driver.element().click(IOSactivateBiometric_Btn);
        reportManager.LogResult("micPass", "Click on activate Biometric Btn", "activate Biometric Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on Pass Biometrics")
    public LoginPage passActivateBiometrics() {
        driver.element().click(passActivateBiometric_Btn);
        ReportManager.LogResult("micPass", "Click on activate Biometric Btn", "activate Biometric Btn Clicked Sucessfully");
        return this;
    }

    @Step("Validate negative cases for the Biometrics Login")
    public LoginPage validateNegativeCases() {
        if (!utils.waitForElementToPresentBoolean(driver, noOption_BTN, 5)) {
            Assert.assertTrue(true);
        } else {
            Assert.fail();
        }
//        driver.element().verifyThat(noOption_BTN).doesNotExist().perform();
        ReportManager.LogResult("micPass", "Validate negative cases for the Biometrics Login", "Negative cases validated successfully");
        return this;
    }

    @Step("Validate negative cases for the Invalid Biometrics Login")
    public LoginPage validateBioInvalideNinPassMssg() {
        String ActualMssg = driver.element().getText(errorMsg);
        System.out.println("The Actual message is -> " + ActualMssg);
        String ExpectedMssg = "Username/NIN or Password is incorrect. Please try again";
        driver.element().verifyThat(errorMsg).text().contains(ExpectedMssg);
//        Assert.assertEquals(ActualMssg, ExpectedMssg);
        ReportManager.LogResult("micPass", "Validate negative cases for the Invalid Biometrics Login", "Negative cases validated successfully");
        return this;
    }


    @Step("Click on Open Investment Account/Register")
    public LoginPage clickOpenAccount() {
        driver.element().click(openAccountBtn);
        reportManager.LogResult("micPass", "Click on open Account Btn", "open Account Btn Clicked Sucessfully");

        return this;
    }

    @Step("Setup the 5-digit MPIN")
    public LoginPage setupMPIN(String MPIN) {
        new Actions(driver.getDriver()).sendKeys(MPIN);
        return this;
    }

    @Step("Re-enter the 5-digit MPIN")
    public LoginPage reEnterMPIN(String MPIN) {
        new Actions(driver.getDriver()).sendKeys(MPIN);
        return this;
    }

    @Step("Do not activate Biometric")
    public LoginPage clickNoBiometric() {
        driver.element().click(noOption_BTN);
        reportManager.LogResult("micPass", "Click on set MPIN No Biometric Btn", "set MPIN No Biometric Btn Clicked Sucessfully");

        return this;
    }

    @Step("Click on switch user")
    public LoginPage clickSwitchUser() {
        driver.element().click(switchUser);
        reportManager.LogResult("micPass", "Click on switch User", "switch User Clicked Sucessfully");

        return this;
    }

    @Step("Enter MPIN")
    public LoginPage enterMPIN(String MPIN) {
        new Actions(driver.getDriver()).sendKeys(MPIN);
        return this;
    }

    @Step("Click on Forgot Password")
    public LoginPage AndroidclickForgotPassword() {
        driver.element().click(ForgotPassword);
        reportManager.LogResult("micPass", "Click on Forgot Password link", "re-directed to alternate Page");
        return this;
    }


    @Step("Click on Pass Biometrics")
    public LoginPage passActivateBiometricsIOS() {
        driver.element().click(passActivateBiometric_Btn);
        reportManager.LogResult("micPass", "Click on activate Biometric Btn", "activate Biometric Btn Clicked Sucessfully");
        return this;
    }

    @Step("Enter MPIN")
    public LoginPage TypeRecoveryMPIN() throws InterruptedException {
//        digits = utils.generateUniqueFiveDigit();
        Actions actions = new Actions(driver.getDriver());
        utils.waitForElementToPresent(driver, mpinContainer, 4);
        actions.sendKeys(digits).perform();
        utils.waitForElementToPresent(driver, mpinContainer, 4);
        actions.sendKeys(digits).perform();
        return this;
    }

    @Step("Enter MPIN")
    public LoginPage TypeMPIN() throws InterruptedException {
        digits = utils.generateUniqueFiveDigit();
        Actions actions = new Actions(driver.getDriver());
        utils.waitForElementToPresent(driver, mpinContainer, 4);
        actions.sendKeys(digits).perform();
        utils.waitForElementToPresent(driver, mpinContainer, 4);
        actions.sendKeys(digits).perform();
        return this;
    }

    @Step("Enter MPIN")
    public LoginPage TypeMPIN(String Mpin) throws InterruptedException {
        Actions actions = new Actions(driver.getDriver());
        utils.waitForElementToPresent(driver, mpinContainer, 4);
        actions.sendKeys(Mpin).perform();
//
//        Thread.sleep(6000);
//        String[] numberArray = Mpin.split(",");  // Split the string by commas
//
//        // Convert the string array to an integer array
//        int[] intArray = new int[numberArray.length];
//        for (int i = 0; i < numberArray.length; i++) {
//            intArray[i] = Integer.parseInt(numberArray[i]);
//        }
//
//        // Write the Mpin
//        for (int num : intArray) {
//            System.out.println(num);
//            Thread.sleep(2000);
//            try {
//                actions.sendKeys(String.valueOf(num)).perform();
//            } catch (Exception e) {
//                Thread.sleep(5000);
//            }
//        }
//        Thread.sleep(2000);

        return this;
    }


    @Step("Enter MPIN")
    public LoginPage TypeRandomMPIN() throws InterruptedException {
        String RandomNumbers = RandomStrings.GeneratingRandomNumbers(5);
        // Create a StringBuilder to build the new string
        StringBuilder result = new StringBuilder();

        // Loop through each character in the string
        for (int i = 0; i < RandomNumbers.length(); i++) {
            result.append(RandomNumbers.charAt(i));  // Append the current number (character)
            if (i < RandomNumbers.length() - 1) {    // Don't append a comma after the last number
                result.append(",");            // Append a comma after each number
            }
        }

        String Mpin = result.toString();
        System.out.println("The Mpin String is " + Mpin);

        Thread.sleep(6000);
        String[] numberArray = Mpin.split(",");  // Split the string by commas

        // Convert the string array to an integer array
        int[] intArray = new int[numberArray.length];
        for (int i = 0; i < numberArray.length; i++) {
            intArray[i] = Integer.parseInt(numberArray[i]);
        }
        Actions actions = new Actions(driver.getDriver());

        // Write the Mpin
        for (int num : intArray) {
            System.out.println(num);
            Thread.sleep(2000);
            try {
                actions.sendKeys(String.valueOf(num)).perform();
            } catch (Exception e) {
                Thread.sleep(5000);
            }
        }
        Thread.sleep(2000);
        return this;
    }


    @Step("Enter MPIN")
    public LoginPage confirmMPIN(String Mpin) throws InterruptedException {
        return this;
    }

    @Step("Click on Forgot MPIN")
    public LoginPage forgotMPIN() {
        driver.element().click(forgotMPIN);
        reportManager.LogResult("micPass", "Click on forgotMPIN link", "ForgotMPIN Clicked Sucessfully");
        return this;
    }

    @Step("Click on MPIN Recovery")
    public LoginPage enterrecoveryMPIN(String password) {
        driver.element().click(recoverMPIN).typeAppend(recoverMPIN, password);
        reportManager.LogResult("micPass", "enter the Password on recovery password", "Password should be entered Sucessfully");
        clickOnReturnKeyboard();
        return this;
    }

    @Step("Click on AnyWhere")
    public LoginPage clickAnyWhere() throws InterruptedException {
        // click on AnyWhere
        utils.tapByLocation(driver, 355, 182);
        ReportManager.LogResult("micPass", "Click on AnyWhere", "clicked Successfully");
        return this;
    }

    @Step("Click on Proceed")
    public LoginPage clickProceed() throws InterruptedException {
        // click on proceed
        driver.element().click(proceed);
        OtpReader.sendAction(driver, OtpReader.otpReader(driver, "NotUCM"));
//        utils.tapByLocation(driver, 223, 856);
        ReportManager.LogResult("micPass", "Click on AnyWhere", "clicked Successfully");
        return this;
    }

    @Step("Click on Ok")
    public LoginPage clickOK() {
        driver.element().click(ok_BTN);
        ReportManager.LogResult("micPass", "Click on OK", "clicked Successfully");
        return this;
    }

    @Step("Click on Switch TO Login Btn")
    public LoginPage clickOnSwitchToLogin() {
        driver.element().click(switchToLoginBtn);
        ReportManager.LogResult("micPass", "Click on Switch TO Login Btn", "clicked Successfully");
        return this;
    }


    @Step("Validate Negative Scenario for incorrect Password ")
    public LoginPage validateMPinIncorrectPass() {
        driver.element().verifyThat(subTitleMssg_TXT).exists().perform();
        String ActualMssg = driver.element().getText(subTitleMssg_TXT);
        System.out.println("The Actual message is -> " + ActualMssg);
//        String ExpectedMssg = "Incorrect password";
        String ExpectedMssg = "Username/NIN or Password is incorrect. Please try again";
        Assert.assertEquals(ActualMssg, ExpectedMssg);
        ReportManager.LogResult("micPass", "Click on OK", "clicked Successfully");
        return this;
    }


    public LoginPage enterUsername_Android(String username) {
        driver.element().type(username_android, username);
        clickOnReturnKeyboard();
        ReportManager.LogResult("micPass", "type Username text field", "Username text field typed Sucessfully");

        return this;
    }


    @Step("Enter password")
    public LoginPage enterPassword_Android(String password) {
        driver.element().type(password_android, password);
        clickOnReturnKeyboard();
        ReportManager.LogResult("micPass", "type Password text field", "Password text field typed Sucessfully");
        return this;
    }

    @Step("Enable Hide Market Status")
    public LoginPage enableHideMarketStatus() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("android")) {
            if (utils.waitForElementToPresentBoolean(driver, hideMarketStatus, 10)) {
                if (!driver.getDriver().findElement(hideMarketStatus).getText().equals("checked")) {
                    driver.element().click(hideMarketStatus);
                }
            }
        } else if (BaseTest.device.equalsIgnoreCase("ios")) {
            if (utils.waitForElementToPresentBoolean(driver, hideMarketStatus_ios, 10)) {
                if (!driver.getDriver().findElement(hideMarketStatus_ios).getText().equals("checked")) {
                    driver.element().click(hideMarketStatus_ios);
                }
            }
        }
        ReportManager.LogResult("micPass", "Enable Hide Market Status", "Enabled Successfully");
        return this;
    }

    @Step("Enter Static OTP")
    public LoginPage enterOTPUPM() throws InterruptedException {
        if (otpLogin.equalsIgnoreCase("on")) {
            String OTP = OtpReader.otpReader(driver, "NotUCM");
            OtpReader.sendAction(driver, OTP);
            ReportManager.LogResult("micPass", "Enter Static OTP", "Entered Successfully");
        } else {
            System.out.println("No OTP Required");
        }
        return this;
    }


    ////// Page Factory Locators //////

//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_username_input")
//    WebElement usernameTxtFld;


}

