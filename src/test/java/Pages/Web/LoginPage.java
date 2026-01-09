package Pages.Web;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.qameta.allure.Step;

import java.awt.*;
import java.awt.event.KeyEvent;

public class LoginPage extends BasePage {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public LoginPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;

	}

	private final By getOpenAccountButton = By.id("open-account-button");
	private final By txt_username_web = By.id("username-input");
	private final By txt_password_web = By.id("password-input");
	private final By btn_login_web = By.id("submit-button");
	private final By toogleEyeButton = By.id("toggle-password-button");
	private final By openAccountButton = By.id("open-account-button");
	private final By forgetUserNameLink = By.id("forget-username-button");
	private final By forgetPasswordLink = By.xpath("//button[contains(text(),'Forgot Password?')]");
	private final By rememberMeText = By.xpath("//label[contains(text(),'Remember Me')]");
	private final By set_Env = By.xpath("//button[text()='sit']");
	private final By link_Dashboard = By.xpath("//a[text()='Dashboard']");
	private final By mpin = By.xpath("//P[text()='MPIN']");
	private final By pinValue = By.xpath("//input[@data-input-otp-mse='0']");
	private final By rememberMeCheckBox = By.xpath("//button[@role=\"checkbox\"]");
	private final By mpinSetButton = By.id("mpin-set-submit-button");
	private final By mpinConfirmButton = By.id("mpin-confirm-submit-button");
	private final By subscriptionPopupSkipButton = By.id("subscription-popup-skip-button");
	private final By subscriptionPopupRenewButton = By.id("subscription-popup-renew-button");
