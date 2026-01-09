package Pages.Web;

import Pages.Superapp.IOS.PasswordRecovery;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PasswordRecoveryPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public PasswordRecoveryPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By forgetPasswordLink = By.xpath("//button[contains(text(),'Forgot Password?')]");
    private final By inp_nationalId = By.xpath("//input[@id='national-id-recovery-password-input']");
    private final By lbl_passwordRecovery = By.xpath("//*[text()='Password recovery']");
    private final By nationalIdErrorMessage = By.xpath("//label[text()='National ID / Iqama No.']/../p[@class='text-xs text-error-700']");
    private final By mobileNumberErrorMessage = By.xpath("//label[text()='Mobile Number']/../p[@class='text-xs text-error-700']");
    private final By prefixMobile = By.xpath("//*[text()='Mobile Number']/..//span[@class='text-input-text text-sm']");
    private final By inp_mobile = By.xpath("//*[@id='mobile-number-recovery-password-input']");
    private final By btn_proceed = By.xpath("//*[@id='proceed-recovery-password-button']");
    private final By ErrorMessageForInvalid = By.xpath("//*[@class='text-sm opacity-90 text-error-950']");
    private final By inp_otp = By.xpath("//*[text()='One-Time Password']/../following-sibling::div//input");



    @Step("Click on Forgot Password link")
    public PasswordRecoveryPage clickForgotPasswordLink() {
        ReportManager = new ReportManager(driver);
        verifyElement(forgetPasswordLink);;
        webClick(forgetPasswordLink);
        ReportManager.LogResult("micPass", "Click on Forgot Password link", "clicked Successfully");
        return this;
    }

    @Step("Enter national ID")
    public PasswordRecoveryPage enterNationalID(String nationalId) {
        ReportManager = new ReportManager(driver);
        verifyElement(inp_nationalId);;
        webClick(inp_nationalId);
        driver.element().clear(inp_nationalId);
        driver.element().typeAppend(inp_nationalId,nationalId);
        webClick(lbl_passwordRecovery);
        ReportManager.LogResult("micPass", "enter national ID", "enter Successfully");
        return this;
    }

    @Step("Validate no Error Message for National ID")
    public PasswordRecoveryPage validateNoErrorMassageForNationalId() {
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
    public PasswordRecoveryPage validateErrorMassage(String errorMessage) {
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
    public PasswordRecoveryPage validateMobileNumberPrefix(String mobileNumberPrefix) {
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
    public PasswordRecoveryPage enterMobileNumber(String mobileNumber) {
        ReportManager = new ReportManager(driver);
        verifyElement(inp_mobile);;
        webClick(inp_mobile);
        driver.element().clear(inp_mobile);
        driver.element().typeAppend(inp_mobile,mobileNumber);
        webClick(lbl_passwordRecovery);
        ReportManager.LogResult("micPass", "enter Mobile Number", "enter Successfully");
        return this;
    }
    @Step("Validate Mobile Number Error Message")
    public PasswordRecoveryPage validateMobileNumberErrorMessage(String errorMessage) {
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
    public PasswordRecoveryPage validateNoErrorMassageForMobileNumber() {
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
    public PasswordRecoveryPage clickOnProceedButton() {
        ReportManager = new ReportManager(driver);
        verifyElement(btn_proceed);;
        webClick(inp_mobile);
        ReportManager.LogResult("micPass", "Click On Proceed Button", "click Successfully");
        return this;
    }

    @Step("Validate Error Message for invalid NIN or Mobile Number")
    public PasswordRecoveryPage validateErrorMassageForInvalidNINOrMobileNumber(String errorMessage) {
        ReportManager = new ReportManager(driver);
        try {
            boolean flag = driver.getDriver().findElement(ErrorMessageForInvalid).isDisplayed();

            if(flag){
                String actualErrorMessage=driver.element().getText(ErrorMessageForInvalid).trim();
                if(actualErrorMessage.equalsIgnoreCase(errorMessage)){
                    BaseTest.executionStatus="Success";
                    ReportManager.LogResult("micPass", "Validate Error Message for invalid NIN or Mobile Number", "verify Successfully");
                }else {

                    ReportManager.LogResult("micFail", "Validate Error Message for invalid NIN or Mobile Number", "Not verified Successfully");
                }
            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Validate Error Message for invalid NIN or Mobile Number", "Not verified Successfully");

        }
        return this;
    }


    @Step("Enter OTP")
    public PasswordRecoveryPage enterOTP(String otp) {
        ReportManager = new ReportManager(driver);
        verifyElement(inp_otp);;
        driver.element().type(inp_otp,otp);
        ReportManager.LogResult("micPass", "Enter OTP", "enter Successfully");
        return this;
    }

    @Step("Validate Error Message for invalid OTP")
    public PasswordRecoveryPage validateErrorMassageForInvalidOTP(String errorMessage) {
        ReportManager = new ReportManager(driver);
        try {
            boolean flag = driver.getDriver().findElement(ErrorMessageForInvalid).isDisplayed();

            if(flag){
                String actualErrorMessage=driver.element().getText(ErrorMessageForInvalid).trim();
                if(actualErrorMessage.equalsIgnoreCase(errorMessage)){
                    BaseTest.executionStatus="Success";
                    ReportManager.LogResult("micPass", "Validate Error Message for invalid OTP", "verify Successfully");
                }else {

                    ReportManager.LogResult("micFail", "Validate Error Message for invalid OTP", "Not verified Successfully");
                }
            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Validate Error Message for invalid OTP", "Not verified Successfully");

        }
        return this;
    }




}
