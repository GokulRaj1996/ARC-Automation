package Pages.Web;

import com.shaft.driver.SHAFT;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TradePage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public TradePage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    public void webClick(By locator) {
        driver.element().click(locator);
    }

    private final By tradeTitle = By.xpath("(//p[text()='Trade'])[1]");
    private final By fundDetail = By.xpath("//div[@id='if-trade-select-stock-button']");
    private final By portfolioSelect = By.xpath("//div[@id='trade-Portfolio-select-button'][1]");
    private final By portfolioCurrentSelect = By.xpath("//div[@id='trade-Portfolio-select-button'][2]//div//p[contains(text(),'Current portfolio')]");
    private final By ammount = By.xpath("//label[contains(text(),'Amount')]");
    private final By placeOrderButton = By.id("if-trade-operation-type-button-button");
    private final By tradeConfirmSource = By.id("trade-confirm-source-cash-popup-button");
    private final By tradePortfolioConfirm = By.id("trade-confirm-portfolio-popup-button");
    private final By tradePlaceOrder = By.id("if-trade-operation-type-button-button");
//    private final By conditionExpiryDate = By.id("conditionExpiryDate");
    private final By conditionExpiryDate = By.xpath("//input[@placeholder='Select Date']");
    private final By confirmtrade = By.id("if-trade-confirm-order-risk-checkBox");
    private final By confirmOrderButton = By.id("if-trade-confirm-order-button");
    private final By tradePlaceOrderWithBuy = By.id("trade-place-order-button");
    private final By conditionalTradeOrder = By.id("conditional-trade-order-type-button");
    private final By deferredTradeOrder = By.id("deferred-trade-order-type-button");
    private final By stopLossSellOrder = By.id("stop_loss-trade-order-type-button");
    private final By takeProfitSellOrder = By.id("take_profit-trade-order-type-button");
    private final By normalTradeOrder = By.id("normal-trade-order-type-button");
    private final By conditionValue = By.id("conditionValue");



    private final By tradeReInvest = By.xpath("//label[contains(text(),'Re-invest Your Dividend')]/following-sibling::button");
    private final By tradeMonthlyInvest = By.xpath("//label[contains(text(),'Monthly Investment')]/following-sibling::button");
    private final By tradeMonthlyInvestInput = By.xpath("//p[contains(text(),'Additional subscription')]/preceding-sibling::div//input");
    private final By tradeMonthlyInvestselectDate = By.xpath("//input[@placeholder='Select Date']");
    private final By tradeMonthlyInvesthalfYear = By.xpath("(//button[@id='if-monthly-investment-button'])[1]");
    private final By tradeMonthlyInvestFullYear = By.xpath("(//button[@id='if-monthly-investment-button'])[2]");
    private final By tradeMonthlyInvestFullAndHalfYear = By.xpath("(//button[@id='if-monthly-investment-button'])[3]");
    private final By tradeMonthlyInvestTwoYear = By.xpath("(//button[@id='if-monthly-investment-button'])[4]");

    private final By selectSourceOfCash = By.xpath("//p[contains(text(),'Select source of cash')]/parent::div");
    private final By selectPortFolios = By.xpath("(//p[contains(text(),'Select Portfolio')])[2]/parent::div/following-sibling::div");
    private final By firstPortFolio = By.xpath("(//div[@role='radiogroup'])[1]");
    private final By arcWallet = By.xpath("((//p[contains(text(),'ARC wallet')])[1]/following-sibling::div//button)[1]");
    private final By dropdown = By.xpath("//h3[text()='Al Rajhi Awaeed Fund']");
    private final By checkBox = By.xpath("//label[text()='Al Rajhi Awaeed Fund']/following-sibling::button");
    private final By confirm = By.xpath("//label[text()='Confirm']");
    private final By confirmStock = By.xpath("//button[text()='Confirm']");
    private final By fundsDividends = By.xpath("//p[contains(text(),'Al Rajhi Growth and Dividends Fund')]/following-sibling::div");
    private final By amount = By.xpath("//label[contains(text(),'Amount')]/following-sibling::div//input");


    private final By buyButton = By.xpath("(//button[contains(text(),'Buy')])[1]");
    private final By sellButton = By.xpath("(//button[contains(text(),'Sell')])[1]");
    private final By selectStock = By.xpath("(//p[contains(text(),'Select Stock')]/following-sibling::div)");
    private final By selectStockFromMarketlabel = By.xpath("//label[contains(text(),'Select From Market')]");
    private final By searchStock = By.xpath("(//input[@placeholder='Search'])[2]");
    private final By stock = By.xpath("//span[contains(text(),'RIBL')]/parent::div/parent::div/div[2]//input");
    private final By selectOrderType = By.xpath("//p[contains(text(),'Order Types')]/parent::div/following-sibling::div");
    private final By selectValidityType = By.xpath("//p[contains(text(),'Validity')]/parent::div/following-sibling::div");
    private final By quantity = By.xpath("(//button[contains(text(),'Quantity')])[2]");
    private final By amountTab = By.xpath("//button[contains(text(),'Amount')]");
