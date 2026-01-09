package Pages.Web;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static Tests.BaseTest.value;

public class LandingPage extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public LandingPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

//    private final By userAvatar = By.xpath("//button[contains(@id, 'radix-:')]");
    private final By userAvatar = By.xpath("//*[@id='setting-user-profile-select']/..");
    private final By logoutButtton = By.xpath("//p[contains(text(), 'Logout')]/..");
//    private final By settingsButtton = By.xpath("//p[contains(text(), 'Settings')]");
    private final By settingsButtton = By.xpath("//p[contains(text(),'Settings')]/parent::div");
    private final By portfoliosTab = By.xpath("//a[contains(text(), 'Portfolios')]");
    private final By fundsTab = By.xpath("//a[contains(text(), 'Funds')]");
    private final By fundsInvestmentTab = By.xpath("//div[contains(text(),'Investment Funds')]");
    private final By stockTab = By.xpath("//a[contains(text(), 'Stocks')]");
    private final By totalValueLabel = By.xpath("//p[contains(text(),'Total Value')]");
    private final By stocksTab = By.xpath("//a[contains(text(),'Stocks')]");
    private final By stocksScreenerTab = By.xpath("//a[contains(text(),'Stock Screener')]");
    private final By stocksLabel = By.xpath("//a[contains(text(),'Stocks')]");
    private final By stockscreenerLabel = By.xpath("//p[text()='Stock Screener']");
    private final By secondWatchlistInDashboard = By.id("undefined-1-button");
    private final By marketDepthByPrice = By.xpath("//div[text()='Market Depth By Price']");
    private final By selectStock = By.xpath("//p[text()='Market Depth']/../following-sibling::div//p[text()='Select Stock']/../..");
    private final By selectStockBankAlJazira = By.xpath("//p[text()='Bank AlJazira']/../following-sibling::div//input");
    private final By latestTransactionsSection = By.xpath("//p[text()='Latest Transactions']");
    private final By saudiMarketInTransactions = By.xpath("//button[@id='sm' and .//div[text()='Saudi Market']]");    private final By btn_newDashboard = By.xpath("//button[@id='add-dashboard-button']");
    private final By inp_nameDashboard = By.xpath("//p[text()='Dashboard']/../following-sibling::div//input");
    private final By btn_addWidget = By.xpath("//div[text()='Add Widget']/..");
    private final By btn_addFirstWidget = By.xpath("//p[text()='Dashboard Widgets']/../../following-sibling::div/div[1]//*[text()='Add']/..");
    private final By btn_publish = By.xpath("//div[text()='Publish']/..");
    private final By btn_confirm = By.xpath("//div[text()='Confirm']/..");
    private final By dashboardCreateSuccessMsz = By.xpath("//*[text()='Dashboard has been successfully created.']");
    private final By editDashboardIcon = By.xpath("//p[text()='Dashboard']/../following-sibling::div[1]//span[text()='testDashboard']/../div/div");
    private final By editDashboardButton = By.xpath("//span[text()='Edit']");
    private final By deleteDashboardButton = By.xpath("//*[text()='Delete']");
    private final By saveEditsButton = By.xpath("//div[text()='Save Edits']/..");
    private final By deleteDashboardConfirmButton = By.xpath("//div[text()='Delete']/..");


    private final By editDashboardSuccessMsz = By.xpath("//*[text()='Changes made to dashboard successfully']");
    private final By deleteDashboardSuccessMsz = By.xpath("//*[text()='Dashboard deleted Successfully.']");
    private final By searchField = By.xpath("//button[@id='searchIcon']/../following-sibling::input");
    private final By firstStockSearched = By.xpath("//button[text()='All Stocks']/../following-sibling::div/div[1]/div[1]/p[1]");
    private final By firstStockSearchedTASI = By.xpath("//button[text()='All Stocks']/../following-sibling::div/div[1]/div/button");
    private final By firstStockSearchedPrices = By.xpath("//button[text()='All Stocks']/../following-sibling::div/div[1]/div/following-sibling::div/p[text()]");
    private final By firstStockSearchedX = By.xpath("//button[text()='All Stocks']/../following-sibling::div/div[1]");
    private final By noStocksMsz = By.xpath("//*[text()='We couldn’t find the stocks you are looking for ']");
    private final By marketDepthSectionColumns = By.xpath("//p[text()='Sellers']/../../following-sibling::div/table/thead/tr/th");
    private final By watchListSortingButton = By.id("watch-list-sorting-button");
    private final By watchListStocks = By.xpath("//p[text()='Watchlist']/../../following-sibling::div//span");
    private final By clickReports = By.xpath("//a[contains(text(),'Reports')]");
    private final By discoverTab = By.xpath("//a[contains(text(),'Discover')]");

    @Step("Click Stock Tab")
    public void clickStockTab() throws AWTException {
        verifyElement(stockTab);;
        webClick(stockTab);
        if (driver.element().isElementDisplayed(By.xpath("(//p[contains(text(),'Stocks')])[1]"))) {
            ReportManager.LogResult("micPass", "Click on stockTab", "StockTab Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on stockTab", "Error in stockTab click");
        }

        webClick(By.xpath("//div[@id='trade']"));
        webClick(stocksTab);

        webClick(By.xpath("(//p[contains(text(),'NOMUC')])[1]/parent::div"));
        webClick(By.xpath("(//p[contains(text(),'TASI')])[1]/parent::div"));
        doingScrollDownAndUpTwoTime();
    }

    @Step("Click Stock Tab")
    public void clickFundsTab() {
        verifyElement(fundsTab);;
        webClick(fundsTab);
        if (driver.element().isElementDisplayed(fundsInvestmentTab)) {
            ReportManager.LogResult("micPass", "Click on fundsInvestmentTab", "FundsInvestmentTab Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on fundsInvestmentTab", "Error in fundsInvestmentTab click");
        }
    }

    @Step("Click portfoliosTab")
    public void clickPortfoliosTab() throws AWTException {
        verifyElement(portfoliosTab);;
        webClick(portfoliosTab);
         final By newPortfolioButton = By.id("portfolio-new-portfolio-button");
        SHAFT.Properties.timeouts.set().defaultElementIdentificationTimeout(240);
        if (driver.element().isElementDisplayed(newPortfolioButton)) {
            ReportManager.LogResult("micPass", "Click on portfoliosTab", "PortfoliosTab Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on portfoliosTab", "Error in portfoliosTab click");
        }
        SHAFT.Properties.timeouts.set().defaultElementIdentificationTimeout(value);
    }

    @Step("Click StocksTab")
    public void clickStocksTab() throws AWTException {
        driver.element().click(stocksTab);
        webClick(stocksTab);
        if (driver.element().isElementDisplayed(stocksLabel)) {
            ReportManager.LogResult("micPass", "Click on stocks tab", "stocks tab Clicked Sucessfully");


        } else {
            ReportManager.LogResult("micFail", "Click on stocks tab", "Error in stocks tab click");
        }
        webClick(By.xpath("//div[@id='trade']"));
        webClick(stocksTab);

        webClick(By.xpath("(//p[contains(text(),'NOMUC')])[1]/parent::div"));
        webClick(By.xpath("(//p[contains(text(),'TASI')])[1]/parent::div"));
        doingScrollDownAndUpTwoTime();
    }

    @Step("Click User Avatar")
    public void clickUserAvatar() {
        verifyElement(userAvatar);;
        webClick(userAvatar);
        sleep(4);
        if (driver.element().isElementDisplayed(logoutButtton)) {
            ReportManager.LogResult("micPass", "Click on userAvatar", "userAvatar Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on userAvatar", "Error in userAvatar click");
        }
    }

    @Step("Click LogOut")
    public void clickLogout() {
//        verifyElement(logoutButtton);;
        webClick(logoutButtton);
        sleep(1);
        webClick(By.xpath("//div[contains(text(),'Logout')]"));
        ReportManager.LogResult("micPass", "Click on Logout", "Logout Clicked Sucessfully");
    }

    @Step("Click settings button")
    public void clickSettingsButtton() {
//        verifyElement(settingsButtton);;
        webClick(settingsButtton);
        ReportManager.LogResult("micPass", "Click on settingsButtton", "SettingsButtton Clicked Sucessfully");
    }


    @Step("Click StocksTab")
    public void clickStocksScreenerTab() throws AWTException {
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        verifyElement(stocksScreenerTab);
        webClick(stocksScreenerTab);
        doingScrollDownAndUpTwoTime();
        if (driver.element().isElementDisplayed(stockscreenerLabel)) {
            ReportManager.LogResult("micPass", "Click on Stock Screener\n tab", "Stock Screener\n tab Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on Stock Screener\n tab", "Error in Stock Screener\n tab click");
        }
    }

    public void verifyProfileIconDetail(String name){
        By ele= By.xpath("//*[@id='setting-user-profile-"+name+"-select']");
        if(driver.element().isElementDisplayed(ele)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verifyProfileIconDetail-"+name, "verify Sucessfully");

        }
    }

    public void verifyProfileIconDetails(){
        if(driver.element().isElementDisplayed(getPElement("Risk Appetite Level"))){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Risk Appetite Level-", "verify Sucessfully");

        }
        verifyProfileIconDetail("Hide Balance");
        verifyProfileIconDetail("Settings");
        verifyProfileIconDetail("Customer Care");
        verifyProfileIconDetail("Theme");
        verifyProfileIconDetail("Language");
        verifyProfileIconDetail("Logout");
    }

    public void verifySectionsInDashboard() throws InterruptedException, AWTException {
//        Thread.sleep(15000);
//        verifySection("Index In");
        doingScrollDownAndUpTwoTime();
//        doingScrollDownAndUpTwoTime();
//        doingScrollDownAndUpTwoTime();
        Thread.sleep(10000);
        verifySection("Watchlist");
//        verifySection("Market Depth");
        verifySection("Sectors");
        verifySection("Most Active Stocks");
        verifySection("Latest Transactions");
        verifySection("Top News");
        verifySection("Research");
    }

    public void verifySection(String sectionName){
        By xpath = By.xpath("(//p[contains(text(),'"+sectionName+"')])[1]");
        validateElement(xpath,"section name - "+sectionName);
    }

    public void verifyWatchlistInDashboard(){
        verifySection("Watchlist");
//        validateElement(secondWatchlistInDashboard,"second watchlist in dashboard");
//        webClick(secondWatchlistInDashboard);
    }

   public void verifyMarketDepthByPrice() {

        try{
            Thread.sleep(5000);
            doingScrollDownAndUpTwoTime();
        if(driver.getDriver().findElement(selectStock).isDisplayed()){
            webClick(selectStock);
            webClick(selectStockBankAlJazira);
        }
        } catch (Exception e) {

        }
        validateElement(marketDepthByPrice,"market depth by price");
   }

    public void verifyLatestTransactions() {
        doingScrollDownAndUpTwoTime();
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(latestTransactionsSection));
        WebElement section = driver.getDriver().findElement(latestTransactionsSection);
        ((JavascriptExecutor) driver.getDriver()).executeScript("arguments[0].scrollIntoView(true);", section);
        wait.until(ExpectedConditions.elementToBeClickable(saudiMarketInTransactions));
        webClick(saudiMarketInTransactions);
        By from = By.xpath("//p[text()='Latest Transactions']/../../../following-sibling::div//ul//tr/td//p[text()='From']");
        By to = By.xpath("//p[text()='Latest Transactions']/../../../following-sibling::div//ul//tr/td//p[text()='To']");

        int fromSize = driver.getDriver().findElements(from).size();
        int toSize = driver.getDriver().findElements(to).size();
        if (fromSize > 0 && toSize > 0) {
            ReportManager.LogResult("micPass", "From and To is present ", "From and To is present ");
            BaseTest.executionStatus = "Success";
        } else {
            ReportManager.LogResult("micPass", "From and To is not present ", "From and To is not present ");
        }
    }

    public void createNewDashboardEditAndDelete(String dashboardName, String newDashboardName){
        webClick(btn_newDashboard);
webClick(inp_nameDashboard);
driver.element().type(inp_nameDashboard,dashboardName);
webClick(btn_addWidget);
webClick(btn_addFirstWidget);
webClick(btn_publish);
webClick(btn_confirm);
sleep(4);
validateElement(dashboardCreateSuccessMsz,"dashboard create success msz");
By createdDashboard = By.xpath("//p[text()='Dashboard']/../following-sibling::div[1]//span[text()='"+dashboardName+"']");

validateElement(createdDashboard,"verify created dashboard");

         By editDashboardIcon = By.xpath("//p[text()='Dashboard']/../following-sibling::div[1]//span[text()='"+dashboardName+"']/../div/div");
webClick(editDashboardIcon);
webClick(editDashboardButton);
        webClick(inp_nameDashboard);
        driver.getDriver().findElement(inp_nameDashboard).clear();
        driver.element().type(inp_nameDashboard,newDashboardName);
        sleep(2);
webClick(saveEditsButton);
        webClick(btn_confirm);
        sleep(5);
//validateElement(editDashboardSuccessMsz,"verify edit dashboard success message");
        By editedDashboard = By.xpath("//p[text()='Dashboard']/../following-sibling::div[1]//span[text()='"+newDashboardName+"']");

        validateElement(editedDashboard,"verify edited dashboard");
        By editDashboardIconUpdated = By.xpath("//p[text()='Dashboard']/../following-sibling::div[1]//span[text()='"+newDashboardName+"']/../div/div");
        webClick(editDashboardIconUpdated);
        webClick(deleteDashboardButton);
        webClick(deleteDashboardConfirmButton);
validateElement(deleteDashboardSuccessMsz,"verify delete dashboard success message");

    }

    public void verifyPortfolioSectionInDashboard() throws InterruptedException {
        Thread.sleep(5000);
        validateElementForText("Total Portfolios Value");
        validateElementForText("Market Value");
        validateElementForText("Total Cash");
        validateElementForText("Blocked Amount");
        validateElementForText("All Buying Power");
       By addCash = validateButtonForText("Add Cash");
webClick(addCash);
//        validateButtonForText("Add Cash");
        validateButtonForText("Internal Transfer");
    }

    private void validateElementForText(String text){
        By xpath = By.xpath("//p[text()='"+text+"']");
        validateElement(xpath,text);
    }

    private By validateButtonForText(String text){
        By xpath = By.xpath("(//div[text()='"+text+"']/..)[1]");
        validateElement(xpath,text);
return xpath;
    }

    public void verifySearchFieldFunctionality(){
        driver.element().type(searchField,"Bank");
        String firstSearchStockName=driver.element().getText(firstStockSearched);
        String firstSearchStockTASI=driver.element().getText(firstStockSearchedTASI);

        int sizeOfPriceValues=driver.getDriver().findElements(firstStockSearchedPrices).size();

        if(firstSearchStockName.contains("Bank") && firstSearchStockTASI.contains("TASI") && sizeOfPriceValues==2){
            ReportManager.LogResult("Pass",  "search verified ",  "search verified");
            BaseTest.executionStatus = "Success";
        }else{
            ReportManager.LogResult("Fail",  "search not verified ",  "search not verified");

        }
        driver.getDriver().findElement(searchField).clear();
        driver.element().type(searchField,"X");
        String firstSearchStockX=driver.element().getText(firstStockSearchedX);
        if(firstSearchStockX.contains("X")){
            ReportManager.LogResult("Pass",  "search verified ",  "search verified");
            BaseTest.executionStatus = "Success";
        }else{
            ReportManager.LogResult("Fail",  "search not verified ",  "search not verified");

        }
        driver.getDriver().findElement(searchField).clear();
        driver.element().type(searchField,"cbvhjcbvhjcbvbcj");
        validateElement(noStocksMsz,"No stocks error message");

    }
    public void verifySearchForNoOrders(){
        sleep(5);
        webClick(searchField);
        driver.element().type(searchField,"ABCDE");
        sleep(2);
By by = getPElement("Stock not found");
validateElement(by,"Stocks not found");
    }

    public void verifyMarketDepthSectionByPrice(){
        List<String> listOfColumns=new ArrayList<>();
        List<String> listOfExpectedColumns=new ArrayList<>(Arrays.asList("Bid Price","Bid Qty.","Splits","Ask Price","Ask Qty.","Splits"));

        verifyMarketDepthByPrice();
        validateButtonForText("By Price");
        validateButtonForText("By Orders");
        List<WebElement> listOfEle=driver.getDriver().findElements(marketDepthSectionColumns);
        for(WebElement ele:listOfEle){
            listOfColumns.add(ele.getText());
        }
        if(listOfExpectedColumns.equals(listOfColumns)){
            ReportManager.LogResult("Pass",  "verifyMarketDepthSection for By Price verified ",  "verifyMarketDepthSection for By Price verified");            BaseTest.executionStatus = "Success";
        }else{
            ReportManager.LogResult("Fail",  "verifyMarketDepthSection not verified ",  "verifyMarketDepthSection not verified");

        }

        verifyNoOfRows(1,10);
        verifyNoOfRows(2,10);


    }

    public void verifyMarketDepthSectionByOrder(){
        List<String> listOfColumns=new ArrayList<>();
//        List<String> listOfExpectedColumns=new ArrayList<>(Arrays.asList("Seq.","Bid Price","Bid Qty.","Seq.","Ask Price","Ask Qty."));
        List<String> listOfExpectedColumns=new ArrayList<>(Arrays.asList("Bid Price","Bid Qty.","Splits","Ask Price","Ask Qty.","Splits"));
        By xpath= validateButtonForText("By Orders");

        webClick(xpath);
        List<WebElement> listOfEle=driver.getDriver().findElements(marketDepthSectionColumns);
        for(WebElement ele:listOfEle){
            listOfColumns.add(ele.getText());
        }
        if(listOfExpectedColumns.equals(listOfColumns)){
            ReportManager.LogResult("Pass",  "verifyMarketDepthSection verified ",  "verifyMarketDepthSection verified");
            BaseTest.executionStatus = "Success";
        }else{
            ReportManager.LogResult("Fail",  "verifyMarketDepthSection not verified ",  "verifyMarketDepthSection not verified");

        }
        verifyNoOfRows(1,10);
        verifyNoOfRows(2,10);

    }

    private void verifyNoOfRows(int tableNumber, int noOfRows){

        By xpath = By.xpath("//p[text()='Sellers']/../../following-sibling::div/table["+tableNumber+"]/tbody/tr");
        if(noOfRows==driver.getDriver().findElements(xpath).size()){
            ReportManager.LogResult("Pass",  "verifyNoOfRows verified ",  "verifyNoOfRows verified");
            BaseTest.executionStatus = "Success";
        }else{
            ReportManager.LogResult("Fail",  "verifyNoOfRows not verified ",  "verifyNoOfRows not verified");

        }



    }

    public void verifyWatchlistSection(){
        try {
            Thread.sleep(5000);
            doingScrollDownAndUpTwoTime();
            doingScrollDownAndUpTwoTime();
            doingScrollDownAndUpTwoTime();
            doingScrollDownAndUpTwoTime();
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        verifyWatchlistColumns("Symbol");
        verifyWatchlistColumns("Last Price");
        verifyWatchlistColumns("% Change");
        verifyWatchlistColumns("Bid Qty.");
        verifyWatchlistColumns("Bid Price");
        verifyWatchlistColumns("Ask Qty.");
        verifyWatchlistColumns("Ask Price");
        verifyWatchlistColumns("Open");
        verifyWatchlistColumns("Close");
        verifyWatchlistColumns("High price");
        verifyWatchlistColumns("High price");
        verifyWatchlistColumns("Volume");
        webClick(watchListSortingButton);
        verifySortingByTypes("Custom");
        verifySortingByTypes("Symbol");
        verifySortingByTypes("Last Price");
        verifySortingByTypes("Performance");
        /*String stocks=driver.element().getText(watchListStocks);
        if(stocks.contains("/") && stocks.contains("Stocks") && stocks.contains("30")){
            ReportManager.LogResult("Pass",  "Stocks verified ",  "Stocks verified");
            BaseTest.executionStatus = "Success";
        }else{
            ReportManager.LogResult("Fail",  "Stocks not verified ",  "Stocks not verified");

        }*/
    }

    private void verifyWatchlistColumns(String colName){
        By xpath = By.xpath("//p[text()='Watchlist']/../../following-sibling::div//thead//th//p[text()='"+colName+"']");

        validateElement(xpath,colName);

    }

    private void verifySortingByTypes(String sortByType){
        By sortingButtons = By.xpath("//div[@role='menuitem']/label[text()='"+sortByType+"']");
        validateElement(sortingButtons,sortByType);
    }


    @Step("Click Report Tab")
    public void clickReportsTab() {
        driver.element().verifyThat(clickReports).exists().perform();
        webClick(clickReports);
        if (driver.element().isElementDisplayed(By.id("GAIN_LOSS"))) {
            ReportManager.LogResult("micPass", "Click on Report", "Report Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on Report", "Error in Report click");
        }
    }
    @Step("Click Discover Tab")
    public void clickDiscoverTab() {
        driver.element().verifyThat(discoverTab).exists().perform();
        webClick(discoverTab);
            ReportManager.LogResult("micPass", "Click on Discover Tab", "Discover Tab Clicked Sucessfully");
    }





}
