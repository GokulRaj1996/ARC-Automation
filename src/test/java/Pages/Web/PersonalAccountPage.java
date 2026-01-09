package Pages.Web;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class PersonalAccountPage extends OpenAccountPage{

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public PersonalAccountPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By email = By.id("email-input");
    private final By dependents = By.id("number-of-dependents-input");
    private final By maritalStatus = By.id("marital-status-select");
    private final By birthCountryEditBtn = By.id("country-of-birth-edit-button");
    private final By occupationDetails = By.id("occupation-details-select");
    private final By EducationEditBtn = By.id("education-level-edit-button");
    private final By birthCountrySelection = By.id("country-of-birth-select");
    private final By educationLevelSelection = By.id("education-level-select");
    private final By nextBtn = By.id("next-step-button");
    private final By viewMoreBtn = By.id("view-more-button");
    private final By viewMoreBtnMinor = By.xpath("//button[text()='View More']");
    private final By searchInput = By.xpath("//input[contains(@placeholder,'Search')]");


    public PersonalAccountPage setBirthCountrySelectionAsARB(){
        webClick(birthCountryEditBtn);
        webClick(birthCountrySelection);
        webClick(By.xpath("//p[contains(text(),'Saudi Arabia')]/.."));
        Report.ReportManager.LogResult("micPass", "Select Birth Country.", "Selection Successfully");
        return this;
    }
    public PersonalAccountPage setBirthCountrySelectionAsARB(String countryName){
        webClick(birthCountryEditBtn);
        webClick(birthCountrySelection);
        webClick(searchInput);
        driver.element().type(searchInput, countryName);
        sleep(3);
        webClick(By.xpath("//p[text()='"+countryName+"']/.."));
        Report.ReportManager.LogResult("micPass", "Select Birth Country.", "Selection Successfully");
        return this;
    }

    public PersonalAccountPage setEducationLevel(){
        webClick(EducationEditBtn);
        webClick(educationLevelSelection);
        webClick(By.xpath("//p[contains(text(),'Diploma')]/.."));
        Report.ReportManager.LogResult("micPass", "Select Birth Country.", "Selection Successfully");
        return this;
    }

    public PersonalAccountPage setEducationLevel(String educationLevel){
        webClick(EducationEditBtn);
        webClick(educationLevelSelection);
        webClick(By.xpath("//p[contains(text(),'"+educationLevel+"')]/.."));
        Report.ReportManager.LogResult("micPass", "setEducationLevel", "Selection Successfully");
        return this;
    }
    public PersonalAccountPage clickViewMoreBtn(){
        webClick(viewMoreBtn);
        ReportManager.LogResult("micPass", "Click view More Btn", "Click Successfully");
        return this;
    }

    public PersonalAccountPage clickViewMoreBtnMinor(){
        webClick(viewMoreBtnMinor);
        ReportManager.LogResult("micPass", "Click view More Btn Minor", "Click Successfully");
        return this;
    }
    public PersonalAccountPage sleepWait(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public PersonalAccountPage clickProceedBtn(){
        webClick(nextBtn);
        ReportManager.LogResult("micPass", "Click Proceed", "Click Successfully");
        return this;
    }

    public PersonalAccountPage enterEmailId(String emailId){
        driver.element().typeAppend(email,emailId);
        ReportManager.LogResult("micPass", "Enter Email Id", "Enter Successfully");
        return this;
    }

    public PersonalAccountPage addDependent(int dependentCount){

        WebDriver webDriver = driver.getDriver();

        Actions actions = new Actions(webDriver);
        actions.doubleClick(webDriver.findElement(dependents)).perform();
        sleep(2);
        driver.element().typeAppend(dependents,String.valueOf(dependentCount));

        ReportManager.LogResult("micPass", "Enter Dependent", "Enter Successfully");
        return this;
    }

    public PersonalAccountPage selectMarriedStatus(){

        webClick(maritalStatus);
        sleep(1);

        webClick(By.xpath("//*[contains(text(),'Married')]/.."));
        ReportManager.LogResult("micPass", "Select Marital Status", "Selection Successfully");
        return this;
    }
    private final By mailingEditBtn = By.id("mailing-details-edit-button");
    private final By cityCodeInput = By.id("city-code-input");

    public PersonalAccountPage editMailingDetailsView(){
        webClick(mailingEditBtn);
        ReportManager.LogResult("micPass", "Mailing Click Edit clicked", "Click Successfully");
        return this;
    }

    public PersonalAccountPage enterCityCode(String cityCode){
        driver.element().click(cityCodeInput);
        driver.element().clear(cityCodeInput);
        driver.element().type(cityCodeInput, cityCode);
        ReportManager.LogResult("micPass", "Birth City Entered", "Enter Successfully");

        return this;
    }

    public PersonalAccountPage mailingDetailsView(){
        validateElement(mailingEditBtn, "Mailing Edit Button");

        return this;
    }

    private final By birthCityInput = By.id("birth-city-input");
    private final By passportInput = By.id("enter-passport-Number-input");
    private final By phoneNumberInput = By.id("phone-number-input");
    private final By editNationality = By.xpath("(//div[contains(text(),'Add Another Nationality or Tax Jurisdiction (FATCA)')]/..//button[1])[2]");

    public PersonalAccountPage editNationalityDetails(){
        webClick(editNationality);
        ReportManager.LogResult("micPass", "Edit Nationality details", "click Successfully");
        return this;
    }

    public PersonalAccountPage enterBirthCity(String birthCity){
        driver.element().typeAppend(birthCityInput,birthCity);
        ReportManager.LogResult("micPass", "Birth City Entered", "Enter Successfully");

        return this;
    }

    public PersonalAccountPage enterPassportNo(String passPort){
        driver.element().typeAppend(passportInput,passPort);
        ReportManager.LogResult("micPass", "Birth City Entered", "Enter Successfully");

        return this;
    }


    public PersonalAccountPage phoneNumberInput(String phNo){
        driver.element().typeAppend(phoneNumberInput,phNo);
        ReportManager.LogResult("micPass", "Phone Number Entered", "Enter Successfully");

        return this;
    }

    public PersonalAccountPage verifyBankingAccountDetails(){

        By xpath = By.xpath("//p[text()='Bank Account Information']");
        if(driver.getDriver().findElements(xpath).size() > 0){
            ReportManager.LogResult("micPass", "Bank Account Information is displayed", "Bank Account Information is displayed");
        } else {
            ReportManager.LogResult("micFail", "Bank Account Information is not displayed", "Bank Account Information is not displayed");
        }

        return this;
    }

    public PersonalAccountPage setWorkDeails(){
        webClick(occupationDetails);
        webClick(By.xpath("//p[contains(text(),'Other')]/.."));
        Report.ReportManager.LogResult("micPass", "Select Birth Country.", "Selection Successfully");
        return this;
    }

    public PersonalAccountPage clickEditMinor(String fieldName){
//       By by = By.xpath("//p[text()='City of Birth']/../../../following-sibling::div/button");
       By by = By.xpath("//p[text()='"+fieldName+"']/../../../following-sibling::div/button");
         if(driver.getDriver().findElements(by).size() > 0){
              webClick(by);
              ReportManager.LogResult("micPass", "Edit Minor", "Edit Successfully");
         } else {
              ReportManager.LogResult("micFail", "Edit Minor", "Edit Failed");
         }
        return this;
    }
    public PersonalAccountPage clickEditMinorAndSelectValue(String fieldName, String value){
        clickEditMinor(fieldName);
        webClick(By.xpath("//p[text()='"+fieldName+"']/../following-sibling::button"));
        By selectValue = By.xpath("//p[contains(text(),'"+value+"')]/..");
        if(driver.getDriver().findElements(selectValue).size() > 0){
            webClick(selectValue);
            ReportManager.LogResult("micPass", "Select Value for "+fieldName, "Selection Successfully");
        } else {
            ReportManager.LogResult("micFail", "Select Value for "+fieldName, "Selection Failed");
        }
        return this;
    }


}