//    private final By selectValidityType = By.xpath("//p[contains(text(),'Validity')]/parent::div/following-sibling::button");
    private final By market = By.xpath("//button[text()='Market']");
    private final By limit = By.xpath("//button[contains(text(),'Limit')]");
    private final By limitRange = By.xpath("//p[contains(text(), 'Range')]");
    private final By limitValue = By.xpath("//button[text()='Limit']/parent::div/following-sibling::div/div/div/input");

    private final By increaseQuanity = By.xpath("(//button[contains(text(),'Quantity')]/parent::div/following-sibling::div//button[2])[1]");
    private final By increaseMarket = By.xpath("(//button[contains(text(),'Market')]/parent::div/following-sibling::div//button[2])[1]");
    private final By increaseSellWhen = By.xpath("//label[contains(text(),'Sell When')]/parent::div//button[2]");
    private final By increaseLimit = By.xpath("//div[contains(text(),'Limit')]/parent::div/following-sibling::div//button[2]");
    private final By confirmBuyOrder = By.xpath("//div[contains(text(),'Confirm Order')]");
    private final By cancelBuyOrder = By.xpath("//div[contains(text(),'Cancel Order')]");
    private final By cancelStock = By.xpath("//p[contains(text(),'Trade')]/parent::div/following-sibling::button");
    private final By orderTypeDrpDwn = By.xpath("//*[text()='Order Types']/../following-sibling::div/span");
    private final By conditional = By.xpath("//*[text()='Conditional']/..");
    private final By takeProfit = By.xpath("//*[text()='Take Profit']/..");
    private final By stopLoss = By.xpath("//*[text()='Stop Loss']/..");
    private final By availableStocks = By.xpath("//p[text()='Buying Power']/../../preceding-sibling::div/p[2]");
    private final By quantityInput = By.xpath("(//button[contains(text(),'Quantity')]/../following-sibling::div//input)[1]");
    private final By quantityMoreErrorMessage = By.xpath("//*[text()='There is no enough stocks in this portfolio available for sell'");
    private final By amountOfStocks = By.xpath("//p[contains(@class,'green')]/preceding-sibling::p/span[text()='SAR']/..");
    private final By conditionalValueInput = By.xpath("//*[@id='conditionValue']");
    private final By inputSellWhen = By.xpath("//*[text()='Sell When']/following-sibling::div//input");

    private final By orderSuccestOast = By.xpath("//*[contains(text(),'Order successfully placed')]");
    private final By conditionalTypeMarketIndex = By.xpath("//p[contains(text(),'Condition Type')]/parent::div//button[contains(text(),'Market Index')]");
    private final By conditionalTypeSectorIndex = By.xpath("//p[contains(text(),'Condition Type')]/parent::div//button[contains(text(),'Sector Index')]");
    private final By conditionalTypeSharePrice = By.xpath("//p[contains(text(),'Condition Type')]/parent::div//button[contains(text(),'Share Price')]");
    private final By criteriaPriceGreater = By.xpath("//p[contains(text(),'Criteria')]/parent::div//button[contains(text(),'Price >=')]");
    private final By criteriaHigher = By.xpath("//p[contains(text(),'Criteria')]/parent::div//button[contains(text(),'Higher %')]");
    private final By criteriaPriceLower = By.xpath("//p[contains(text(),'Criteria')]/parent::div//button[contains(text(),'Price <=')]");
    private final By criteriaLower = By.xpath("//p[contains(text(),'Criteria')]/parent::div//button[contains(text(),'Lower %')]");
    private final By basketIcon = By.xpath("//button[text()='Buy']/../preceding-sibling::div/div/button[2]");
//    private final By nonShariaaErrorMessage = By.xpath("//*[text()='The stock symbol entered is not included in sharia compliant list']");
    private final By nonShariaaErrorMessage = By.xpath("//*[contains(text(),'stock is not in Tadawul sharia list')]");

    public void enterConditionValueAndValidateExpiry(String value) throws InterruptedException {
        driver.element().scrollToElement(conditionValue);
        driver.element().typeAppend(conditionValue,value);
        sleep(3);
        webClick(conditionExpiryDate);
        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
        Date date = new Date();
//        date=DateUtils.addDays(date,2);
        System.out.println(dateFormat.format(date));
//        String currentDate= dateFormat.format(date).toString().split("-")[0];
//        if(currentDate.startsWith("0")){
//            webClick(By.xpath("//button[contains(text(),'"+currentDate.replace("0","")+"')]"));
//        }else{
//            webClick(By.xpath("//button[contains(text(),'"+currentDate+"')]"));
//            webClick(By.xpath("//button[contains(text(),'"+currentDate+"')]"));
//        }
//        pressESC();
        String dayToClick = dateFormat.format(date).toString().split("/")[2]; // Get the day (e.g., "19")
        if(dayToClick.startsWith("0")){
            dayToClick = dayToClick.replace("0",""); // Remove leading zero if present
        }

        webClick(By.xpath("//div[contains(@class, 'flex') and contains(@class, 'cursor-pointer') and text()='" + dayToClick + "']"));

        webClick(By.xpath("//div[contains(@class, 'flex') and contains(@class, 'cursor-pointer') and text()='Save']"));

        pressESC();
    }



    public void completeConditionalStockOrder(){
//        boolean enabled = driver.getDriver().findElement(confirmBuyOrder).isEnabled();
//        if(enabled==false){
//            ReportManager.LogResult("micPass", "disabled tradePlaceOrderWithBuy ",  "disabled tradePlaceOrderWithBuy");
//       }
//        webClick(increaseQuanity);
//        for(int i =0;i<10;i++){
//            webClick(increaseMarket);
//        }
////        webClick(selectValidityType);
//        webClick(tradePlaceOrderWithBuy);
//        webClick(confirmBuyOrder);
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));

        for (int i = 0; i < 10; i++) {
            webClick(increaseQuanity);
        }
