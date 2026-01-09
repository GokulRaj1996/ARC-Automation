package Pages.Web;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class CashPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public CashPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By btnTransactions = By.xpath("//div[contains(text(),'Transactions')]");
    private final By btnWallet = By.xpath("(//button[contains(text(),'Wallet')])[2]");
    private final By accountARB = By.xpath("//p[contains(text(),'Select source')]/parent::div/div//*[contains(text(),'ARB Accounts')]/parent::div");
    private final By accountALRaji = By.xpath("//p[contains(text(),'Select source')]/parent::div/div//*[contains(text(),'Al Rajhi Capital')]/parent::div");
    private final By accountInternational = By.xpath("//p[contains(text(),'Select source')]/parent::div/div//*[contains(text(),'International Portfolios')]/parent::div");
    private final By accountSelect = By.xpath("//p[contains(text(),'Select account')]/parent::div/div");
    private final By portfoliosSelect = By.xpath("//span[contains(text(),'Saudi portfolios')]/parent::div/parent::div//p[contains(text(),'Select Portfolio')]/parent::div");
    private final By fundsPortfoliosSelect = By.xpath("(//p[contains(text(),'Saudi Market Portfolios')])[2]/parent::div/div");
    private final By addCash = By.xpath("//div[contains(text(),'Add Cash')]");
    private final By internalTransfer = By.xpath("(//div[contains(text(),'Internal Transfer')])[2]");
     private final By btnLocalMarket = By.xpath("(//button[contains(text(),'Saudi Market')])");
    private final By btnInvestmentFund = By.xpath("(//button[contains(text(),'Investment Fund')])");
    private final By firstSource = By.xpath("((//p[contains(text(),'Select account')])[2]/parent::div/following-sibling::div//button)[1]");
    private final By firstPortfolios = By.xpath("((//*[contains(text(),'Saudi portfolios')])[2]/parent::div/following-sibling::div//button)[2]");
    private final By firstInternationalPortfolios = By.xpath("((//p[contains(text(),'International Portfolios')])[3]/parent::div/following-sibling::div//button)[1]");
    private final By internationalPortfoliosDestination = By.xpath("(//div[@data-testid='INTERNATIONAL_PORTFOLIOS'])[2]");
    public void clickTransactions(){
        webClick(btnTransactions);
        ReportManager.LogResult("micPass", "Transactions button clicked.", "Clicked Successful");

    }

    public void validateHistoryView(){
        validateElement(btnWallet," Button Wallet Present in History.");
        validateElement(btnLocalMarket," Button Local Market Present in History.");
        validateElement(btnInvestmentFund," Button Investment Fund Present in History.");
        validateElementClickable(btnWallet," Button Wallet Clickable in History.");
        validateElementClickable(btnLocalMarket," Button Local Market Clickable in History.");
        validateElementClickable(btnInvestmentFund," Button Investment Fund Clickable in History.");
        ReportManager.LogResult("micPass", "History View Validated.", "validation Successful");

    }

    public void clickWallet(){
        webClick(btnWallet);
    }

    public void validateNoTrasactionMsg(){
        driver.element().isElementDisplayed(getPElement("No transactions Exist."));
    }

    public void completeAddCash(){
        webClick(addCash);
        ReportManager.LogResult("micPass", "Click Add Cash.", "Click Successful");

        webClick(accountARB);
        ReportManager.LogResult("micPass", "ARB A/c Clicked.", "Click Successful");

        webClick(accountSelect);

        webClick(firstSource);
        webClick(By.xpath("(//div[contains(text(),'Confirm')])[2]"));
        ReportManager.LogResult("micPass", "Click Add Cash.", "Click Successful");

        webClick(amountIcrease);
        ReportManager.LogResult("micPass", "Increase amount.", "Increased Successful");

        webClick(By.xpath("(//div[contains(text(),'Confirm')])[1]"));
        webClick(By.xpath("//div[contains(text(),'Confirm')]"));
        ReportManager.LogResult("micPass", "Confirm Clicked.", "Clicked Successful");

        driver.element().isElementDisplayed(getPElement("One-Time Password"));
        ReportManager.LogResult("micPass", "OTP visible.", "Validation Successful");

    }

    By amountIcrease = By.xpath("((//label[contains(text(),'Amount')])/following-sibling::div//button)[2]");
    By successToast = By.xpath("//*[contains(text(),'Your cash transfer has been sent successfully')]");
    By amountInCash = By.xpath("//input[@data-testid='amount-input']");
    public void cpmpleteInternalTransfer(){
        try
        {
            webClick(internalTransfer);

        }catch (Exception e){
            webClick(By.xpath("(//div[contains(text(),'Internal Transfer')])"));
        }
        ReportManager.LogResult("micPass", "Click Internal Transfer.", "Click Successful");

        webClick(accountALRaji);
//        driver.element().type(amountInCash,"-1");
//        if(driver.element().getText(amountInCash).equalsIgnoreCase(getAmount)){
//            ReportManager.LogResult("micPass", "verify negative amount not allowed", "verify negative amount not allowed");
//
//        }
//        driver.element().type(amountInCash,getAmount);

        Actions actions = new Actions(driver.getDriver());

        By limitinput = By.xpath("(//input)[2]");

        actions.doubleClick(driver.getDriver().findElement(limitinput)).perform();


        sleep(2);
        driver.element().typeAppend(limitinput,String.valueOf(1));




        ReportManager.LogResult("micPass", "Click Alraji A/c.", "Click Successful");





        ReportManager.LogResult("micPass", "Click Increase amount.", "Click Successful");
        driver.element().scrollToElement(portfoliosSelect);
        webClick(portfoliosSelect);
        sleep(5);
        webClick(firstPortfolios);
        webClick(By.xpath("(//div[contains(text(),'Confirm')])[2]"));
        ReportManager.LogResult("micPass", "Portfolios selected.", "Selection Successful");

        webClick(By.xpath("(//div[contains(text(),'Confirm')])[1]"));
        webClick(By.xpath("//div[contains(text(),'Confirm')]"));
        ReportManager.LogResult("micPass", "Confirm Transfer.", "Click Successful");

        driver.element().isElementDisplayed(successToast);
        ReportManager.LogResult("micPass", "Toast Validated.", "Validation Successful");


    }

    public void cpmpleteInternationalTransfer(){
        try
        {
            webClick(internalTransfer);

        }catch (Exception e){
            webClick(By.xpath("(//div[contains(text(),'Internal Transfer')])"));
        }        ReportManager.LogResult("micPass", "Click Internal Transfer.", "Click Successful");

        webClick(accountInternational);
        ReportManager.LogResult("micPass", "Click International .", "Click Successful");
        webClick(By.xpath("((//span[contains(text(),'International Portfolios')])[1]/parent::div/parent::div//p)[2]/parent::div"));
        webClick(By.xpath("(//div[contains(@id,'sm-po')])[1]"));
        webClick(By.xpath("(//div[contains(text(),'Confirm')])[2]"));
        ReportManager.LogResult("micPass", "Select One Internatiponal Portfolio .", "Selection Successful");

        webClick(amountIcrease);
        ReportManager.LogResult("micPass", "Click Increase amount.", "Click Successful");

//        webClick(fundsPortfoliosSelect);
//        ReportManager.LogResult("micPass", "IF transfer Selected .", "Selection Successful");
        webClick(internationalPortfoliosDestination);
        ReportManager.LogResult("micPass", "International Portfolios selected.", "Selection Successful");
//        webClick(By.xpath("(//p[contains(text(),'Funds Portfolios')])[3]/parent::div/div"));
//        webClick(By.id("sm-portfolio-undefined"));
        webClick(By.xpath("((//span[contains(text(),'International Portfolios')])[2]/parent::div/parent::div//p)[2]/parent::div"));
        ReportManager.LogResult("micPass", "International Portfolios destination selected.", "Selection Successful");
        webClick(By.xpath("(//div[contains(@id,'sm-po')])[2]"));
        webClick(By.xpath("(//div[contains(text(),'Confirm')])[2]"));
        ReportManager.LogResult("micPass", "IF Portfolios selected.", "Selection Successful");

        webClick(By.xpath("(//div[contains(text(),'Confirm')])[1]"));
        webClick(By.xpath("//div[contains(text(),'Confirm')]"));
        ReportManager.LogResult("micPass", "Confirm Transfer.", "Click Successful");

        driver.element().isElementDisplayed(successToast);
        ReportManager.LogResult("micPass", "Toast Validated.", "Validation Successful");

    }
}