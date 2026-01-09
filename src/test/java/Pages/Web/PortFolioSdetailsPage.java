package Pages.Web;

import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PortFolioSdetailsPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public PortFolioSdetailsPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By smPortfoliosValue = By.xpath("//p[contains(text(),'Saudi Portfolios Value')]");
    private final By smPortfoliosMarketValue = By.xpath("(//p[contains(text(),'Market Value')])[2]");
    private final By allHoldingValueInPill = By.xpath("(//div[@id='sm-all_portfolios-portfolio-pill-button']//p/span)[1]");
    private final By firstPortFolioHoldingValueInPill = By.xpath("((//div[contains(@id,'portfolio-pill-button')])[2]//p/span)[1]");
    private final By firstPortFolioPill = By.xpath("(//div[contains(@id,'portfolio-pill-button')])[2]");
//    private final By allHoldingDifferenceValueInPill = By.xpath("(//div[@id='sm-all_portfolios-portfolio-pill-button']//p)[3]");
//    private final By firstPortFolioDifferenceValueInPill = By.xpath("((//div[contains(@id,'portfolio-pill-button')])[2]//p)[1]");
    private final By allHoldingValueInConsolidationView = By.xpath("(//p[contains(text(),'Saudi Portfolios Value')]/following-sibling::p/span)[1]");
    private final By allHoldingDifferenceValueInConsolidationView = By.xpath("((//p[contains(text(),'Market Value')])[2]/following-sibling::div//p)[2]");

    private final By amAllFunds = By.xpath("//button[contains(text(),'All Funds')]");
    private final By amInvestmentFund = By.xpath("//button[contains(text(),'Investment Funds')]");
    private final By amSavingFunds = By.xpath("//button[contains(text(),'Saving Funds')]");
    private final By amSmartInvestment = By.xpath("//button[contains(text(),'Smart Investment')]");
    private final By amEndowment = By.xpath("//button[contains(text(),'Endowment')]");


    @Step("AM AllHoldingDetails")
    public void validateAMAllHoldingDetails(){
        validateElement(amAllFunds," AM All Funds -");
        validateElement(amInvestmentFund," AM Investment Funds -");
        validateElement(amSavingFunds,"  AM Saving Funds-");
        validateElement(amSmartInvestment," AM Smart Investment -");
        validateElement(amEndowment," AM Endowment -");
    }
    public void clickFirstPortFolio(){
        webClick(firstPortFolioPill);
        ReportManager.LogResult("micPass", "Click FirstPortFolio.", "Click Successful");

    }
    @Step("SaudiMarketAllHoldingDetails")
    public void validateSaudiMarketAllHoldingDetails(){
        validateElement(smPortfoliosValue," SaudiMarket All Holding Title -");
        validateElement(smPortfoliosMarketValue," SaudiMarket MarketValue Title  -");
        validateElementText(
                driver.element().getText(allHoldingValueInPill),
                driver.element().getText(allHoldingValueInConsolidationView),
                "All Holding value Match in consolidation view."
        );
        ReportManager.LogResult("micPass", "Saudi Market All Holding Details validated.", "Validation Successful");

    }

    @Step("SaudiMarketFirst PortFolioHoldingDetails")
    public void validateSaudiMarketFirstPortfolioHoldingDetails(){
        validateElement(smPortfoliosValue," SaudiMarket First PortFolio Holding Title -");
        validateElement(smPortfoliosMarketValue," SaudiMarket First PortFolio MarketValue Title  -");
        validateElementText(
                driver.element().getText(firstPortFolioHoldingValueInPill),
                driver.element().getText(allHoldingValueInConsolidationView),
                "First PortFolio Holding value Match in consolidation view."
        );
//        validateElementText(
//                driver.element().getText(firstPortFolioDifferenceValueInPill),
//                driver.element().getText(allHoldingDifferenceValueInConsolidationView),
//                "First PortFolio Holding Difference value Match in consolidation view."
//        );
    }
}
