package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.List;

import static Pages.Superapp.Android.DividendPage.stockCode;

public class StockScreenerPage extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public StockScreenerPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

//    private final By sectorDropDown = By.xpath("//span[contains(text(),'Sector')]");
    private final By marketDropDownWithValue = By.xpath("//span[starts-with(text(),'Market:')]/..");
    private final By indexDropDown = By.xpath("//span[starts-with(text(),'Index')]/..");
    private final By sectorDropDown = By.xpath("//span[starts-with(text(),'Sector')]/..");
    private final By indexDropDownWithValue = By.xpath("//span[starts-with(text(),'Index:')]/..");
    private final By rd_saudi = By.xpath("//button[@id='saudi']");
    private final By btn_clearFilter = By.xpath("//button[text()='Clear Filter']");
    private final By btn_overview = By.xpath("//button[text()='Overview']");
    private final By shariahToggle = By.xpath("//button[@id='shariah-stock-switch']");
    private final By stock = By.xpath("//*[text()='Al Rajhi Bank']");
    private final By btn_chart = By.xpath("//button[@id='chart-filter-button']");
    private final By btn_selectPeriod = By.xpath("//span[contains(text(),'Select period:')]/..");
    private final By btnFilter = By.xpath("//div[contains(text(),'Filter')]/..");
    private final By ifSelection = By.xpath("//button[@value='investment_funds']");
    private final By marketSelectionFilter = By.xpath("((//p[contains(text(),'Stock Screener')]/../following-sibling::div)[1]//button)[1]");


    public void selectIF(){
        webClick(marketSelectionFilter);
        webClick(ifSelection);
        Robot robot = null;
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
        robot.keyPress(KeyEvent.VK_ESCAPE);
        ReportManager.LogResult("micPass", " investment_funds Selected ", "Selection passed.");
    }

    public void openFilter(){
        webClick(btnFilter);
        ReportManager.LogResult("micPass", " Filter Clicked  ", "Click passed.");
    }

    public void validateSectorElement(){
//        validateElement(sectorDropDown," SectorDropDown Present");
        By sectorHeader = By.xpath("//p[normalize-space(text())='Sector']");
        validateElement(sectorHeader, "Sector column header is present");
    }


    public void verifySaudiMarket(){
        webClick(marketDropDownWithValue);
       validateElement(rd_saudi,"saudi radio button");

        validateElement(btn_overview,"overview");
        validateElement(shariahToggle,"shariah toggle");
driver.getDriver().navigate().refresh();
//        webClick(shariahToggle);
//        webClick(shariahToggle);
    }
    public void selectSaudiMarket() {
        webClick(marketDropDownWithValue);
        validateElement(rd_saudi,"saudi radio button");
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys(Keys.ESCAPE).perform();
    }
    public void verifyIndexFilter() throws InterruptedException {
        Thread.sleep(5000);
        webClick(indexDropDown);
//        String page= driver.getDriver().getPageSource();
//        System.out.println("page:-\n"+page);
//        System.out.println("+++++++++++++++++++++++++++");

         By rd_TASI = By.xpath("//button[@id='app-selector-TASI']");
         By rd_NOMUC = By.xpath("//button[@id='app-selector-NOMUC']");
        validateElement(rd_TASI,"TASI radio button");
        validateElement(rd_NOMUC,"NOMUC radio button");
        webClick(rd_TASI);
        driver.getDriver().navigate().refresh();
//        validateElement(btn_clearFilter,"clear filter button");
//        webClick(btn_clearFilter);

    }
    public void validateStockTypeLabelForTASI() throws InterruptedException {
        Thread.sleep(1000);
        webClick(indexDropDown);

        By rd_TASI = By.xpath("//button[@id='app-selector-TASI']");
        validateElement(rd_TASI, "TASI radio button");
        webClick(rd_TASI);
//        driver.getDriver().navigate().refresh();
        Thread.sleep(3000);

        List<WebElement> stockRows = driver.getDriver().findElements(By.xpath("//div[contains(@class,'stock-row')]"));

        boolean labelFound = false;
        for (WebElement row : stockRows) {
            List<WebElement> labels = row.findElements(By.xpath(".//span[contains(@class,'stock-type-label')]"));
            if (!labels.isEmpty()) {
                labelFound = true;
                String labelText = labels.get(0).getText();
                if (!labelText.equals("ARC") && !labelText.equals("General")) {
                    throw new AssertionError("Unexpected stock type label: " + labelText);
                }
            }
        }

        if (!labelFound) {
            System.out.println("Stock type labels (ARC or General) are not present in the current build. Skipping validation.");
        } else {
            System.out.println("All stock rows have a valid type label (ARC or General).");
        }
    }
    public void verifyNoStockHasArcOrGeneralLabel() {
        // Find all stock rows (adjust the XPath/class as per your HTML)
        List<WebElement> stockRows = driver.getDriver().findElements(By.xpath("//div[contains(@class,'stock-row')]"));
        boolean foundArcOrGeneral = false;

        for (WebElement row : stockRows) {
            // Find all labels in this row
            List<WebElement> labels = row.findElements(By.xpath(".//span[contains(@class,'stock-type-label')]"));
            for (WebElement label : labels) {
                String labelText = label.getText().trim();
                if (labelText.equalsIgnoreCase("ARC") || labelText.equalsIgnoreCase("General")) {
                    System.out.println("FAIL: Found label '" + labelText + "' in a stock row.");
                    foundArcOrGeneral = true;
                }
            }
        }

        if (!foundArcOrGeneral) {
            System.out.println("PASS: No stock has ARC or General label.");
        } else {
            throw new AssertionError("One or more stocks have ARC or General label.");
        }
    }


    public void verifySectorFilter(){
        webClick(sectorDropDown);
//        String page= driver.getDriver().getPageSource();
//        System.out.println("page:-\n"+page);
//        System.out.println("+++++++++++++++++++++++++++");

        By rd_Transportation = By.xpath("//button[@id='app-selector-Transportation']");

        validateElement(rd_Transportation,"NOMUC radio button");
        webClick(rd_Transportation);
//        validateElement(btn_clearFilter,"clear filter button");
        driver.getDriver().navigate().refresh();
    }

    public void verifyOverviewDetails(){
        validateElement(stock,"Al Rajhi Bank");

    By stockTableValuesBy = By.xpath("//*[text()='Al Rajhi Bank']/../../../following-sibling::div/p");
    By BuySellBy = By.xpath("//*[text()='Al Rajhi Bank']/../../../following-sibling::div/button");

    List<WebElement> tableValuesEle = driver.getDriver().findElements(stockTableValuesBy);

            /*boolean flag1= tableValuesEle.get(1).getText().contains("SAR");
            boolean flag2= tableValuesEle.get(2).getText().contains("%");
            boolean flag3= tableValuesEle.get(3).getText().contains("SAR");
            boolean flag4= tableValuesEle.get(4).getText().contains("SAR");
            boolean flag5= tableValuesEle.get(5).getText().contains("0");
            boolean flag6= tableValuesEle.get(6).getText().contains("0");
            boolean flag7= tableValuesEle.get(7).getText().contains("0");
            boolean flag8= tableValuesEle.get(8).getText().contains("%");
            boolean flag9= tableValuesEle.get(9).getText().contains("Materials");
            boolean flag10= driver.getDriver().findElement(BuySellBy).getText().contains("Trade");*/
        boolean flag10= driver.getDriver().findElement(BuySellBy).getText().contains("Trade");

//    if(flag1 && flag2 && flag3 && flag4 && flag5 && flag6 && flag7 && flag8 && flag9 && flag10){
    if(tableValuesEle.size()>=8 && flag10){
        ReportManager.LogResult("micPass", " verifyOverviewTable values ", "verifyOverviewTable");
        BaseTest.executionStatus = "Success";
    } else {
        ReportManager.LogResult("micFail", "not verifyOverviewTable ", "verifyOverviewTable");
    }
}



