package Pages.Web;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
public class FinancialInformationPage extends OpenAccountPage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public FinancialInformationPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By nextBtn = By.id("next-step-button");

    private final By appxAnnualIncome = By.id("approximate-annual-income-select");
    private final By appxNetWealth = By.id("net-wealth-select");
    private final By sourceIncome = By.id("income-source-select");
    private final By confirmBtn = By.xpath("//div[contains(text(),'Confirm')]/..");

    public  FinancialInformationPage setAnnualIncome(){
        validateElement(appxAnnualIncome, "Approximate Annual Income");
        webClick(appxAnnualIncome);

        sleep(2);
        webClick(By.xpath("(//*[contains(text(),'100,001 - 300,000 SAR')])[1]/.."));
        Report.ReportManager.LogResult("micPass", "Select the annual income.", "Selection Successfully");
        return this;
    }

    public  FinancialInformationPage setNetWealth(){
        webClick(appxNetWealth);
        webClick(By.xpath("(//*[contains(text(),'100,001 - 300,000 SAR')])[2]/.."));
        //   webClick(By.xpath("//*[contains(text(),'Employee')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the net wealth.", "Selection Successfully");
        return this;
    }

    public  FinancialInformationPage setSourceOfIncome(){
        webClick(sourceIncome);
           webClick(By.xpath("//*[contains(text(),'Salary')]/.."));
        Report.ReportManager.LogResult("micPass", "Select the source of income.", "Selection Successfully");
        return this;
    }
    public FinancialInformationPage clickProceedBtn(){
        webClick(nextBtn);
        ReportManager.LogResult("micPass", "Click Proceed", "Click Successfully");
        return this;
    }

    public FinancialInformationPage clickConfirm(){
        webClick(confirmBtn);
        ReportManager.LogResult("micPass", "Click Confirm", "Click Successfully");
        sleep(5);
        try{
            WebElement element = driver.getDriver().findElement(By.xpath("//p[contains(text(),'Your KYC has been updated successfully')]"));

                ReportManager.LogResult("micPass", "KYC completed", "KYC Successfully");

        }catch(org.openqa.selenium.NoSuchElementException e){
            clickProceedBtn();
            clickConfirm();
            WebElement element = driver.getDriver().findElement(By.xpath("//p[contains(text(),'Your KYC has been updated successfully')]"));

            if(driver.element().isElementDisplayed(By.xpath("//p[contains(text(),'Your KYC has been updated successfully')]"))){
                ReportManager.LogResult("micPass", "KYC completed", "KYC Successfully");
            }else{
                ReportManager.LogResult("micFail", "KYC failed", "KYC failed");

            }
        }
        return this;
    }

    public FinancialInformationPage validateMinorUser() {
        try {
            WebElement element = driver.getDriver().findElement(By.xpath("//p[contains(text(),'We have identified that you are a minor user. You need to enter your guardian information to continue the registration.')]"));
            if (element.isDisplayed()) {
                ReportManager.LogResult("micPass", "validateMinorUser completed", "validateMinorUser Successfully");
            } else {
                ReportManager.LogResult("micFail", "validateMinorUser failed", "validateMinorUser failed");
            }
        } catch (org.openqa.selenium.NoSuchElementException e) {
            ReportManager.LogResult("micFail", "validateMinorUser failed", "validateMinorUser failed");
        }
        return this;
    }

    public FinancialInformationPage clickOnConfirmButton() {
        webClick(confirmBtn);
        ReportManager.LogResult("micPass", "Click Confirm Button", "Confirm Button Clicked Successfully");
        return this;
    }
}
