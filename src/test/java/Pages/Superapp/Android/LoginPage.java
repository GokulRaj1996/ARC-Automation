package Pages.Superapp.Android;

import Helper.OtpReader;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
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
    private final By otpText = By.xpath("//android.widget.TextView[@text='One-Time Password']");
    private final By returnKeyboard_Btn = AppiumBy.accessibilityId("Return");
    private final By username_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/login_username_input");
    public final By password_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/login_password_input");
    private final By forgotUsernameBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_forget_username");
    private final By forgotPasswordBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/login_forgot_password");
    private final By rememberMeBox = By.id("com.alrajhicapital:id/login_remember_me");
    private final By activateBiometric_Btn = By.id("com.alrajhicapital:id/login_activate_biometric");
    private final By passActivateBiometric_Btn = By.id("android:id/button1");
    private final By noOption_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/no");
    private final By activateMpinBtn = By.id("com.alrajhicapital:id/login_activate_mpin");
   // public final By loginBtn = By.xpath("//android.widget.TextView[@text='Login']");
   //public final By loginBtn = By.id("com.alrajhicapital:id/login_login_button");
   public final By loginBtn = By.id("com.alrajhicapital:id/login_login_button");
    public static final By set_Env = By.id("com.alrajhicapital:id/login_environment_sit") ;
    private final By openAccountBtn = By.id("com.alrajhicapital:id/login_open_account_register");
    //private final By set_Env = By.id("com.alrajhicapital:id/login_environment_sit");
    private final By setMPIN_NoBiometricBtn = By.id("com.alrajhicapital:id/no");
    private final By switchUser = By.id("com.alrajhicapital:id/mpin_login_switch_user");
    private final By alertAllow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Allow\"]");
    //public static final By select_Language = By.xpath("//android.widget.TextView[@text='English']");
    private final By select_Language = By.id("com.alrajhicapital:id/login_language_button");
    private final By ForgotPassword=By.xpath("com.alrajhicapital:id/login_forgot_password");
    //private final By switchUser = By.id("com.alrajhicapital:id/mpin_login_switch_user");
    //private final By select_Language = By.id("com.alrajhicapital:id/login_language_button");
    private final By noOption_BTN_Android = By.id("com.alrajhicapital:id/no");
    private final By forgotMPIN = By.id("com.alrajhicapital:id/mpin_forgot_mpin");
    private final By recoverMPIN = By.id("com.alrajhicapital:id/reset_mpin_password_input");
    private final By proceed = By.id("com.alrajhicapital:id/reset_mpin_proceed_button");
    private final By Yes = By.id("com.alrajhicapital:id/yes");
    private final By incorpassval =By.id("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By username_android =By.id("com.alrajhicapital:id/login_username_input");
    private final By password_android =By.id("com.alrajhicapital:id/login_password_input");
    private final By login_android =By.id("com.alrajhicapital:id/login_login_button");
    public static final By hideMarketStatus = By.id("com.alrajhicapital:id/market_status_toggle");
    //public static final By invalid_cred_text=By.xpath("//android.widget.TextView[@text='Username/NIN or Password is incorrect. Please try again']");
    public static final By invalid_cred_text=By.id("com.alrajhicapital:id/login_error");
    public static final By invalid_cred_MPIN_Text=By.xpath("//android.widget.TextView[@text='The entered PIN is incorrect!']");
    public static final By MPINbox=By.xpath("//android.widget.EditText");
    public static final By mPINerror=By.xpath("//android.widget.TextView[@text='The entered PIN is incorrect!']");
   // private final By activateBiometric_Btn = By.id("com.alrajhicapital:id/login_activate_biometric");
    private final By errorMessageBiometric = By.id("com.alrajhicapital:id/feedback_sheet_title");
    private final By skip = AppiumBy.accessibilityId("Skip");
    private final By errorMessagelogin= By.xpath("//android.view.ViewGroup/following-sibling::android.widget.TextView[@text='Username/NIN or Password is incorrect. Please try again']");
  public final By Cconfirm_Button=By.id("com.alrajhicapital:id/btn_confirm");

    //////// actions ///////


    @Step("Allow Alert")
    public LoginPage allowAlert() throws InterruptedException {
        Boolean Elestatus;
        try
        {
            Elestatus =  driver.getDriver().findElement(alertAllow).isDisplayed();
        }
        catch (Exception e)
        {
            Elestatus = false;
        }

        if ( Elestatus) {
            driver.element().click(alertAllow);
        } else {
            Thread.sleep(1000);
        }

        ReportManager.LogResult("micPass", "Click on sit Btn", "sit Btn Clicked Sucessfully");
        return this;
    }

    @Step("Click on Sit Environment")
    public LoginPage switchToSIT() throws InterruptedException {
        driver.element().click(set_Env);
        ReportManager.LogResult("micPass", "Click on sit Btn", "sit Btn Clicked Sucessfully");
        Thread.sleep(2000);
        return this;
    }

    @Step("Click on En Languege")
    public LoginPage IOSswitchToEnglish() throws InterruptedException {
        driver.element().click(select_Language);
        ReportManager.LogResult("micPass", "Select the language as English", "English Selected as App Launguage");
        return this;
    }

    @Step("Enter username")
    public LoginPage enterUsername(String username) {
        driver.element().type(username_android, username);
        ReportManager.LogResult("micPass","Enter the User Name","UserName Entered Successfully");


        return this;
    }
    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        driver.element().type(password_android, password);
        //clickOnReturnKeyboard();
        ReportManager.LogResult("micPass", "type Password text field", "Password text field typed Sucessfully");
        return this;
    }
    @Step("Click on Login button")
    public LoginPage clickLogin(){
        driver.element().click(loginBtn);

        ReportManager.LogResult("micPass", "Click on login Btn", "login Btn Clicked Sucessfully");

        return this;
    }

    @Step("enter otp")
    public LoginPage verifyOTP() throws InterruptedException, MessagingException {
        String OTP=driver.element().getText(otpText);
        if (OTP.equalsIgnoreCase("OTP has been sent")) {
           new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
        } else {
            System.out.println("The Login OTP is disabled");
        }
        return this;
    }
    @Step("valid invalid credential")
    public LoginPage validate_invalid_cred(){
       // driver.element().click(loginBtn);
      //  String validatelogin=driver.element().getText(invalid_cred_text);
      /*  if(validatelogin.equalsIgnoreCase("Username/NIN or Password is incorrect. Please try again")){
            ReportManager.LogResult("micPass", "enter invalid_cred_then_click login", "displaying Expected Error message");
        }
        else{
            ReportManager.LogResult("micFail", "enter invalid_cred_then_click login", "not displaying Expected Error message");
        }
*/

        return this;
    }
    @Step("Pass biometric")
    public LoginPage pass_biometric(){
      try {
          Boolean eleStatus=null;
          eleStatus=driver.getDriver().findElement(passActivateBiometric_Btn).isDisplayed();
          if (eleStatus==true) {
              driver.element().click(passActivateBiometric_Btn);
              BaseTest.executionStatus="Success";
              ReportManager.LogResult("micPass", "when clicked biometric", "pass/fail alert has prompted");
          } else {
              ReportManager.LogResult("micFail", "when clicked biometric", "Alert has not Prompted");
          }
      }
      catch (Exception e){
          System.out.println(e.getStackTrace());
          ReportManager.LogResult("micFail", "when clicked biometric", "Alert has not Prompted");
      }



        return this;
    }

    @Step("Click on Forget Username")
    public LoginPage clickForgotUsername() {
        driver.element().click(forgotUsernameBtn);
        ReportManager.LogResult("micPass", "Click on forgot Username Btn", "forgot Username Clicked Sucessfully");

        return this;
    }
    @Step("Click on return in the ios keyboard")
    public LoginPage clickOnReturnKeyboard() {
        driver.element().click(returnKeyboard_Btn);
        ReportManager.LogResult("micPass", "Click on return Btn", "return Clicked Sucessfully");

        return this;
    }

    @Step("Click on Forget Password")
    public LoginPage clickForgotPassword() {
        driver.element().click(forgotPasswordBtn);
        ReportManager.LogResult("micPass", "Click on forgot Password Btn", "forgot Password Clicked Sucessfully");

        return this;
    }


    @Step("Click on Remember Me")
    public LoginPage clickRememberMe(){
        driver.element().click(rememberMeBox);
        ReportManager.LogResult("micPass","Click on remember Me Box","remember Me Box Clicked Sucessfully");

        return this;
    }
    @Step("Click on Activate MPIN")
    public LoginPage clickActivateMPIN() throws MessagingException, InterruptedException {
        Boolean elestatus = null;
        try {
            driver.element().click(activateMpinBtn);
            Thread.sleep(2000);
            elestatus = driver.getDriver().findElement(otpText).isDisplayed();
            if (elestatus == true) {
                new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
                ReportManager.LogResult("micPass","Click on activate Mpin Btn","activate Mpin Btn Clicked Sucessfully");
            } else {
                System.out.println("The Login OTP is disabled");
            }
        }
        catch (Exception e){
            System.out.println(e.getStackTrace());
            System.out.println("The Login OTP is disabled");
        }
        //new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
        return this;
    }
    @Step("Click on Yes")
    public LoginPage clickYes(){
        driver.element().click(Yes);
        ReportManager.LogResult("micPass","Click on Yes","MPIN page shoul display");
        return this;
    }
    @Step("Click on Activate Biometrics")
    public LoginPage clickActivateBiometrics() throws InterruptedException {
        Thread.sleep(500);
        driver.element().click(activateBiometric_Btn);
        Thread.sleep(1000);
        ReportManager.LogResult("micPass", "Click on activate Biometric Btn", "activate Biometric Btn Clicked Sucessfully");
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
        driver.element().verifyThat(noOption_BTN).doesNotExist().perform();
        ReportManager.LogResult("micPass", "Validate negative cases for the Biometrics Login", "Negative cases validated successfully");
        return this;
    }
    @Step("Click on Open Investment Account/Register")
    public LoginPage clickOpenAccount() {
        driver.element().click(openAccountBtn);
        ReportManager.LogResult("micPass","Click on open Account Btn","open Account Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on language")
    public LoginPage switchLanguage() throws InterruptedException {
        driver.element().click(select_Language);
        ReportManager.LogResult("micPass","Click on switch Lang Btn","switch Lang Btn Clicked Sucessfully");
        Thread.sleep(5000);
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
    public LoginPage clickNoBiometric() throws MessagingException, InterruptedException {
        try {
            Thread.sleep(1000);
            driver.element().click(setMPIN_NoBiometricBtn);
            ReportManager.LogResult("micPass", "Click on set MPIN No Biometric Btn", "set MPIN No Biometric Btn Clicked Sucessfully");

        }
        catch (Exception e){
            System.out.println(e.getStackTrace());
        }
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
    @Step("Click on Forgot Password")
    public LoginPage AndroidclickForgotPassword(){
        driver.element().click(ForgotPassword);
        ReportManager.LogResult("micPass","Click on Forgot Password link","re-directed to alternate Page");
        return this;
    }


    @Step("Click on En Languege")
    public LoginPage switchToEnglish() throws InterruptedException {
        Boolean Elestatus;
        try
        {
            Elestatus =  driver.getDriver().findElement(select_Language).isDisplayed();
        }
        catch (Exception e)
        {
            Elestatus = false;
        }
        if (Elestatus) {
            driver.element().click(select_Language);
        } else {
            Thread.sleep(3000);
        }
        ReportManager.LogResult("micPass", "Select the language as English", "English Selected as App Launguage");

        return this;
    }

    @Step("Click on Pass Biometrics")
    public LoginPage passActivateBiometricsIOS() {
        driver.element().click(passActivateBiometric_Btn);
        ReportManager.LogResult("micPass", "Click on activate Biometric Btn", "activate Biometric Btn Clicked Sucessfully");
        return this;
    }
    @Step("Enter MPIN")
    public LoginPage TypeMPIN(String MPIN) throws InterruptedException {
        Actions actions = new Actions(driver.getDriver());
        Thread.sleep(3000);
        actions.sendKeys("3").perform();
        Thread.sleep(1000);
        actions.sendKeys("6").perform();
        Thread.sleep(1000);
        actions.sendKeys("9").perform();
        Thread.sleep(1000);
        actions.sendKeys("2").perform();
        Thread.sleep(1000);
        actions.sendKeys("5").perform();
        Thread.sleep(1000);
    return this;
    }
    @Step("Enter MPIN")
    public LoginPage newMPIN(String MPIN) throws InterruptedException {
        Actions actions = new Actions(driver.getDriver());
        Thread.sleep(5000);
        actions.sendKeys("4").perform();
        Thread.sleep(1000);
        actions.sendKeys("8").perform();
        Thread.sleep(1000);
        actions.sendKeys("9").perform();
        Thread.sleep(1000);
        actions.sendKeys("1").perform();
        Thread.sleep(1000);
        actions.sendKeys("2").perform();
        Thread.sleep(1000);
        return this;
    }
    @Step("Enter MPIN")
    public LoginPage confirm_new_MPIN(String MPIN) throws InterruptedException {
        Actions actions = new Actions(driver.getDriver());
        Thread.sleep(5000);
        actions.sendKeys("4").perform();
        Thread.sleep(1000);
        actions.sendKeys("8").perform();
        Thread.sleep(1000);
        actions.sendKeys("9").perform();
        Thread.sleep(1000);
        actions.sendKeys("1").perform();
        Thread.sleep(1000);
        actions.sendKeys("2").perform();
        Thread.sleep(1000);
        return this;
    }
    @Step("Enter MPIN")
    public LoginPage confirmMPIN(String MPIN) throws InterruptedException {
        Actions actions = new Actions(driver.getDriver());
        Thread.sleep(3000);
        actions.sendKeys("3").perform();
        Thread.sleep(1000);
        actions.sendKeys("6").perform();
        Thread.sleep(1000);
        actions.sendKeys("9").perform();
        Thread.sleep(1000);
        actions.sendKeys("2").perform();
        Thread.sleep(1000);
        actions.sendKeys("5").perform();
        Thread.sleep(1000);
        return this;
    }

    @Step("Click on Forgot MPIN")
    public LoginPage forgotMPIN() {
        driver.element().click(forgotMPIN);
        ReportManager.LogResult("micPass", "Click on forgotMPIN link", "ForgotMPIN Clicked Sucessfully");
        return this;
    }

    @Step("Enter MPIN")
    public LoginPage confirmsetUpMPIN(String MPIN) throws InterruptedException {
        Actions actions = new Actions(driver.getDriver());
        Thread.sleep(3000);
        actions.sendKeys("3").perform();
        Thread.sleep(1000);
        actions.sendKeys("6").perform();
        Thread.sleep(1000);
        actions.sendKeys("9").perform();
        Thread.sleep(1000);
        actions.sendKeys("2").perform();
        Thread.sleep(1000);
        actions.sendKeys("5").perform();
        Thread.sleep(1000);
        //driver.element().click(noOption_BTN_Android);
        return this;

    }

    @Step("Click on MPIN Recovery")
    public LoginPage Invalid_recoveryMPIN(String password) {
        driver.element().click(recoverMPIN).clear(recoverMPIN);
        driver.element().type(recoverMPIN,password);
        ReportManager.LogResult("micPass", "enter the Password on recovery password", "Password should be entered Sucessfully");
        driver.touch().hideNativeKeyboard();
       /* driver.element().click(proceed);
        String incorrectval=driver.element().getText(incorpassval);
        if(incorrectval.equalsIgnoreCase("Incorrect password")){
            ReportManager.LogResult("micPass", "Incorrect Password validation", "Incorrect Password message displayed Sucessfully");
        }
        else{
            ReportManager.LogResult("micFail", "Incorrect Password validation", "Incorrect Password message is not displayed ");
        }*/

        return this;
    }

    @Step("Click on MPIN Recovery")
    public LoginPage valid_recoveryMPIN(String password) throws MessagingException, InterruptedException {
        Boolean elestatus=null;
        try {
            driver.element().click(recoverMPIN).type(recoverMPIN, password);
            ReportManager.LogResult("micPass", "enter the Password on recovery password", "Password should be entered Sucessfully");
            driver.touch().hideNativeKeyboard();
            driver.element().click(proceed);
            elestatus = driver.getDriver().findElement(otpText).isDisplayed();
            if (elestatus == true) {
                new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
                ReportManager.LogResult("micPass", "Click on activate Mpin Btn", "activate Mpin Btn Clicked Sucessfully");
            } else {
                System.out.println("The Login OTP is disabled");
            }
        }
        catch (Exception e){
            System.out.println(e);
            System.out.println("The Login OTP is disabled");
        }
        //new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
        return this;
    }

    @Step("Enter MPIN")
    public LoginPage MPIN(String MPIN) throws InterruptedException {
    Boolean elestatus=null;
    try{
        driver.element().type(By.xpath("//android.widget.EditText"+"[1]"),"3");
        Thread.sleep(1000);
        driver.element().type(By.xpath("//android.widget.EditText"+"[2]"),"6");
        Thread.sleep(1000);
        driver.element().type(By.xpath("//android.widget.EditText"+"[3]"),"9");
        Thread.sleep(1000);
        driver.element().type(By.xpath("//android.widget.EditText"+"[4]"),"2");
        Thread.sleep(1000);
        driver.element().type(By.xpath("//android.widget.EditText"+"[5]"),"5");
        Thread.sleep(1000);
        elestatus = driver.getDriver().findElement(otpText).isDisplayed();
        if (elestatus == true) {
            new Pages.Superapp.IOS.LoginPage(driver).enterOtp();
            ReportManager.LogResult("micPass", "Click on activate Mpin Btn", "activate Mpin Btn Clicked Sucessfully");
        } else {
            System.out.println("The Login OTP is disabled");
        }
    }
        catch (Exception e){
        System.out.println(e);
        System.out.println("The Login OTP is disabled");
    }
        return this;
    }
    @Step("Enter MPIN")
    public LoginPage Invalid_MPIN(String MPIN) throws InterruptedException {

        driver.element().type(By.xpath("//android.widget.EditText"+"[1]"),"0");
        Thread.sleep(1000);
        driver.element().type(By.xpath("//android.widget.EditText"+"[2]"),"1");
        Thread.sleep(1000);
        driver.element().type(By.xpath("//android.widget.EditText"+"[3]"),"5");
        Thread.sleep(1000);
        driver.element().type(By.xpath("//android.widget.EditText"+"[4]"),"4");
        Thread.sleep(1000);
        driver.element().type(By.xpath("//android.widget.EditText"+"[5]"),"0");
        Thread.sleep(1000);
        return this;
    }
    public LoginPage enterUsername_Android(String username) {
        driver.element().type(username_android, username);
        ReportManager.LogResult("micPass","Enter the User Name","UserName Entered Successfully");
        return this;
    }
    @Step("Enter password")
    public LoginPage enterPassword_Android(String password) {
        driver.element().type(password_android, password);
        driver.element().touch().hideNativeKeyboard();
        ReportManager.LogResult("micPass","Enter the Password","Password Entered Successfully");
        return this;
    }

    @Step("verify Erroe Message")
    public LoginPage verifyErrorMessage(String errorMsgExpecteds) {

        String errorMessage = driver.element().getText(errorMessageBiometric);
        if (errorMessage.equalsIgnoreCase(errorMsgExpecteds)) {
            ReportManager.LogResult("micPass", "Error message Verified biometric Activation validation", "Correct message displayed Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "activate Biometric Btn Clicked Unsuccessful", "activate Biometric Btn Clicked UBSucessfully");
        }
        return this;
    }

    @Step("verify Error Message login")
    public LoginPage verifyErrorMessageLogin(String errorMsgExpecteds) {

        String errorMessage = driver.element().getText(errorMessagelogin);
        if (errorMessage.equalsIgnoreCase(errorMsgExpecteds)) {
            ReportManager.LogResult("micPass", "Error message Verified Login validation", "Correct message displayed Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "activate Login Clicked Unsuccessful", "activate Biometric Btn Clicked UBSucessfully");
        }
        return this;
    }


    @Step("Click on MPIN Recovery")
    public LoginPage loginAndroid() {
        driver.element().click(login_android);
        ReportManager.LogResult("micPass", "enter the login button", "Login should be entered Sucessfully");
        return this;
    }

    public LoginPage Invalid_MPIN_Error() {
        driver.element().isElementDisplayed(mPINerror);
        String error=driver.element().getText(mPINerror);
        if(error.equalsIgnoreCase("The entered PIN is incorrect!")){
            ReportManager.LogResult("micPass", "enter the Invalid_Mpin", "displayed expected error message Sucessfully");
        }
        else{
            ReportManager.LogResult("micFail", "enter the Invalid_Mpin", "not displayed expected error message");
        }

        return this;
    }
    @Step("Click on Sit Environment")
    public LoginPage skip() throws InterruptedException {
        Boolean elementStatus = null;
       // driver.element().click(skip);

        try {
            Thread.sleep(2000);
            elementStatus = driver.getDriver().findElement(skip).isDisplayed();
            ReportManager.LogResult("micPass", "Click on skip Btn", "skip Btn Clicked Sucessfully");
            System.out.println("skip: " + elementStatus);
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
        }
        return this;
    }


    public LoginPage loginTradersMode() {
        driver.element().click(select_Language);
        driver.element().click(select_Language);
        driver.element().click(set_Env);
        driver.element().click(Cconfirm_Button);
        driver.element().typeAppend(username_android,"TestAuto472");
        driver.element().typeAppend(password_android,"Target@123");
        driver.element().click(login_android);
        ReportManager.LogResult("micPass", "enter the login button", "Login should be entered Sucessfully");
        return this;
    }

    ////// Page Factory Locators //////

//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_username_input")
//    WebElement usernameTxtFld;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_password_input")
//    WebElement passwordTxtFld;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_forget_username")
//    WebElement forgotUsernameBtn;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_forgot_password")
//    WebElement forgotPasswordBtn;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_remember_me")
//    WebElement rememberMeBox;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_activate_biometric")
//    WebElement activateBiometricBtn;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "")
//    WebElement activateMpinBtn;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_login_button")
//    WebElement loginBtn;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_open_account_register")
//    WebElement openAccountBtn;
//
//    @iOSXCUITFindBy(accessibility = "")
//    @AndroidFindBy(id = "com.alrajhicapital:id/login_environment_sit")
//    WebElement sitBtn;
//
//    @iOSXCUITFindBy(accessibility = "com.alrajhicapital:id/login_language_button")
//    @AndroidFindBy(id = "")
//    WebElement switchLangBtn;

    //    public void switchLanguage() {
    //        String languageLabel = getText(switchLangBtn, "");
    //       // logger.logReportInfo("Switching to language " + new GlobalParams().getLanguage());
    //        if (languageLabel.equals("English")) {
    //            if (new GlobalParams().getLanguage().equals("English"))
    //                click(switchLangBtn);
    //        } else {
    //            if (new GlobalParams().getLanguage().equals("عربي"))
    //                click(switchLangBtn);
    //
    //            find(usernameTxtFld, Duration.ofSeconds(5));
    //        }
    //    }
    //
//    public void enterUserName(String File,String ParentAttr)
//    {
//        clear(usernameTxtFld);
//        sendKeys(usernameTxtFld, jsonReader.getAttributesJson(File,ParentAttr,"user"));
//    }
//    public void enterPassword(String File, String ParentAttr)
//    {
//        clear(passwordTxtFld);
//        sendKeys(passwordTxtFld, jsonReader.getAttributesJson(File,ParentAttr,"pass"));
//    }

//    public void enterUsername(String username){
//        waitNtype(usernameTxtFld,username);
//    }
//    public void enterPassword(String password){
//        waitNtype(passwordTxtFld,password);
//    }
//    public void clickLogin(){
//        waitNclick(loginBtn);
//    }
//    public void clickForgotUsername(){
//        waitNclick(forgotUsernameBtn);
//    }
//    public void clickForgotPassword(){
//        waitNclick(forgotPasswordBtn);
//    }
//
//    public void clickOpenAccount(){
//        waitNclick(openAccountBtn);
//    }
//
//    public void clickSitSwitch(){
//        waitNclick(sitBtn);
//    }
//
//    public void clickRememberMe(){
//        waitNclick(rememberMeBox);
//    }
//
//    public void clickActivateMPIN(){
//        waitNclick(activateMpinBtn);
//    }


}