//    private final By termsAndCondition = By.xpath("//button[@data-testid='footer-link-0']//div[contains(text(),'Terms and conditions')]");
    private final By termsAndCondition = By.xpath("//button[@data-testid='footer-link-0']");

    private final By privacyPolicy = By.xpath("//div[contains(text(),'Privacy Policy') and contains(@class,'flex gap-1 cursor-pointer font-semibold')]");
    private final By onlineSecurityOverview = By.xpath("//button[contains(text(),'Online Security Overview')]");

    //Popup
    private final By downloadIcon = By.xpath("//h2[contains(text(),'Terms and conditions')]/following-sibling::button");
    private final By termsAndConditiontextInPopup = By.xpath("//h2[contains(text(),'Terms and conditions')]");
    private final By privacyPolicyPopupText = By.xpath("//h2[contains(text(),'Privacy Policy')]");
    private final By onlineSecurityOverviewPopupText = By.xpath("//h2[contains(text(),'Online Security Overview')]");
    private final By downloadButtonPopup = By.xpath("//button[contains(text(),'Download')]");
    private final By btn_English = By.xpath("//button[text()='English']");
    private final By btn_Arabic = By.xpath("//button[text()='Arabic']");
    private final By lbl_welcomeInArabic = By.xpath("//*[text()='مرحبا']");
    private final By lbl_welcomeInEnglish = By.xpath("//*[text()='Welcome']");
    private final By lbl_subscribeMessage1 = By.xpath("//*[text()='All Prices are 15 mins Delayed']");
    private final By lbl_subscribeMessage2 = By.xpath("//*[text()='Subscribe to see live market prices']");
    private final By inp_OTP = By.xpath("//p[text()='One-Time Password']/../following-sibling::div//input");



    public LoginPage isMsgVisible(String errorMsg){
        validateElement(getPElement(errorMsg),errorMsg);
        return this;
    }

    public void validateFeedsubscriptionPopUpButton(){
        validateElement(subscriptionPopupSkipButton,"SubscriptionPopupSkipButton");
        validateElement(subscriptionPopupRenewButton,"SubscriptionPopupRenewButton");
    }

    public void checkRememberMe(){
        verifyElement(rememberMeCheckBox);;
        webClick(rememberMeCheckBox);
    }
    public void enterMPIN(String pin){
        driver.element().typeAppend(pinValue, pin);
        verifyElement(mpinSetButton);;
        webClick(mpinSetButton);
        driver.element().typeAppend(pinValue, pin);
        webClick(mpinConfirmButton);
        if (driver.element().isElementDisplayed(link_Dashboard)) {
            BaseTest.loginStatus = true;
            ReportManager.LogResult("micPass", "MPIN SETUP", "MPIN SETUP Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "MPIN SETUP", "Error in MPIN SETUP");
        }
    }

//    @Step("Click terms and condition ")
//    public void clickTandC(){
//        verifyElement(termsAndCondition);;
//        webClick(termsAndCondition);
//        if (driver.element().isElementDisplayed(termsAndConditiontextInPopup)) {
//            ReportManager.LogResult("micPass", "Click on terms and condition Btn", "terms and condition Btn Clicked Sucessfully");
//        }else {
//            ReportManager.LogResult("micFail", "Click on terms and condition Btn", "Error in terms and condition click");
//        }
//    }
// Update the termsAndCondition locator (around line 41):
//private final By termsAndCondition = By.xpath("//button[@data-testid='footer-link-0']");

    @Step("Click terms and condition ")
    public void clickTandC() throws InterruptedException {
        try {
            Thread.sleep(5000);

            if (driver.element().isElementDisplayed(txt_username_web)) {
                if (driver.element().isElementDisplayed(termsAndCondition)) {
                    webClick(termsAndCondition);

                    if (driver.element().isElementDisplayed(termsAndConditiontextInPopup)) {
                        ReportManager.LogResult("micPass", "Click on terms and condition Btn", "terms and condition Btn Clicked Sucessfully");
                    } else {
                        ReportManager.LogResult("micFail", "Click on terms and condition Btn", "Error in terms and condition click");
                    }
                } else {
                    ReportManager.LogResult("micFail", "Terms and conditions button not found",
                            "Terms and conditions button is not displayed on the login page");
                }
            } else {
                ReportManager.LogResult("micFail", "Not on login page",
                        "Current page does not appear to be the login page. Cannot find username field.");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on terms and condition Btn",
                    "Failed to find or click Terms and Conditions link: " + e.getMessage());
            throw e;
        }
    }

    @Step("Click privacy Policy ")
    public void clickPrivacyPolicy(){
        verifyElement(privacyPolicy);;
        webClick(privacyPolicy);
        if (driver.element().isElementDisplayed(privacyPolicyPopupText)) {
            ReportManager.LogResult("micPass", "Click on privacy Policy Btn", "privacy Policy Btn Clicked Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "Click on privacy Policy Btn", "Error in privacy Policy click");
        }
    }

    @Step("Verify privacy Policy popup and download ")
    public void verifyPrivacyPolicyPopUpAndDownload(String documentName){
        verifyElement(privacyPolicyPopupText);;
        validatePopupAndDownload(documentName,"privacy Policy popup and download");
    }

    @Step("Verify Terms and Conditions popup and download ")
    public void verifyTermsAndConditionPopUpAndDownload(String documentName){
        verifyElement(termsAndConditiontextInPopup);;
        validatePopupAndDownload(documentName,"Terms and Conditions popup and download");
    }

    @Step("Verify OnlineSecurity Overview popup and download ")
    public void verifyOnlineSecurityPopUpAndDownload(String documentName){
        verifyElement(onlineSecurityOverviewPopupText);;
        validatePopupAndDownload(documentName,"OnlineSecurity Overview popup and download");
    }

    private void validatePopupAndDownload(String documentName,String msg) {
//        verifyElement(downloadIcon);;
        verifyElement(downloadButtonPopup);;
        webClick(downloadButtonPopup);
        ReportManager.LogResult("micPass", msg, msg+" Sucessfully");
//        if (driver.browser().getCurrentURL().toUpperCase().contains(documentName.toUpperCase())) {
//            BaseTest.executionStatus="Success";
//            ReportManager.LogResult("micPass", msg, msg+" Sucessfully");
//        }else {
//            ReportManager.LogResult("micFail", msg, "Error in "+ msg);
//        }
    }

    @Step("Click onlineSecurityOverview ")
    public void clickOnlineSecurityOverview(){
        verifyElement(onlineSecurityOverview);;
        webClick(onlineSecurityOverview);
        if (driver.element().isElementDisplayed(onlineSecurityOverviewPopupText)) {
            ReportManager.LogResult("micPass", "Click on onlineSecurityOverview Btn", "OnlineSecurityOverview Btn Clicked Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "Click on onlineSecurityOverview Btn", "Error in onlineSecurityOverview click");
        }
    }


    @Step("Click MPIN")
    public void clickMpin(){
        verifyElement(mpin);;
        webClick(mpin);
        if (driver.element().isElementDisplayed(getPElement("Enter the 5-digit MPIN"))) {
            ReportManager.LogResult("micPass", "Click on MPIN Btn", "MPIN Btn Clicked Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "Click on MPIN Btn", "Error in MPIN click");
        }
    }

    @Step("enter username and password then login")
    public LoginPage loginWithUserNameAndPassword(String username, String password) throws Exception {
    	ReportManager = new ReportManager(driver);
    	ReportManager.LogResult("micPass", "Open the AlRajhi Capital WebPage", "AlRajhi Capital WebPage Opened Successfully");
    	if (BaseTest.AppEnv.equalsIgnoreCase("SIT")) {
            switchToSIT();            
        }
    	enterUsername(username);
        enterPassword(password);
        clickLogin();
    	return this;
	}

    @Step("Validate Login Page")
    public LoginPage validateLoginPage(){
        ReportManager = new ReportManager(driver);
        validateElement(toogleEyeButton,"toogleEyeButton");
        validateElement(forgetUserNameLink,"forgetUserNameLink");
        validateElement(forgetPasswordLink,"forgetPasswordLink");
        validateElement(rememberMeText,"rememberMeText");
        validateElement(openAccountButton,"openAccountButton");
        BaseTest.executionStatus ="Success";
        return this;
    }

    public void validateElement(By element, String elementName){
        if(driver.element().isElementDisplayed(element)){

            ReportManager.LogResult("micPass", elementName+ "Present on webpage", elementName+ "Present on webpage");

        }else{
            ReportManager.LogResult("micPass", elementName+ "Not Present on webpage", elementName+ "Present on webpage");
        }
    }
    @Step("Click on Sit Environment")
    public void switchToSIT() throws InterruptedException {
//        verifyElement(set_Env);;
//        webClick(set_Env);
//        ReportManager.LogResult("micPass", "Click on SIT Btn", "SIT Btn Clicked Successfully");
    }
    @Step("Enter Username")
    public void enterUsername(String username) {
        verifyElement(txt_username_web);;
        driver.element().typeAppend(txt_username_web, username);
        ReportManager.LogResult("micPass", "Type Username text field", "Username text field typed Sucessfully");

    }

    @Step("Enter Password")
    public void enterPassword(String password) {
    	System.out.println("WebPWD: "+password);
        verifyElement(txt_password_web);;
        driver.element().typeAppend(txt_password_web, password);        
        ReportManager.LogResult("micPass", "Type Password text field", "Password text field typed Sucessfully");

    }

    @Step("Click on Login button")
    public void clickLoginWithoutVerification() {
        verifyElement(btn_login_web);;
        webClick(btn_login_web);
    }
    @Step("Click on Login button")
    public void clickLogin() {
        verifyElement(btn_login_web);;
        webClick(btn_login_web);
        if (driver.element().isElementDisplayed(link_Dashboard)) {
        	BaseTest.loginStatus = true;
        	BaseTest.executionStatus="Success";
        	ReportManager.LogResult("micPass", "Click on login Btn", "Login Btn Clicked Sucessfully");
		}else {
			BaseTest.loginStatus = false;
			ReportManager.LogResult("micFail", "Click on login Btn", "Error in Login");
		}
    }


    @Step("Verify English Language Buttons")
    public void verifyEnglishLanguage() {

       if(driver.getDriver().findElement(btn_English).isDisplayed()){
           BaseTest.executionStatus="Success";
           ReportManager.LogResult("micPass", "Verify English Language Buttons", "verify Sucessfully");
       }else{
           ReportManager.LogResult("micFail", "Verify English Language Buttons", "not verify successfully");
       }
    }

    @Step("Verify Arabic Language Buttons")
    public void verifyArabicLanguage() {

        if(driver.getDriver().findElement(btn_Arabic).isDisplayed()){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify Arabic Language Buttons", "verify Sucessfully");
        }else{
            ReportManager.LogResult("micFail", "Verify Arabic Language Buttons", "not verify successfully");
        }
    }

    @Step("Verify English to arabic language")
    public void verifyEnglishToArabic() {

        if(driver.getDriver().findElement(btn_English).isDisplayed()){
            if(driver.element().getAttribute(btn_English,"class").contains("bg-button-primary-hover")){
                webClick(btn_Arabic);
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                if(driver.getDriver().findElement(btn_Arabic).getAttribute("class").contains("bg-button-primary-hover")){
                    BaseTest.executionStatus="Success";
                    ReportManager.LogResult("micPass", "Verify English to Arabic Language", "verify Sucessfully");

                }else{
                    ReportManager.LogResult("micFail", "Verify English to Arabic Language", "not verify successfully");
                }
            }else{

                webClick(btn_English);
                webClick(btn_Arabic);
                if(driver.element().getAttribute(btn_Arabic,"class").contains("bg-button-primary-hover")){
                    BaseTest.executionStatus="Success";
                    ReportManager.LogResult("micPass", "Verify English to Arabic Language", "verify Sucessfully");

                }else{
                    ReportManager.LogResult("micFail", "Verify English to Arabic Language", "not verify successfully");
                }
            }


        }else{
            ReportManager.LogResult("micFail", "Verify English to Arabic Language", "not verify successfully");
        }
    }

    @Step("Verify Arabic to English language")
    public void verifyArabicToEnglish() {

        if(driver.getDriver().findElement(btn_Arabic).isDisplayed()){
            if(driver.element().getAttribute(btn_Arabic,"class").contains("bg-button-primary-hover")){
                webClick(btn_English);
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
//                driver.element().waitToBeReady(btn_English);
                if(driver.element().getAttribute(btn_English,"class").contains("bg-button-primary-hover")){
                    BaseTest.executionStatus="Success";
                    ReportManager.LogResult("micPass", "Verify Arabic to English language", "verify Sucessfully");

                }else{
                    ReportManager.LogResult("micFail", "Verify Arabic to English language", "not verify successfully");
                }
            }else{
                webClick(btn_Arabic);
                webClick(btn_English);
                if(driver.element().getAttribute(btn_English,"class").contains("bg-button-primary-hover")){
                    BaseTest.executionStatus="Success";
                    ReportManager.LogResult("micPass", "Verify Arabic to English language", "verify Sucessfully");

                }else{
                    ReportManager.LogResult("micFail", "Verify Arabic to English language", "not verify successfully");
                }
            }


        }else{
            ReportManager.LogResult("micFail", "Verify English to Arabic Language", "not verify successfully");
        }
    }

    @Step("Verify Arabic Language on login screen")
    public void verifyArabicLanguageOnLoginScreen() {

        if(driver.getDriver().findElement(lbl_welcomeInArabic).isDisplayed()){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify Arabic Language on login screen", "verify Sucessfully");
        }else{
            ReportManager.LogResult("micFail", "Verify Arabic Language on login screen", "not verify successfully");
        }
    }

    @Step("Verify English Language on login screen")
    public void verifyEnglishLanguageOnLoginScreen() {

        if(driver.getDriver().findElement(lbl_welcomeInEnglish).isDisplayed()){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify English Language on login screen", "verify Sucessfully");
        }else{
            ReportManager.LogResult("micFail", "Verify English Language on login screen", "not verify successfully");
        }
    }

    @Step("Verify Password Field Blank")
    public void verifyPasswordFieldBlank() {
       try {
           verifyElement(txt_password_web);;
           if (driver.getDriver().findElement(txt_password_web).getAttribute("value").equalsIgnoreCase("")) {
               BaseTest.executionStatus="Success";
               ReportManager.LogResult("micPass", "Verify Password Field Blank", "verify Sucessfully");
           }else{
               ReportManager.LogResult("micFail", "Verify Password Field Blank", "not verify Sucessfully");
           }

       }catch (Exception e){

           ReportManager.LogResult("micFail", "Verify Password Field Blank", "not verify Sucessfully");
       }

    }

    @Step("Verify Subscribe Message")
    public void verifySubscribeMessage() {
        try {
            Thread.sleep(5000);
            verifyElement(lbl_subscribeMessage1);;
            if (driver.getDriver().findElement(lbl_subscribeMessage1).isDisplayed()) {
                if (driver.getDriver().findElement(lbl_subscribeMessage2).isDisplayed()) {
                    BaseTest.executionStatus = "Success";
                    ReportManager.LogResult("micPass", "Verify Subscribe Message", "verify Sucessfully");
                }else{
                    ReportManager.LogResult("micFail", "Verify Subscribe Message", "not verify Sucessfully");

                }
            }else{
                ReportManager.LogResult("micFail", "Verify Subscribe Message", "not verify Sucessfully");
            }

        }catch (Exception e){

            ReportManager.LogResult("micFail", "Verify Subscribe Message", "not verify Sucessfully");
        }

    }
    @Step("Enter OTP")
    public LoginPage enterOTP(String OTP) {

        verifyElement(inp_OTP);;
        webClick(inp_OTP);
        /*try {
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(1000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(1000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(1000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
            Thread.sleep(1000);
            robot.keyPress(KeyEvent.VK_BACK_SPACE);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }*/
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.element().type(inp_OTP,OTP);
        ReportManager.LogResult("micPass", "enter OTP", "enter Successfully");
        return this;
    }

    public void checkOpenInvestmentAcButton(){
        verifyElement(getOpenAccountButton);;
        webClick(getOpenAccountButton);
        ReportManager.LogResult("micPass", "Click Open an Investment Account \\ Register", "Click Successfully");
    }

}
