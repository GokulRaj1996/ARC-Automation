package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

import java.awt.*;
import java.time.Duration;

public class StockSectorPage  extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public StockSectorPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
//    private final By firstStock = By.xpath("//div[@id='market_stocks']//ul/li[1]");
    private final By firstStock = By.id("stock-0");
    private final By holdings = By.xpath("//div[contains(text(),'Holdings')]");
    private final By sectorHeader = By.xpath("//p[contains(text(),'Sector')]");
    private final By viewMore = By.xpath("//div[contains(text(),'View More')]");

    public void sectorDetailsView(String sectorTitle){
        validateElement(sectorHeader, "Sector view opened");
        validateElement(By.xpath("//p[contains(text(),'Sector')]//parent::div/parent::div//p[contains(text(),'"+sectorTitle+"')]"),
                sectorTitle+" Title validated");
    }

    public void sectorvalueValidation(String sectorTitle){
        validateElement(By.xpath("//p[contains(text(),'Sector')]//parent::div/parent::div//p[contains(text(),'"+sectorTitle+"')]/parent::div/parent::div//span[contains(text(),'SAR')]"),
                sectorTitle+" Value Present in SAR");
    }
    public void sectorVolumeValidation(String sectorTitle){
        validateElement(By.xpath("//p[contains(text(),'Sector')]//parent::div/parent::div//p[contains(text(),'"+sectorTitle+"')]/parent::div/parent::div//div[contains(text(),'Volume')]/following-sibling::div"),
                sectorTitle+" Value Present in SAR");
    }
    public void sectorCanvasValidation(String sectorTitle){
        validateElement(By.xpath("//p[contains(text(),'Sector')]/parent::div/parent::div/parent::div//canvas"),
                sectorTitle+" Canvas Present in Graph");
    }

    public void validateStockForSector(int count){
        sleep(20);
        int stockSectorCount = getElementCountInDom(By.xpath("//div/ul/li"));
        if(stockSectorCount == count){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", " Sector Stock Count passed ", " Sector Stock Count passed Sucessfully");

        } else {
            ReportManager.LogResult("micFail", " Sector Stock Count passed Error", " Sector Stock Count passed not successfully");
        }
    }

    public void validateViewMore(int count){
        validateElement(viewMore, "View More");
        webClick(viewMore);
        ReportManager.LogResult("micPass", " Clicked view more for selecetd index.", " Clicked Sucessfully  after view more");

        int stockSectorCount = getElementCountInDom(By.xpath("//div/ul/li"));
        if(stockSectorCount == count){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", " Sector Stock Count passed after view more", " Sector Stock Count passed Sucessfully  after view more");

        } else {
            ReportManager.LogResult("micFail", " Sector Stock Count passed Error  after view more", " Sector Stock Count passed not successfully  after view more");
        }
    }
    public void validateStockDetailsOnSectorView(int index){

        validateElement(By.xpath("//div/ul/li["+index+"]//p[contains(text(),'Price')]/following-sibling::p"),
                " Price Present for stock - "+index);
        validateElement(By.xpath("//div/ul/li["+index+"]//p[contains(text(),'Volume')]/following-sibling::p"),
                " Volume Present for stock - "+index);
        validateElement(By.xpath("//div/ul/li["+index+"]//p[contains(text(),'Change')]/following-sibling::p"),
                " Change Present for stock - "+index);

    }

    public void selectFirstStock() throws AWTException {
        doingScrollDownAndUpTwoTime();
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        webClick(firstStock);
        ReportManager.LogResult("micPass", " First Stock Selected Passed ", " First Stock Selected passed Sucessfully");

        if(driver.element().isElementDisplayed(By.xpath("//button//div//p[contains(text(),'Ask')]"))){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", " Stock Selected Passed ", " Stock Selected passed Sucessfully");

        } else {
            ReportManager.LogResult("micFail", " Stock Selected  Error", " Stock Selected  not successfully");
        }
    }

    public void validateHoldingDetails(){
        driver.element().isElementDisplayed(holdings);
        if(driver.element().isElementDisplayed(By.xpath("//p[contains(text(),'Holdings')]/parent::div/parent::div//ul"))){
            ReportManager.LogResult("micPass", " Holding Portfolios visible ", " Holding Portfolios visible Sucessfully");

        }
    }

    public void validateNoHoldingDetails(){
        driver.element().isElementDisplayed(By.xpath("//div[contains(text(),'Selected stock is not available in any of your portfolio')]"));
        ReportManager.LogResult("micPass", " Selected stock is not available in any of your portfolio validated ", " Validation Sucessfully");

    }
}
