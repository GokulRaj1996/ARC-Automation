package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SettingsPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public SettingsPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By subscriptionsButtton = By.xpath("//span[contains(text(), 'Subscriptions')]");
    private final By portfolioPreferenceButtton = By.xpath("//*[text()='Portfolio Preference']/parent::a");
    private final By securityButtton = By.xpath("//*[text()='Security']/parent::a");
    private final By productPreferenceButtton = By.xpath("//*[text()='Product Preferences']/parent::a");
    private final By portfolioNameAmountToggleButton = By.xpath("//*[contains(@aria-label,'Amount')]/preceding-sibling::p[text()]/../following-sibling::div/button[@role='switch']");
    private final By relationShipManager= By.xpath("//p[text()='Relationship Manager']");
    private final By kyc= By.xpath("//div[text()='KYC']");
    private final By phnErrorMessage= By.xpath("//*[text()='Please enter a valid mobile number']");
    private final By phoneNumberEdit= By.xpath("//*[@id='personal-information-phone-input']");
    private final By invalidOTPErrorMessage= By.xpath("//*[text()='JWT validation failed']");
    private final By confirm= By.xpath("//*[text()='Confirm']");
    private final By OTP= By.xpath("//input[@autocomplete='one-time-code']");

    @Step("Click LogOut")
    public void clickSubscriptionsSetting(){
        verifyElement(subscriptionsButtton);;
        webClick(subscriptionsButtton);
        ReportManager.LogResult("micPass", "Click on subscriptionsButtton", "Subscriptions Setting Buttton Clicked Sucessfully");
    }


    public void clickPortfolioPreferenceButton(){
        verifyElement(portfolioPreferenceButtton);;
        webClick(portfolioPreferenceButtton);
        ReportManager.LogResult("micPass", "Click on portfolioPreferenceButtton", "portfolioPreferenceButtton Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
    }

    public void clickSecurityButton(){
        verifyElement(securityButtton);;
        webClick(securityButtton);
        ReportManager.LogResult("micPass", "Click on securityButtton", "securityButtton Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
    }

    @Step("clickProductPreferencesButton")
    public void clickProductPreferencesButton() {
        verifyElement(productPreferenceButtton);;
        webClick(productPreferenceButtton);
        ReportManager.LogResult("micPass", "Click on productPreferenceButtton", "productPreferenceButtton Clicked Sucessfully");
    }


    public void verifyPortfolioNameAmountToggleButton(){

        if(driver.getDriver().findElements(portfolioNameAmountToggleButton).size()>=1){
            ReportManager.LogResult("micPass", "verifyPortfolioNameAmountToggleButton", "verify Sucessfully");
            BaseTest.executionStatus = "Success";
        }
        }

    public void verifyDisableAndEnablePortfolio(){
        verifyElement(portfolioNameAmountToggleButton);;
        if(driver.element().isElementDisplayed(portfolioNameAmountToggleButton)){
            ReportManager.LogResult("micPass", "verifyPortfolioNameAmountToggleButton", "verify Sucessfully");
            BaseTest.executionStatus = "Success";
        }
    }

    public void verifySettingsMenu(String menuName){
         By settingsMenuNames = By.xpath("//*[text()='"+menuName+"']/parent::a");
        if(driver.element().isElementDisplayed(settingsMenuNames)){
            ReportManager.LogResult("micPass", "verifySettingsMenu-"+menuName, "verify Sucessfully");
            BaseTest.executionStatus = "Success";
        }

    }
    public void verifyEditInPersonalInformation(String labelName){
        By editInPersonalInformation= By.xpath("//div[text()='"+labelName+"']/../following-sibling::button[text()='Edit']");

        if(driver.element().isElementDisplayed(editInPersonalInformation)){
            ReportManager.LogResult("micPass", "verifyEditInPersonalInformation-"+labelName, "verify Sucessfully");
            BaseTest.executionStatus = "Success";
        }

    }

    public void verifySettingsPageDetails(){
        verifySettingsMenu("Personal Information");
        verifySettingsMenu("Security");
        verifySettingsMenu("Product Preferences");
        verifySettingsMenu("Portfolio Preference");
        verifyEditInPersonalInformation("Email");
        verifyEditInPersonalInformation("Phone Number");

       if(driver.element().isElementDisplayed(kyc)){
           ReportManager.LogResult("micPass", "verifyrelationShipManager", "verify Sucessfully");
           BaseTest.executionStatus = "Success";
       }
         }

         public void verifyPhoneNumberErrorMessage(String labelName){
             By editInPersonalInformation= By.xpath("//div[text()='"+labelName+"']/../following-sibling::button[text()='Edit']");
webClick(editInPersonalInformation);

driver.element().type(phoneNumberEdit,"4589279223840328402");
validateElement(phnErrorMessage,"phone error message");
         }
    public void verifyInvalidOTPOnPhoneNumber(String labelName){
        By editInPersonalInformation= By.xpath("//div[text()='"+labelName+"']/../following-sibling::button[text()='Edit']");
        webClick(editInPersonalInformation);
        webClick(confirm);
        webClick(OTP);
        driver.element().type(OTP,"1234");
        validateElement(invalidOTPErrorMessage,"Invalid otp error message");


    }





}