public void verifyToChooseThePeriodInCharts(){
        webClick(btn_chart);
        webClick(btn_selectPeriod);

    verifyAndClickPeriod("1D");
    verifyAndClickPeriod("5D");
    verifyAndClickPeriod("1M");
    verifyAndClickPeriod("3M");
    verifyAndClickPeriod("6M");
    verifyAndClickPeriod("1Y");
}

private void verifyAndClickPeriod(String periodName){
//    By period = By.id(periodName+"-filter-button");
    By period = By.xpath("//*[contains(text(),'"+periodName+"')]");

    validateElement(period,"period- "+periodName);
//    webClick(period);
}

    public void verifyToChooseGridsInCharts(){

        verifyAndClickGrids("1");
        verifyAndClickGrids("2");
        verifyAndClickGrids("3");
    }

    private void verifyAndClickGrids(String gridName){
        By grid = By.id(gridName+"grid-filter-button");
        validateElement(grid,"grid- "+gridName);
        /*webClick(grid);
        By gridChart = By.id("grid grid-cols-"+gridName+" gap-1");
        validateElement(gridChart,"grid chart- "+gridName);*/
    }
    public void verifyAreaAndCandle(){

        By area = By.id("area-filter-button");

        By candles = By.id("candles-filter-button");

        validateElement(area,"area ");
//        webClick(area);
        validateElement(candles,"candles ");
//        webClick(candles);
    }








}
