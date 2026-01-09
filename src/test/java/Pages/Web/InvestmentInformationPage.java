package Pages.Web;
import com.shaft.driver.SHAFT;
import io.cucumber.java.sl.In;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;

public class InvestmentInformationPage extends OpenAccountPage{

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public InvestmentInformationPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By nextBtn = By.id("next-step-button");
    private final By oneToFiveYears = By.xpath("//div[contains(text(),'1 year - 5 years')]");
    private final By loanInvestRatio = By.id("investment-info-loan-ratio-select");
    private final By marginTransaction = By.id("investment-info-margin-transactions-select");
    private final By profCertificateYesTab = By.id("(//div[contains(text(),'Yes')])[1]");
    private final By securityTranscationYesTab = By.id("(//div[contains(text(),'Yes')])[2]");
    private final By investmentKnowledge = By.id("investment-info-knowledge-select-select");
    private final By appetiteRisk = By.id("investment-info-risk-tolerance-select-select");
    private final By generalInvestmentGoals = By.id("investment-info-goals-select-select");
    private final By preferredInvestmentAssets  = By.id("investment-info-preferred-assets-select-select");
    private final By expectedCashOut = By.id("investment-info-preferred-assets-select-select");
    private final By confirmBtn = By.xpath("(//*[contains(text(),'Confirm')]/..)[2]");
    private final By investmentInformation = By.xpath("//p[text()='Investment Information']");


    public  InvestmentInformationPage selectLoanInvestRatio(){
        webClick(loanInvestRatio);
        webClick(By.xpath("//*[contains(text(),'0%')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the the loan invest ration.", "Selection Successfully");
        return this;
    }

    public  InvestmentInformationPage selectMarginTransaction(){
        webClick(marginTransaction);
        webClick(By.xpath("(//*[contains(text(),'0')]/..)[5]"));
        Report.ReportManager.LogResult("micPass", "Select the the margin of transaction.", "Selection Successfully");
        return this;
    }

    public  InvestmentInformationPage selectProfessionalCertificate(){
        webClick(profCertificateYesTab);
        Report.ReportManager.LogResult("micPass", "Select the yes.", "Selection Successfully");
        return this;
    }

    public  InvestmentInformationPage selectSecurityTransaction(){
        webClick(securityTranscationYesTab);
        Report.ReportManager.LogResult("micPass", "Select the yes.", "Selection Successfully");
        return this;
    }

    public InvestmentInformationPage clickProceedBtn(){
        webClick(nextBtn);
        ReportManager.LogResult("micPass", "Click Proceed", "Click Successfully");
        return this;
    }

    public  InvestmentInformationPage selectInvestKnowledge(){
        webClick(investmentKnowledge);
        webClick(By.xpath("//*[contains(text(),'Extensive')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the knowledge and experience in investment.", "Selection Successfully");
        return this;
    }
    public  InvestmentInformationPage selectAppetiteRisk(){
        webClick(appetiteRisk);
        webClick(By.xpath("//*[contains(text(),'High')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the customer appetite risk.", "Selection Successfully");
        return this;
    }

    public  InvestmentInformationPage selectInvestmentGoals(){
        webClick(generalInvestmentGoals);
        webClick(By.xpath("//*[contains(text(),'Growth of capital')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the general invetsment goal.", "Selection Successfully");
        return this;
    }

    public  InvestmentInformationPage selectInvestmentAsset(){
        webClick(preferredInvestmentAssets);
        webClick(By.xpath("//*[contains(text(),'United Arab Emirates Dirham (AED)')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the preferred invetsment asset.", "Selection Successfully");
        return this;
    }

    public  InvestmentInformationPage selectExpectedCashOut(){
        webClick(expectedCashOut);
        webClick(By.xpath("//*[contains(text(),'Short term (less than 1 year)')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the expected cash out.", "Selection Successfully");
        return this;
    }

    public  InvestmentInformationPage clickOnConfirm(){
        webClick(confirmBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm.", "clicked Successfully");
        return this;
    }
    public InvestmentInformationPage validateInvestmentInformationPage() {
        try {
            validateElement(investmentInformation, "Investment Information");
            ReportManager.LogResult("micPass", "Investment Information Page is displayed", "Page is displayed successfully");
        } catch (NoSuchElementException e) {
            ReportManager.LogResult("micFail", "Investment Information Page is not displayed", "Page is not displayed");
        }
        return this;
    }

    public InvestmentInformationPage clickOnEditForSection(String sectionName) {
        try {
            By editButton = By.xpath("//p[text()='"+sectionName+"']/../following-sibling::div/button");
            validateElement(editButton, "Edit Personal Information Button");
            webClick(editButton);
            ReportManager.LogResult("micPass", "Edit Button is clicked", "Button clicked successfully");
        } catch (NoSuchElementException e) {
            ReportManager.LogResult("micFail", "Edit Button is not displayed", "Button not displayed");
        }
        return this;
    }

    public InvestmentInformationPage validateUpdatedData(String fieldName,String updatedValue){
        try {
            By fieldLocator = By.xpath("//div[text()='"+fieldName+"']/following-sibling::div");
            String actualValue = driver.element().getText(fieldLocator);
            if(actualValue.equals(updatedValue)){
                ReportManager.LogResult("micPass", "Updated value for "+fieldName+" is correct: "+actualValue, "Validation successful");
            } else {
                ReportManager.LogResult("micFail", "Updated value for "+fieldName+" is incorrect. Expected: "+updatedValue+", Actual: "+actualValue, "Validation failed");
            }
        } catch (NoSuchElementException e) {
            ReportManager.LogResult("micFail", "Field "+fieldName+" not found", "Validation failed");
        }
        return this;
    }

    //p[text()='Personal Information']/../following-sibling::div/button=====edit personal button
//Algeria= country of birth
    //Intermediate= education level
    //10 proceed buttons
    //get text for //div[text()='Country of Birth']/following-sibling::div ==== Algeria
      //div[text()='Education Level']/following-sibling::div=====Intermediate




}
