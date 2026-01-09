package Pages.Web;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class UserNameRecoveryPage extends  BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public UserNameRecoveryPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By forgotUserNameLink = By.xpath("//*[@id='forget-username-button']");
    private final By inp_nationalId = By.xpath("//input[@id='forget-username-nationalId-input']");
    private final By lbl_usernameRecovery = By.xpath("//*[text()='Username recovery']");
    private final By nationalIdErrorMessage = By.xpath("//label[text()='National ID / Iqama No.']/../p[@class='text-xs text-error-700']");
    private final By mobileNumberErrorMessage = By.xpath("//label[text()='Mobile Number']/../p[@class='text-xs text-error-700']");
    private final By prefixMobile = By.xpath("//*[text()='Mobile Number']/..//span[@class='text-input-text text-sm']");
    private final By inp_mobile = By.xpath("//*[@id='forget-username-mobile-number-input']");
    private final By btn_proceed = By.xpath("//*[@id='forget-username-submit-button']");
    private final By ErrorMessageForInvalid = By.xpath("//*[@class='text-sm opacity-90 text-error-950']");



    @Step("Click on Forgot UserName link")
    public UserNameRecoveryPage clickForgotUserNameLink() {
        ReportManager = new ReportManager(driver);
        verifyElement(forgotUserNameLink);;
        webClick(forgotUserNameLink);
        ReportManager.LogResult("micPass", "Click on Forgot UserName link", "clicked Successfully");
        return this;
    }

    @Step("Enter national ID")
    public UserNameRecoveryPage enterNationalID(String nationalId) {
        ReportManager = new ReportManager(driver);
        verifyElement(inp_nationalId);;
        webClick(inp_nationalId);
        ReportManager.LogResult("micPass", "Click national ID text box.", "Click national ID text box Successfully");
        driver.element().clear(inp_nationalId);
        driver.element().typeAppend(inp_nationalId,nationalId);
//        webClick(lbl_usernameRecovery);
        ReportManager.LogResult("micPass", "enter national ID", "enter Successfully");
        return this;
    }

    @Step("Validate no Error Message for National ID")
    public UserNameRecoveryPage validateNoErrorMassageForNationalId() {
        ReportManager = new ReportManager(driver);
        try {
            boolean flag = driver.getDriver().findElement(nationalIdErrorMessage).isDisplayed();
            if(flag){
               ReportManager.LogResult("micFail", "Validate National ID Error Message", "Not verified Successfully");
            }
        }catch (Exception e){
            ReportManager.LogResult("micPass", "Validate National ID Error Message", "verify Successfully");
            }
        return this;
    }



    @Step("Validate National ID Error Message")
    public UserNameRecoveryPage validateErrorMassage(String errorMessage) {
        ReportManager = new ReportManager(driver);
        verifyElement(nationalIdErrorMessage);;
        boolean flag=driver.element().getText(nationalIdErrorMessage).equalsIgnoreCase(errorMessage);
        if(flag){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Validate National ID Error Message", "verify Successfully");
        }else{

            ReportManager.LogResult("micFail", "Validate National ID Error Message", "Not verified Successfully");


        }

        return this;
    }
    @Step("Validate Mobile Number prefix is +966")
    public UserNameRecoveryPage validateMobileNumberPrefix(String mobileNumberPrefix) {
        ReportManager = new ReportManager(driver);
        boolean flag=driver.element().getText(prefixMobile).equalsIgnoreCase(mobileNumberPrefix);
        if(flag){

            ReportManager.LogResult("micPass", "Validate National ID Error Message", "verify Successfully");
        }else{
            ReportManager.LogResult("micFail", "Validate National ID Error Message", "Not verified Successfully");
        }
        return this;
    }


    @Step("Enter Mobile Number")
    public UserNameRecoveryPage enterMobileNumber(String mobileNumber) {
        ReportManager = new ReportManager(driver);
        verifyElement(inp_mobile);;
        webClick(inp_mobile);
        ReportManager.LogResult("micPass", "Click Mobile Number text box.", "ClickMobile Number text box Successfully");

        driver.element().clear(inp_mobile);
        driver.element().typeAppend(inp_mobile,mobileNumber);
//        webClick(lbl_usernameRecovery);
        ReportManager.LogResult("micPass", "enter Mobile Number", "enter Successfully");
        return this;
    }


    @Step("Validate Mobile Number Error Message")
    public UserNameRecoveryPage validateMobileNumberErrorMessage(String errorMessage) {
        ReportManager = new ReportManager(driver);
        verifyElement(mobileNumberErrorMessage);;
        boolean flag=driver.element().getText(mobileNumberErrorMessage).equalsIgnoreCase(errorMessage);
        if(flag){

            ReportManager.LogResult("micPass", "Validate Mobile Number Error Message", "verify Successfully");
        }else{

            ReportManager.LogResult("micFail", "Validate Mobile Number Error Message", "Not verified Successfully");


        }
        return this;
    }

    @Step("Validate no Error Message for Mobile Number")
    public UserNameRecoveryPage validateNoErrorMassageForMobileNumber() {
        ReportManager = new ReportManager(driver);
        try {
            boolean flag = driver.getDriver().findElement(mobileNumberErrorMessage).isDisplayed();
            if(flag){
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micFail", "Validate Mobile number No Error Message", "Not verified Successfully");

            }
        }catch (Exception e){
            ReportManager.LogResult("micPass", "Validate Mobile Number No Error Message", "verify Successfully");
        }
        return this;
    }

    @Step("Click On Proceed Button")
    public UserNameRecoveryPage clickOnProceedButton() {
        ReportManager = new ReportManager(driver);
        verifyElement(btn_proceed);;
        webClick(inp_mobile);
        ReportManager.LogResult("micPass", "Click On Proceed Button", "click Successfully");
        return this;
    }

    public void clickProceed(){
        webClick(btn_proceed);
        ReportManager.LogResult("micPass", "Click On Proceed Button", "click Successfully");
    }

    @Step("Validate Error Message for non exists NIN or Mobile Number")
    public UserNameRecoveryPage validateErrorMassageForNonExistsNINOrMobileNumber(String errorMessage) {
        ReportManager = new ReportManager(driver);
        try {
            boolean flag = driver.getDriver().findElement(ErrorMessageForInvalid).isDisplayed();

            if(flag){
                String actualErrorMessage=driver.element().getText(ErrorMessageForInvalid).trim();
                if(actualErrorMessage.equalsIgnoreCase(errorMessage)){
                    BaseTest.executionStatus="Success";
                    ReportManager.LogResult("micPass", "Validate Error Message for invalid Mobile Number", "verify Successfully");
                }else{
                    ReportManager.LogResult("micFail", "Validate Error Message for invalid Mobile Number", "Not verified Successfully");

                }

            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Validate Error Message for invalid Mobile Number", "Not verified Successfully");

        }
        return this;
    }






}