//        webClick(selectValidityType);

//        webClick(tradePlaceOrderWithBuy);
        enterOTPInBuyWorkflow();
        webClick(confirmBuyOrder);
        wait.until(ExpectedConditions.elementToBeClickable(tradePlaceOrderWithBuy));
        webClick(tradePlaceOrderWithBuy);
        try {
            Thread.sleep(2000); // 2 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        By confirmOrderButton = By.xpath("//button[div[normalize-space(text())='Confirm Order'] and not(@disabled)]");
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton));
        confirmBtn.click();
        try {
            File screenshot = ((TakesScreenshot) driver.getDriver()).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshot, new File("confirm_order_clicked.png"));
            System.out.println("Screenshot taken: confirm_order_clicked.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
//        sleep(10);
//        By confirmOrderButton = By.xpath("//button[div[normalize-space(text())='Confirm Order'] and not(@disabled)]");
//        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton));
//        webClick(confirmOrderButton);
//        webClick(selectValidityType);

//        webClick(tradePlaceOrderWithBuy);
        enterOTPInBuyWorkflow();
        webClick(confirmBuyOrder);
    }



    public void validateCriteria(){
        validateElement(criteriaPriceGreater,"Present criteriaPriceGreater - ");
        validateElement(criteriaHigher,"Present criteriaHigher - ");
        validateElement(criteriaPriceLower,"Present criteriaPriceLower - ");
        validateElement(criteriaLower,"Present criteriaLower - ");
        validateElementClickable(criteriaPriceGreater,"CriteriaPriceGreater Clickable");
        validateElementClickable(criteriaHigher,"CriteriaHigher Clickable");
        validateElementClickable(criteriaPriceLower,"CriteriaPriceLower Clickable");
        validateElementClickable(criteriaLower,"CriteriaLower Clickable");
    }

    public void validateConditionType(){
        validateElement(conditionalTypeMarketIndex,"Present conditionalTypeMarketIndex - ");
        validateElement(conditionalTypeSectorIndex,"Present conditionalTypeSectorIndex - ");
        validateElement(conditionalTypeSharePrice,"Present conditionalTypeSharePrice - ");
        validateElementClickable(conditionalTypeMarketIndex,"ConditionalTypeMarketIndex Clickable");
        validateElementClickable(conditionalTypeSectorIndex,"ConditionalTypeSectorIndex Clickable");
        validateElementClickable(conditionalTypeSharePrice,"ConditionalTypeSharePrice Clickable");
    }

    public void selectStockForBuy(String stockDetails){
        webClick(buyButton);
        ReportManager.LogResult("micPass", "Buy Order Clicked", "Click Sucessfully");

        webClick(selectStock);
        ReportManager.LogResult("micPass", "Select Stock Clicked", "Click Sucessfully");

        validateElement(selectStockFromMarketlabel,"Present selectStockFromMarketlabel - ");
        driver.element().typeAppend(searchStock,stockDetails);
        ReportManager.LogResult("micPass", "Search Stock", "Search Sucessfully");

        sleep(5);
        webClick(By.xpath("//div[@tabindex=0]//input"));
//       int count =  getElementCountInDom(By.xpath("//div[@tabindex=0]//input"));
//        if(count == 1){
//            webClick(By.xpath("//div[@tabindex=0]//input"));
//
//        }else{
//            webClick(By.xpath("(//p[contains(text(),'"+stockDetails+"')]/parent::div/parent::div/div[2]//input)[1]"));
//        }
        ReportManager.LogResult("micPass", "Stock clicked ", "Click Sucessfully");


//        webClick(selectOrderType);
    }

    public void selectStockForSell(String stockDetails){
        webClick(sellButton);
        ReportManager.LogResult("micPass", "Sell clicked ", "Click Sucessfully");

        webClick(selectStock);
        ReportManager.LogResult("micPass", "Select Stock clicked ", "Click Sucessfully");

        validateElement(selectStockFromMarketlabel,"Present selectStockFromMarketlabel - ");
        driver.element().typeAppend(searchStock,stockDetails);
        ReportManager.LogResult("micPass", "Stock search clicked ", "Click Sucessfully");
        sleep(5);
        webClick(By.xpath("//div[@tabindex=0]//input"));
        ReportManager.LogResult("micPass", "Stock Selected ", "Select Sucessfully");

//        webClick(confirmStock);
//        ReportManager.LogResult("micPass", "Confirm Stock clicked ", "Click Sucessfully");

//        webClick(selectOrderType);
    }

    public void validateTradeViewAfterStockSelection(){
        validateElement(quantity,"Present quantity - ");
        validateElement(amountTab,"Present amountTab - ");
        validateElement(market,"Present market - ");
        validateElement(limit,"Present limit - ");
//        webClick(increaseQuanity);
        for(int i =0;i<11;i++){
            webClick(increaseMarket);
        }
//        webClick(selectValidityType);

        webClick(tradePlaceOrderWithBuy);
        webClick(confirmBuyOrder);
        if (driver.element().isElementDisplayed(orderSuccestOast)) {
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
        }
    }

    public void validateTradeViewAfterStockSelectionForConditionalOrderType(){
        validateElement(orderTypeDrpDwn,"order type");
        webClick(orderTypeDrpDwn);

        validateElement(conditional,"conditional drop down value");
        webClick(conditional);
        sleep(1);
        validateElement(quantity,"Present quantity - ");
        validateElement(amountTab,"Present amountTab - ");
        validateElement(market,"Present market - ");
        validateElement(limit,"Present limit - ");
        webClick(increaseQuanity);
        for(int i =0;i<11;i++){
            webClick(increaseMarket);
        }

        driver.element().type(conditionalValueInput,"1");
//        webClick(selectValidityType);
        webClick(conditionExpiryDate);
       /* DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Date date = new Date();
        date=DateUtils.addDays(date,2);
        System.out.println(dateFormat.format(date));
        String currentDate= dateFormat.format(date).toString().split("/")[0];
        if(currentDate.startsWith("0")){
            webClick(By.xpath("//button[contains(text(),'"+currentDate.replace("0","")+"')]"));
        }else{
            webClick(By.xpath("//button[contains(text(),'"+currentDate+"')]"));

        }
        pressESC();*/

        webClick(tradePlaceOrderWithBuy);
        webClick(confirmBuyOrder);
        if (driver.element().isElementDisplayed(orderSuccestOast)) {
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
        }
    }
    public void validateTradeViewAfterStockSelectionForTakeProfitOrderType(){
        validateElement(orderTypeDrpDwn,"order type");
        webClick(orderTypeDrpDwn);

        validateElement(takeProfit,"conditional drop down value");
        webClick(takeProfit);

        validateElement(quantity,"Present quantity - ");
        validateElement(amountTab,"Present amountTab - ");
        validateElement(market,"Present market - ");
        validateElement(limit,"Present limit - ");
        webClick(increaseQuanity);

        String Range = driver.getDriver().findElement(limitRange).getText();

        String regex = "(\\d+\\.\\d+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(Range);
        double num1 = 0.0;
        double num2 = 0.0;
        if (matcher.find()) {
            num1 = Double.parseDouble(matcher.group(1));
        }
        if (matcher.find()) {
            num2 = Double.parseDouble(matcher.group(1));
        }

//        for(int i =0;i<13;i++){
//            webClick(increaseLimit);
//        }

        Actions actions = new Actions(driver.getDriver());

        By limitinput = By.xpath("//input[@value='0.00']");

        actions.doubleClick(driver.getDriver().findElement(limitinput)).perform();


        sleep(2);
        driver.element().typeAppend(limitinput,String.valueOf(num1+1));


        actions.doubleClick(driver.getDriver().findElement(inputSellWhen)).perform();


        sleep(2);
        driver.element().typeAppend(inputSellWhen,"4");
//        driver.element().type(inputSellWhen,"14");
//        webClick(selectValidityType);
        WebElement body = driver.getDriver().findElement(By.tagName("body"));
        body.click();
        sleep(1);

        webClick(tradePlaceOrderWithBuy);
        webClick(confirmBuyOrder);
//        if (driver.element().isElementDisplayed(orderSuccestOast)) {
//            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
//        }else {
//            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
//        }
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccestOast));
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "Buy Order Passed with Normal Successfully");
        } catch (TimeoutException e) {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in Buy Order Passed with Normal: Success toast not found");
        }
    }

    public void validateTradeViewAfterStockSelectionForStopLossOrderType(){
        validateElement(orderTypeDrpDwn,"order type");
        webClick(orderTypeDrpDwn);
        System.out.printf("===================================================================================================================");
        System.out.println(driver.getDriver().getPageSource());
        System.out.printf("===================================================================================================================");

        validateElement(stopLoss,"conditional drop down value");
        webClick(stopLoss);

        validateElement(quantity,"Present quantity - ");
        validateElement(amountTab,"Present amountTab - ");
        validateElement(market,"Present market - ");
        validateElement(limit,"Present limit - ");
        webClick(increaseQuanity);
//        for(int i =0;i<13;i++){
//            webClick(increaseMarket);
//        }
//
//        driver.element().type(inputSellWhen,"14");
//        webClick(selectValidityType);
//
//
//        webClick(tradePlaceOrderWithBuy);
//        webClick(confirmBuyOrder);
//        if (driver.element().isElementDisplayed(orderSuccestOast)) {
//            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
//        }else {
//            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
//        }
//    }
        String Range = driver.getDriver().findElement(limitRange).getText();

        String regex = "(\\d+\\.\\d+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(Range);
        double num1 = 0.0;
        double num2 = 0.0;
        if (matcher.find()) {
            num1 = Double.parseDouble(matcher.group(1));
        }
        if (matcher.find()) {
            num2 = Double.parseDouble(matcher.group(1));
        }

//        for(int i =0;i<13;i++){
//            webClick(increaseLimit);
//        }

        Actions actions = new Actions(driver.getDriver());

        By limitinput = By.xpath("//input[@value='0.00']");

        actions.doubleClick(driver.getDriver().findElement(limitinput)).perform();


        sleep(2);
        driver.element().typeAppend(limitinput,String.valueOf(num1+1));


        actions.doubleClick(driver.getDriver().findElement(inputSellWhen)).perform();


        sleep(2);
        driver.element().typeAppend(inputSellWhen,"1");
//        driver.element().type(inputSellWhen,"14");
//        webClick(selectValidityType);
        WebElement body = driver.getDriver().findElement(By.tagName("body"));
        body.click();
        sleep(1);

        webClick(tradePlaceOrderWithBuy);
        webClick(confirmBuyOrder);
//        if (driver.element().isElementDisplayed(orderSuccestOast)) {
//            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
//        }else {
//            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
//        }
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccestOast));
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "Buy Order Passed with Normal Successfully");
        } catch (TimeoutException e) {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in Buy Order Passed with Normal: Success toast not found");
        }
    }
    public void validateQuantityFunctionality(){

        validateElement(quantity,"Present quantity - ");
        int availableStocksQuantity=Integer.parseInt(driver.getDriver().findElement(availableStocks).getText());
        driver.element().type(quantityInput,availableStocksQuantity+1+"");

        if(driver.element().isElementDisplayed(quantityMoreErrorMessage)){
            driver.element().type(quantityInput,"1");
            ReportManager.LogResult("micPass", "validateQuantityFunctionality", "verified Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "validateQuantityFunctionality", "not verified");
        }
    }

    public void validateAmountFunctionality(){
        String amountStocks=driver.getDriver().findElement(amountOfStocks).getText();
        driver.element().type(quantityInput,"1");
        validateElement(amountTab,"Present amountTab - ");
        webClick(amountTab);
        String calculatedAmount=driver.getDriver().findElement(quantityInput).getText();
        if(amountStocks.contains(calculatedAmount)){
            ReportManager.LogResult("micPass", "validateAmountFunctionality", "verified Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "validateAmountFunctionality", "not verified");
        }

    }

    public void validateMarketFunctionality() {
        completeBuyWithoutToast();
        confirmOrderForBuySell();
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccestOast));
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
        } catch (TimeoutException e) {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
        }
