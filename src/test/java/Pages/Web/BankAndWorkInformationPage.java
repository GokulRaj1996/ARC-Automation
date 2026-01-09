package Pages.Web;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;

public class BankAndWorkInformationPage extends OpenAccountPage{

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public BankAndWorkInformationPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By occupationDetails = By.id("occupation-details-select");
    private final By jobTitle = By.id("job-title-select");
    private final By durationOfEmployment = By.id("duration-of-employment-select");
    private final By entityInput = By.id("entity-name-input");
    private final By mobileInput = By.id("entity-phone-number-input");

    private final By nextBtn = By.id("next-step-button");

    private final By bankAcNumber = By.id("enter-bank-iban-input");

    public BankAndWorkInformationPage enterBankAcNumber(String acno){
        String value = driver.getDriver().findElement(bankAcNumber).getAttribute("value");
        if(value == null  || value.trim().isEmpty()){
            driver.element().typeAppend(bankAcNumber,acno);
            ReportManager.LogResult("micPass", "Account Number Entered", "Enter Successfully");
        }else {
            ReportManager.LogResult("micPass", "Account Number Present ", "Account no presnet Successfully "+value);
        }

        return this;
    }


    public BankAndWorkInformationPage clickProceedBtn(){
        webClick(nextBtn);
        ReportManager.LogResult("micPass", "Click Proceed", "Click Successfully");
        return this;
    }

    public BankAndWorkInformationPage enterEntityValue(String entity){
        driver.element().typeAppend(entityInput,entity);
        ReportManager.LogResult("micPass", "Entity typed", "Typed Successfully");
        return this;
    }
    public  BankAndWorkInformationPage selectOccupationDetails(){
        webClick(occupationDetails);
        webClick(By.xpath("//*[contains(text(),'Employee')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the occupation details.", "Selection Successfully");
        return this;
    }

    public BankAndWorkInformationPage selectJobTitle(){
        webClick(jobTitle);
        webClick(By.xpath("//*[contains(text(),'Consultant')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the job title.", "Selection Successfully");
        return this;
    }

    public BankAndWorkInformationPage selectDurationOfEmplyment(){
        webClick(durationOfEmployment);
        webClick(By.xpath("//*[contains(text(),'Less than one year')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the duration of Employement .", "Selection Successfully");
        return this;
    }

    public BankAndWorkInformationPage setEntityName(String Name){
        webClick(entityInput);
        driver.element().typeAppend(entityInput,Name);
        ReportManager.LogResult("micPass", "Name Entered", "Enter Successfully");

        return this;
    }
    public BankAndWorkInformationPage phoneNumberInput(String phNo){
        driver.element().typeAppend(mobileInput,phNo);
        ReportManager.LogResult("micPass", "Phone Number Entered", "Enter Successfully");

        return this;
    }


}
