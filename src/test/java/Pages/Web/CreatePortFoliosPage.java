package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CreatePortFoliosPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public CreatePortFoliosPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By newPortFoliosPopup = By.xpath("//p[contains(text(),'Create Portfolio')]");
    private final By saudiMarket = By.id("saudi_market-create-portfolio-btn");
    private final By investMentFunds = By.id("investment_funds-create-portfolio-btn");
    private final By virtualIban = By.id("sm-virtual-iban-input");
    private final By portofolioTitle = By.id("if-create-portfolio-title-input");
  //  private final By cancelCreatePortfolio = By.id("sm-cancel-create-portfolio-button");
  //  private final By confirmNewPorfolio = By.id("sm-save-portfolio-button");

    private final By cancelCreatePortfolioIF = By.id("if-cancel-create-portfolio-button");
    private final By confirmNewPorfolioIF = By.id("if-save-portfolio-button");

    @Step("Validate CreatePortfolios Popup InvestmentFund")
    public void validateCreatePortfolioPopupIF(){
        validateElement(newPortFoliosPopup," New portFolios Creation Title InvestmentFund -");

        validateElement(investMentFunds," Investment Funds -");
        validateElement(cancelCreatePortfolioIF,"Cancel Create portfolio Investment Funds -");
        validateElement(confirmNewPorfolioIF,"Confirm Create portfolio Investment Funds -");
        ReportManager.LogResult("micPass", "Create Portfoilo Popup validation.", "Validation Successful.");

    }

    @Step("Validate CreatePortfolios Popup")
    public void validateCreatePortfolioPopup(){
        validateElement(newPortFoliosPopup," New portFolios Creation Title -");
        validateElement(saudiMarket," Saudi market Button -");
        validateElement(investMentFunds," Investment Funds -");
    }

    @Step("Validate SaudiMarket is Default Selected")
    public void validateSaudiIsDefaultSelected(){
        validateElementClickable(saudiMarket," Saudi market Button -");
        webClick(saudiMarket);
        if(driver.element().isElementDisplayed(virtualIban)){
            ReportManager.LogResult("micPass", "Saudi market Is selected", "Saudi market Is selected on webpage");

        }else{
            ReportManager.LogResult("micPass", "Saudi market Is not selected", "Saudi market Is not selected on webpage");
        }
    }

    @Step("Validate SaudiMarket is Default Selected")
    public void selectInvestMentFunds(){
        validateElementClickable(investMentFunds," Saudi market Button -");
        webClick(investMentFunds);
        if(driver.element().isElementDisplayed(portofolioTitle)){
            ReportManager.LogResult("micPass", "InvestMentFunds Is selected", "InvestMentFunds Is selected on webpage");
            BaseTest.executionStatus ="Success";
        }else{
            ReportManager.LogResult("micPass", "InvestMentFunds Is not selected", "InvestMentFunds Is not selected on webpage");
        }
    }



}