//        if (driver.element().isElementDisplayed(orderSuccestOast)) {
//            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
//        } else {
//            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
//        }
    }

    public void completeBuyWithoutToast() {
        driver.element().scrollToElement(market);
        webClick(market);
        ReportManager.LogResult("micPass", "Market Clicked", "Click Sucessfully");

        sleep(2);
        driver.element().scrollToElement(increaseQuanity);
        webClick(increaseQuanity);
        for (int i = 0; i < 11; i++) {
//            if(){
//
//            }
            webClick(increaseMarket);
        }
        ReportManager.LogResult("micPass", "Quanity Clicked", "Click Sucessfully");

        sleep(2);
        webClick(tradePlaceOrderWithBuy);
        ReportManager.LogResult("micPass", "Order Place Clicked", "Click Sucessfully");


    }

    public void selectBasketForOrder(String basketName){
        driver.element().scrollToElement(increaseQuanity);
        webClick(increaseQuanity);
        webClick(basketIcon);
By selectBasket = By.xpath("//p[text()='"+basketName+"']/following-sibling::button");

        webClick(selectBasket);

    }


    public void confirmOrderForBuySell(){
        sleep(2);
        webClick(confirmBuyOrder);
    }
    public void validateLimitFunctionality(){
        driver.getDriver().findElement(quantityInput).sendKeys("1");
        String Range = driver.getDriver().findElement(limitRange).getText();

        String regex = "(\\d+\\.\\d+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(Range);
        double num1 = 0.0;
        double num2 = 0.0;
        if (matcher.find()) {
            num1 = Double.parseDouble(matcher.group(1));
        }
        if (matcher.find()) {
            num2 = Double.parseDouble(matcher.group(1));
        }
        driver.element().click(limit);
        ReportManager.LogResult("micPass", "limit Clicked", "Click Sucessfully");

//        Double RangeShow = Double.parseDouble(driver.element().getText(limitValue));
        WebDriver webDriver = driver.getDriver();

        Actions actions = new Actions(webDriver);

        By limitinput = By.xpath("(//input)[3]");

        actions.doubleClick(webDriver.findElement(limitinput)).perform();


        sleep(2);
        driver.element().typeAppend(limitinput,String.valueOf(num1+((num2-num1)/2)+1));
        ReportManager.LogResult("micPass", "limit value set", "value Set Sucessfully");

        enterOTPInBuyWorkflow();

        webClick(confirmBuyOrder);
        ReportManager.LogResult("micPass", "Confirm Order Clicked", "Click Sucessfully");
//        if (driver.element().isElementDisplayed(orderSuccestOast)) {
//            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
//        }else {
//            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
//        }
        WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Order successfully placed']")));
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "Buy Order Passed with Normal Successfully");
        } catch (TimeoutException e) {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in Buy Order Passed with Normal: Success toast not found");
        }

    }

    private void enterOTPInBuyWorkflow() {
        String originalTab = driver.getDriver().getWindowHandle();
        webClick(tradePlaceOrderWithBuy);
        sleep(3);
        Set<String> allTabs = driver.getDriver().getWindowHandles();
        if(allTabs.size()>1){
            for(String tab:allTabs){
                if(!tab.equalsIgnoreCase(originalTab)){
                    driver.getDriver().switchTo().window(tab);
                    ReportManager.LogResult("micPass", "Tab Navigation Happen", "Navigation Sucessfully");
                }
            }
            driver.element().typeAppend(By.xpath("//input[@name='otp']"), "000000");
            ReportManager.LogResult("micPass", "type Otp text field", "OTP text field typed Sucessfully");
            webClick(By.xpath("//input[@type='submit']"));
            ReportManager.LogResult("micPass", "Click OTP validate", "Click Sucessfully");
            sleep(5);
            Set<String> allTabsNew = driver.getDriver().getWindowHandles();
            for(String tab:allTabsNew){
                driver.getDriver().switchTo().window(tab);
                ReportManager.LogResult("micPass", "Tab Navigation Happen", "Navigation Sucessfully");
                break;
            }
        }
        ReportManager.LogResult("micPass", "Buy Clicked", "Click Sucessfully");
        sleep(5);
    }

    public void validateValidityFunctionality() {
        driver.element().click(market);
        driver.element().click(increaseQuanity);
        for (int i = 0; i < 11; i++) {
            driver.element().click(increaseMarket);
        }
//        driver.element().click(selectValidityType);
//        WebElement dropdown = driver.getDriver().findElement(selectValidityType);
//        Select select = new Select(dropdown);
//        select.selectByVisibleText("Till Date");

//        driver.element().click(tradePlaceOrderWithBuy);

        enterOTPInBuyWorkflow();

        driver.element().click(confirmBuyOrder);
        if (driver.element().isElementDisplayed(orderSuccestOast)) {
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
        }
    }

    public void validateBuyOrderOptionFunctionality() {
        driver.element().click(buyButton);
        driver.element().click(market);
        driver.element().click(increaseQuanity);
        for (int i = 0; i < 11; i++) {
            driver.element().click(increaseMarket);
        }
//        driver.element().click(selectOrderType);
//        WebElement dropdown = driver.getDriver().findElement(selectOrderType);
//        Select select = new Select(dropdown);
//        System.out.println(select.getOptions());
//        select.selectByVisibleText("Till Date");

//        driver.element().click(tradePlaceOrderWithBuy);
        enterOTPInBuyWorkflow();
        driver.element().click(confirmBuyOrder);
        if (driver.element().isElementDisplayed(orderSuccestOast)) {
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
        }
    }

    public void validateSellOrderOptionFunctionality() {
        driver.element().click(buyButton);
        driver.element().click(market);
        driver.element().click(increaseQuanity);
        for (int i = 0; i < 11; i++) {
            driver.element().click(increaseMarket);
        }
//        driver.element().click(selectOrderType);
//        WebElement dropdown = driver.getDriver().findElement(selectOrderType);
//        Select select = new Select(dropdown);
//        System.out.println(select.getOptions());
//        select.selectByVisibleText("Till Date");

//        driver.element().click(tradePlaceOrderWithBuy);
        enterOTPInBuyWorkflow();

        driver.element().click(confirmBuyOrder);
        if (driver.element().isElementDisplayed(orderSuccestOast)) {
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
        }
    }



    public void tradeView(){
        validateElement(tradeTitle,"Present tradeTitle - ");
        validateElement(fundDetail,"Present fundDetail - ");
        validateElement(portfolioSelect,"Present portfolioSelect - ");
//        validateElement(portfolioCurrentSelect,"Present portfolioCurrentSelect - ");
        validateElement(ammount,"Present ammount - ");
        validateElement(placeOrderButton,"Present placeOrderButton - ");
    }



    public void clickOrderType(String orderType){
        webClick(selectOrderType);

        if(orderType.equalsIgnoreCase("Conditional")){
            webClick(conditionalTradeOrder);
        }else if(orderType.equalsIgnoreCase("Deferred")){
            webClick(deferredTradeOrder);
        }else if(orderType.equalsIgnoreCase("Stop Loss")){
            webClick(stopLossSellOrder);

        }else if(orderType.equalsIgnoreCase("Take Profit")){
            webClick(takeProfitSellOrder);

        }


    }

    public void tradeViewMonthlyView(){
        validateElement(tradeMonthlyInvestInput,"Present tradeMonthlyInvestInput - ");
        validateElement(tradeMonthlyInvestselectDate,"Present tradeMonthlyInvestselectDate - ");
        validateElement(tradeMonthlyInvesthalfYear,"Present tradeMonthlyInvesthalfYear - ");
        validateElement(tradeMonthlyInvestFullYear,"Present tradeMonthlyInvestFullYear - ");
        validateElement(tradeMonthlyInvestFullAndHalfYear,"Present tradeMonthlyInvestFullAndHalfYear - ");
        validateElement(tradeMonthlyInvestTwoYear,"Present tradeMonthlyInvestTwoYear - ");
    }

    public void selectDividentFund(){
        webClick(fundsDividends);
    }
    public void selectTradeValueForInvestment(){

        webClick(selectPortFolios);
        ReportManager.LogResult("micPass", "Portfolio Selection Clicked", "Click Sucessfully");

        webClick(firstPortFolio);
        ReportManager.LogResult("micPass", "First Portfolio Selection Clicked", "Click Sucessfully");

        webClick(tradePortfolioConfirm);
        ReportManager.LogResult("micPass", "Portfolio Confirm Clicked", "Click Sucessfully");

        webClick(selectSourceOfCash);
        ReportManager.LogResult("micPass", "Source of Cash Clicked", "Click Sucessfully");

        webClick(arcWallet);
        ReportManager.LogResult("micPass", "Arc Wallet Clicked", "Click Sucessfully");

        webClick(tradeConfirmSource);
        ReportManager.LogResult("micPass", "Trade Confirm Clicked", "Click Sucessfully");

        webClick(tradePlaceOrder);
        ReportManager.LogResult("micPass", "Place Order Clicked", "Click Sucessfully");



    }

    public void selectSellReason(){

        webClick(dropdown);
        webClick(checkBox);
        webClick(confirm);


    }

    public void selectTradeValueForInvestmentForReInvesment(String amountValue){

        webClick(selectPortFolios);
        webClick(firstPortFolio);
        webClick(tradePortfolioConfirm);
        webClick(selectSourceOfCash);
        webClick(arcWallet);
        webClick(tradeConfirmSource);
//        driver.element().clear(amount);

//        driver.element().typeAppend(amount,amountValue);
        driver.element().scrollToElement(tradeReInvest);

        webClick(tradeReInvest);
        WebElement input = driver.getDriver().findElement(By.xpath("//label[contains(text(),'Amount')]/following-sibling::div//input"));
        ( (JavascriptExecutor)driver.getDriver()).executeScript("arguments[0].value = arguments[1];",input
                ,"1");
        webClick(By.xpath("//label[contains(text(),'Amount')]/following-sibling::div/button[2]"));

        webClick(tradePlaceOrder);
        webClick(confirmtrade);
        webClick(confirmOrderButton);
    }


    public void selectTradeValueForInvestmentForAutoSubscribe(String amountValue){

        webClick(selectPortFolios);
        ReportManager.LogResult("micPass", "Portfolio Selection Clicked", "Click Sucessfully");

        webClick(firstPortFolio);
        ReportManager.LogResult("micPass", "First Portfolio Selection Clicked", "Click Sucessfully");

        webClick(tradePortfolioConfirm);
        ReportManager.LogResult("micPass", "Portfolio Confirm Clicked", "Click Sucessfully");

        webClick(selectSourceOfCash);
        ReportManager.LogResult("micPass", "Source of cash Clicked", "Click Sucessfully");

        webClick(arcWallet);
        ReportManager.LogResult("micPass", "ARC wallet Clicked", "Click Sucessfully");

        webClick(tradeConfirmSource);
        ReportManager.LogResult("micPass", "Confirm source Clicked", "Click Sucessfully");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.element().scrollToElement(tradeMonthlyInvest);
        WebElement input = driver.getDriver().findElement(By.xpath("//label[contains(text(),'Amount')]/following-sibling::div//input"));
        ( (JavascriptExecutor)driver.getDriver()).executeScript("arguments[0].value = arguments[1];",input
                ,amountValue);
//        (driver.getDriver()).findElement(By.xpath("//label[contains(text(),'Amount')]/following-sibling::div//input")).clear();
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        (driver.getDriver()).findElement(By.xpath("//label[contains(text(),'Amount')]/following-sibling::div//input")).sendKeys(amountValue);
//        driver.element().typeAppend(amount,"1.00");
        webClick(tradeMonthlyInvest);
        ReportManager.LogResult("micPass", "Monthly Invest Clicked", "Click Sucessfully");

        webClick(conditionExpiryDate);
        ReportManager.LogResult("micPass", "ConditionExpiryDate Clicked", "Click Sucessfully");

        //TODo
//        webClick(By.xpath("//button[contains(text(),'20')]"));
        webClick(By.xpath("//div[contains(text(),'15')]"));
        webClick(By.xpath("//div[contains(text(),'Save')]"));
        ReportManager.LogResult("micPass", "Day Clicked", "Click Sucessfully");

        webClick(tradePlaceOrder);
        ReportManager.LogResult("micPass", "Trade Place Order Clicked", "Click Sucessfully");

//        webClick(By.id("if-trade-risk-order-acknowledge-and-subscribe-button"));

        webClick(By.id("if-trade-confirm-order-risk-checkBox"));
        ReportManager.LogResult("micPass", "Ack popup  Clicked", "Click Sucessfully");

//        webClick(confirmtrade);
//        ReportManager.LogResult("micPass", "Confirm Clicked", "Click Sucessfully");

        webClick(confirmOrderButton);
        ReportManager.LogResult("micPass", "Confirm order Clicked", "Click Sucessfully");


    }

    public void cancelBuyStock() throws InterruptedException {
//        validateElement(quantity,"Present quantity - ");
        validateElement(amountTab,"Present amountTab - ");
        validateElement(market,"Present market - ");
        validateElement(limit,"Present limit - ");
        webClick(increaseQuanity);
        webClick(market);
        for(int i =0;i<11;i++){
            webClick(increaseMarket);
        }
        driver.element().isElementDisplayed(selectValidityType);
        Thread.sleep(3000);
//        webClick(tradePlaceOrderWithBuy);
        enterOTPInBuyWorkflow();
        Thread.sleep(3000);
        webClick(cancelBuyOrder);
    }

    public void validateInactiveBuyStock(){
        driver.element().isElementDisplayed(tradePlaceOrderWithBuy);
        if (driver.element().isElementClickable(tradePlaceOrderWithBuy)){
            ReportManager.LogResult("micFail", "Validate Inactive Buy Stock", "\"Error - Buy Stock button shouldn't active");
        }else {
            ReportManager.LogResult("micPass", "Validate Inactive Buy Stock", "Buy Stock button shouldn't active");
        }
    }

    /*public void validateTradeViewAfterLimitSelection(){
        validateElement(quantity,"Present quantity - ");
        validateElement(amountTab,"Present amountTab - ");
        validateElement(market,"Present market - ");
        validateElement(limit,"Present limit - ");
        webClick(limit);
        String Range = driver.element().getText(limitRange);
        if ()
            webClick(increaseQuanity);
        for(int i =0;i<2;i++){
            webClick(increaseMarket);
        }
//        webClick(selectValidityType);

        webClick(tradePlaceOrderWithBuy);
        webClick(confirmBuyOrder);
        if (driver.element().isElementDisplayed(orderSuccestOast)) {
            ReportManager.LogResult("micPass", "Buy Order Passed with Normal", "\"Buy Order Passed with Normal Sucessfully");
        }else {
            ReportManager.LogResult("micFail", "Click on Buy Order Passed with Normal", "Error in \"Buy Order Passed with Normal");
        }
    }*/

    private By successToast = By.xpath("//div[contains(text(),'Success!')]");


    public void completeStopLossSellOrder(){
        webClick(increaseQuanity);

        for(int i =0;i<3;i++){
            webClick(increaseMarket);

        }
        for(int i =0;i<3;i++){
            webClick(increaseSellWhen);
        }

//        webClick(selectValidityType);

//        webClick(tradePlaceOrderWithBuy);
        enterOTPInBuyWorkflow();
        webClick(confirmBuyOrder);
        driver.element().isElementDisplayed(orderSuccestOast);
    }

    public void confirmOrder(){
//        webClick(tradePlaceOrderWithBuy);
        enterOTPInBuyWorkflow();
        webClick(confirmBuyOrder);
        driver.element().isElementDisplayed(orderSuccestOast);
    }
    public void completeTakeProfitSellOrder(){
        webClick(increaseQuanity);
        for(int i =0;i<8;i++){
            webClick(increaseMarket);
        }
        String Range = driver.getDriver().findElement(limitRange).getText();

        String regex = "(\\d+\\.\\d+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(Range);
        double num1 = 0.0;
        double num2 = 0.0;
        if (matcher.find()) {
            num1 = Double.parseDouble(matcher.group(1));
        }
        if (matcher.find()) {
            num2 = Double.parseDouble(matcher.group(1));
        }
        driver.element().click(limit);
        ReportManager.LogResult("micPass", "limit Clicked", "Click Sucessfully");

//        Double RangeShow = Double.parseDouble(driver.element().getText(limitValue));
        WebDriver webDriver = driver.getDriver();

        Actions actions = new Actions(webDriver);

        By limitinput = By.xpath("(//input)[4]");

        actions.doubleClick(webDriver.findElement(limitinput)).perform();


        sleep(2);
        driver.element().typeAppend(limitinput,String.valueOf(num2+1));

//        webClick(selectValidityType);

//        webClick(tradePlaceOrderWithBuy);
        enterOTPInBuyWorkflow();
        webClick(confirmBuyOrder);
        driver.element().isElementDisplayed(orderSuccestOast);

    }

    public void validateErrorToast(){
        try {
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'stock is not in Tadawul sharia list')]")
            ));
            ReportManager.LogResult("micPass", "Error msg shown", "Error msg shown");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error msg not shown", "Error msg not shown");
        }
