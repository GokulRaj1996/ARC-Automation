package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


import java.awt.*;
import java.time.Duration;

public class StocksPage extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public StocksPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By Scrollbar = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/div[2]");

    private final By stock = By.xpath("//p[@title='RIBL - 1010']");
    private final By internationalTab = By.xpath("//button[contains(text(),'International')]");
    private final By saudiTab = By.xpath("//div[contains(text(),'Saudi')]");
    private final By sellButton = By.xpath("//button/p/span[contains(text(),'Sell')]");
//    private final By firstStock = By.xpath("(//*[text()='View All Stocks']/../following-sibling::div/ul/div[1]//p)[1]/../..");
    private final By firstStock = By.xpath("//div[@id='market_stocks']//ul/li[1]");
    private final By watchlistIconInStocks = By.xpath("//p[text()='Bid']/../../preceding-sibling::button[2]");

    private final By nasdq = By.xpath("//button[contains(text(),'Nasdq')]");
    private final By mostActiveStock = By.xpath("//p[contains(text(),'Most Active Stocks')]");

    private final By sukukStock = By.xpath("//p[text()='SUKUK']/..");
    private final By firstStockInSukuk = By.xpath("//p[text()='Sukuk']/../../following-sibling::div/ul/div[1]//p[contains(@title,'Sukuk')]/..");
    private final By buyButton = By.xpath("//span[text()='Buy']/../..");
    private final By nationalAmount = By.xpath("//span[text()='Notional Amount']");
    private final By butStockButton = By.xpath("//span[contains(text(),'Buy')]/parent::p/parent::button");
    private final By tradePadView = By.xpath("//p[contains(text(),'Buy / Sell stocks in market')]");

    public void selectStockFromStockView(String stockNumber) {
        webClick(By.xpath("//p[contains(text(),'Sectors')]/parent::div/parent::div//ul//p[contains(text(),'Energy Index')]/parent::button/parent::div"));

        ReportManager.LogResult("micPass", "Click on Energy Index ", " Clicked Sucessfully");

        //webClick(By.xpath("//p[@title='" + stockNumber + "'][1]/parent::div/parent::div"));
        webClick(By.id("stock-0"));
        if (driver.element().isElementDisplayed(sellButton)) {
            ReportManager.LogResult("micPass", "Click on stock ", "stock Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on stock", "Error in stock click");
        }

    }

    public void clickBuyForSelectedStock() {
        webClick(butStockButton);
        if (driver.element().isElementDisplayed(tradePadView)) {
            ReportManager.LogResult("micPass", "Click on Buy for stock ", "Buy for stock Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on Buy for stock", "Error in Buy for stock click");
        }
    }


    public void selectInternationsStockFromStockView() {
        webClick(internationalTab);

        if (driver.element().isElementDisplayed(nasdq)) {
            ReportManager.LogResult("micPass", "Click on InternationsStock ", "InternationsStock Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on InternationsStock", "Error in InternationsStock click");
        }
    }

    public void selectSaudiFromStockView() throws AWTException {
        webClick(saudiTab);
        ReportManager.LogResult("micPass", "Saudi Stock clicked.", "Clicked Successful");

    }

    @Step("navigate to watchlist from stock page")
    public void navigateToWatchlistFromStocksPage() throws AWTException{
        driver.element().scrollToElement(firstStock);
    	verifyElement(firstStock);
        webClick(firstStock);
        ReportManager.LogResult("micPass", "Click on First Stock ", " Clicked Sucessfully");
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        verifyElement(watchlistIconInStocks);;
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        webClick(watchlistIconInStocks);
        ReportManager.LogResult("micPass", "Click on Watchlist Icon in Stock ", " Clicked Sucessfully");

        webClick(By.id("portfolio-add-watchlist-holdings-button"));
        ReportManager.LogResult("micPass", "Click on Portfolio add button ", " Clicked Sucessfully");

    }

    public void verifyStockHoldings(){
        verifyElement(firstStock);;
        webClick(firstStock);
    }

    public void VerifyNationalAmountInSukukStock() {
//        waitForLoaderToDisappear(2);
        verifyElement(sukukStock);;
        webClick(sukukStock);
        webClick(firstStockInSukuk);
        webClick(buyButton);
        if (driver.element().isElementDisplayed(nationalAmount)) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "VerifyNationalAmountInSukukStock ", "VerifyNationalAmountInSukukStock Sucessfully");

        } else {
            ReportManager.LogResult("micFail", "VerifyNationalAmountInSukukStock", "VerifyNationalAmountInSukukStock not successfully");
        }


    }

    public void validateSectorOnStockPage(int count) throws AWTException {

        doingScrollDownAndUpTwoTime();
        sleep(10);
        driver.element().scrollToElement(By.xpath("//p[contains(text(),'Sectors')]"));
        int stockSectorCount = getElementCountInDom(By.xpath("//p[contains(text(),'Sectors')]/parent::div/parent::div//ul/div"));
        if(stockSectorCount == count){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Stock Sector Count passed ", "Stock Sector Count passed Sucessfully");

        } else {
            ReportManager.LogResult("micFail", "Stock Sector Count passed Error", "Stock Sector Count passed not successfully");
        }
    }

    public void sectorDetailsForEachSector(int sectorIndex){
        validateElement(By.xpath("(//div[@id='stock_sectors']//ul/li//p[contains(text(),'Volume')])["+sectorIndex+"]//parent::div/p[2]"),
                "Volume Present for 1st Sector");
        validateElement(By.xpath("(//div[@id='stock_sectors']//ul/li//p[contains(text(),'Price')])["+sectorIndex+"]//parent::div/p[2]"),
                "Price Present for "+sectorIndex+" Sector");
        validateElement(By.xpath("(//div[@id='stock_sectors']//ul/li//p[contains(text(),'Change')])["+sectorIndex+"]//parent::div/p[2]"),
                "Change Present for "+sectorIndex+" Sector");
    }

    private final By viewMore = By.xpath("//p[contains(text(),'Sectors')]/parent::div/parent::div//div[contains(text(),'View More')]");
    public void clickViewMoreSector(){
        validateElement(viewMore , "View More Present");

        sleep(5);
        webClick(viewMore);
        ReportManager.LogResult("micPass", "View More clicked.", "Clicked Successful");

    }

    public void clickSectorStock(String sectorTitle) throws AWTException {
        doingScrollDownAndUpTwoTime();
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.element().scrollToElement(By.xpath("//p[contains(text(),'Sector')]"));
       // driver.element().scrollToElement(By.xpath("//p[contains(text(),'Sectors')]/parent::div/parent::div//ul//p[contains(text(),'"+sectorTitle+"')]/parent::button/parent::div"));
        webClick(By.xpath("//p[contains(text(),'Sectors')]/parent::div/parent::div//ul//p[contains(text(),'"+sectorTitle+"')]/parent::button/parent::div"));
        ReportManager.LogResult("micPass", sectorTitle+" clicked.", "Clicked Successful");

        if(driver.element().isElementDisplayed( By.xpath("//p[contains(text(),'Sector')]"))){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", sectorTitle+" Clicked ", sectorTitle+" Clicked Sucessfully");

        } else {
            ReportManager.LogResult("micFail", sectorTitle+" Clicked  Error", sectorTitle+" Clicked  not successfully");
        }
    }

    private final By tasi = By.xpath("(//p[contains(text(),'TASI')])[1]");
    private final By nomuc = By.xpath("(//p[contains(text(),'NOMUC')])[1]");
    private final By sukuk = By.xpath("(//p[contains(text(),'SUKUK')])[1]");

    public void validateTasiNomucSukukPresence(){
        validateElement(tasi ,"TASI stock Present -");
        validateElement(nomuc ,"NOMUC stock Present -");
        validateElement(sukuk ,"SUKUK stock Present -");
    }

    public void selectStockTypeSaudi(String stockName){
        if(stockName.equalsIgnoreCase("TASI")){
            webClick( By.xpath("(//p[contains(text(),'TASI')])[1]/parent::div"));
            ReportManager.LogResult("micPass", "TASI Stock Clicked", "Click Sucessfully");

        }else if(stockName.equalsIgnoreCase("NOMUC")){
            webClick(By.xpath("(//p[contains(text(),'NOMUC')])[1]/parent::div"));
            ReportManager.LogResult("micPass", "NOMUC Stock Clicked", "Click Sucessfully");
        }
        validateStockTypeDetailsOnStockPage(stockName);
    }
    public void validateStockTypeDetailsOnStockPage(String stockName){
        validateElement(By.xpath("(//p[contains(text(),'"+stockName+"')])[1]/parent::div/parent::div/following-sibling::div//div[contains(text(),'Volume')]/following-sibling::div"),
                stockName+ "Volume Present -");
        validateElement(By.xpath("(//p[contains(text(),'"+stockName+"')])[1]/parent::div/parent::div/following-sibling::div//div[contains(text(),'Value')]/following-sibling::div"),
                stockName+ "Value Present -");
        validateElement(By.xpath("(//p[contains(text(),'"+stockName+"')])[1]/parent::div/parent::div/following-sibling::div//div[contains(text(),'Trades')]/following-sibling::div"),
                stockName+ "Trades Present -");
        validateElement(By.xpath("(//p[contains(text(),'"+stockName+"')])[1]/parent::div/parent::div/following-sibling::div//div[contains(text(),'Up')]/following-sibling::div"),
                stockName+ "Up Present -");
        validateElement(By.xpath("(//p[contains(text(),'"+stockName+"')])[1]/parent::div/parent::div/following-sibling::div//div[contains(text(),'Down')]/following-sibling::div"),
                stockName+ "Down Present -");
        validateElement(By.xpath("(//p[contains(text(),'"+stockName+"')])[1]/parent::div/parent::div/following-sibling::div//div[contains(text(),'No Change')]/following-sibling::div"),
                stockName+ "No Change Present -");
        validateElement(By.xpath("(//p[contains(text(),'"+stockName+"')])[1]/parent::div/parent::div/following-sibling::div//div[contains(text(),'Open/Close')]/following-sibling::div"),
                stockName+ "Open/Close Present -");
        validateElement(By.xpath("(//p[contains(text(),'"+stockName+"')])[1]/parent::div/parent::div/following-sibling::div//div[contains(text(),'Low/High')]/following-sibling::div"),
                stockName+ "Low/High Present -");
    }

    public void selectSUKUCStock(){
        webClick(By.xpath("(//p[contains(text(),'SUKUK')])[1]/parent::div"));
        ReportManager.LogResult("micPass", "SUKUK clicked", "Click Sucessfully");
        sleep(10);
        String[] expectedHeaders = {"Name", "Price", "Change", "Volume", "Ask", "Bid"};
        boolean allHeadersPresent = true;
        for (String header : expectedHeaders) {
            int count = driver.element().getElementsCount(By.xpath("//*[text()='" + header + "']"));
            if (count > 0) {
                ReportManager.LogResult("micPass", header + " header validation", header + " header is present");
            } else {
                ReportManager.LogResult("micFail", header + " header validation", header + " header is NOT present");
                allHeadersPresent = false;
            }
        }

        if (allHeadersPresent) {
            ReportManager.LogResult("micPass", "All headers validation", "All headers are present");
        } else {
            ReportManager.LogResult("micFail", "All headers validation", "One or more headers are missing");
        }
//         String noOfStock = driver.element().getText(By.xpath("//*[@id='stocks']/div[2]/div[2]/div[2]/div[1]/div[3]"));
////        String noOfStock = ((driver.element().getText(By.xpath("(//p[contains(text(),'SUKUK')])[1]/parent::div//h1"))).split(" "))[3];
//        int stockSectorCount = getElementCountInDom(By.xpath("//div//ul/div"));
//        if(stockSectorCount == Integer.parseInt(noOfStock.trim())){
//            BaseTest.executionStatus = "Success";
//            ReportManager.LogResult("micPass", "Stock Count passed for SUKUC", "Stock Count passed for SUKUC Sucessfully");
//
//        } else {
//            ReportManager.LogResult("micFail", "Stock Count for SUKUC Error", "Stock Count for SUKUC not successfully");
//        }
    }
}