//        if(driver.element().isElementDisplayed(By.xpath("//div[contains(text(),' this stock is not in Tadawul sharia list.')]"))){
//            ReportManager.LogResult("micPass", "Error msg shown", "\"Error msg shown");
//
//        }else{
//            ReportManager.LogResult("micFail", "Error msg shown Not shown", "Error msg shown Not shown");
//
//        }

    }

    public void selectDifferntHoldingForSell(){
        webClick(By.xpath("//p[contains(text(),'Select holding source for sell and transfer')]/parent::div/div"));
        webClick(By.xpath("(//label[contains(text(),'Select Portfolio to Allocate')]/parent::div/parent::div//p[contains(text(),'Stocks')])[2]/parent::div"));
        webClick(By.xpath("//button[contains(text(),'Confirm')]"));
     }

     public void setIncreaseQuanity(){
        webClick(increaseQuanity);
     }

     public void validateNonShariaaErrorMessage(){
         WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10));
         wait.until(ExpectedConditions.visibilityOfElementLocated(nonShariaaErrorMessage));
        validateElement(nonShariaaErrorMessage,"nonShariaaErrorMessage is verified for non sharia error message");
     }

    public void validateBuybutton(){

        if (!driver.element().isElementDisplayed(tradePlaceOrderWithBuy)){
            ReportManager.LogResult("micFail", "Validate Buy Stock is present", "Error - Buy Stock button is present");
        }else {
            ReportManager.LogResult("micPass", "Validate Buy Stock is not present", "Buy Stock button is not present");
        }


    }
}
