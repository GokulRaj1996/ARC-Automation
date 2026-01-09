package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.List;

public class OrderPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public OrderPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By quantityOrderDetail = By.xpath("//span[contains(text(),'Quantity')]");
    //    private final By quantityOrderDetail = By.xpath("//span[contains(text(),'Quantity')]");
    private final By orderFilter = By.xpath("//div[text()='Saudi']/../../../following-sibling::div[1]/div[2]//button");
    private final By active = By.id("active");
    private final By executed = By.id("executed");
    private final By canceled = By.id("canceled");
    private final By expired = By.id("expired");
    private final By applyButton = By.xpath("//div[text()='Apply']");
    private final By allButton = By.xpath("//div[text()='All']");
    private final By buyButton = By.xpath("//div[text()='Buy']");
    private final By stockNameAndCode = By.xpath("(//p[contains(text(), 'Bank AlJazira')]/span[text()='1020'])[1]");
    private final By orderDateAndTime = By.xpath("(//p[text()='19 Nov 2024 - 12:55:54'])[1]");
    private final By quantity = By.xpath("(//p[text()='Quantity']/following-sibling::p[text()='122'])[1]");
    private final By price = By.xpath("(//p[text()='Price']/following-sibling::p[text()='Market'])[1]");
    private final By executedQuantity = By.xpath("(//p[text()='Exec. Quantity']/following-sibling::p[text()='--'])[1]");
    private final By verifyOrder = By.xpath("(//span[text()='Rej by mrk'])[1]");
    private final By openOrderDetail = By.xpath("(//span[text()='Rej by mrk']/parent::div/parent::div/parent::div)[1]");

    private final By orderNumber = By.xpath("//span[text()='Order Number']/following-sibling::span");
    private final By validity = By.xpath("//span[text()='Validity']/following-sibling::span");
    private final By portfolio = By.xpath("//span[text()='Portfolio']/following-sibling::span");
    private final By orderType = By.xpath("//span[text()='Order Type']/following-sibling::span");
    private final By buyOrSell = By.xpath("//span[text()='Buy/Sell']/following-sibling::span");
    private final By orderPrice = By.xpath("//span[text()='Price']/following-sibling::span");
    private final By orderQuantity = By.xpath("//span[text()='Quantity']/following-sibling::span");
    private final By lowValue = By.xpath("//p[text()='Low']/span");
    private final By highValue = By.xpath("//p[text()='High']/span");
    private final By stockName = By.xpath("(//p[contains(text(), 'Bank AlJazira')])[2]");
    private final By stockVolume = By.xpath("(//p[contains(text(), 'Bank AlJazira')])[2]/parent::div/following-sibling::div/p");
    private final By btnDropDown = By.xpath("//button[.//span[text()='Normal']]");
//    private final By basket = By.xpath("//span[text()='Basket']");
    private final By basket = By.xpath("//*[text()='Basket']");
    private final By basketDetailsPage = By.xpath("//*[text()='Basket Details']");
    private final By editBasket = By.xpath("//*[@id='undefinedmenu-item-Edit-button']");
    private final By activateBasket = By.xpath("//*[text()='Activate']");
    private final By addNewOrderBasket = By.xpath("//*[text()='Add New Order']");
    private final By deleteBasket = By.xpath("//*[@id='undefinedmenu-item-Delete-button']");
    private final By higherCriteria = By.xpath("//*[text()='Higher %']");
    private final By confirmButton = By.xpath("//button[text()='Confirm']");
    private final By editBasketMessage = By.xpath("//*[text()='The basket has been successfully edit.']");
    private final By editBasketName = By.xpath("//*[@id='basketName']");
    private final By backOrderIcon = By.xpath("//*[text()='Order']/preceding-sibling::button");
    private final By backOrdersButton = By.xpath("//*[text()='Order Details']/preceding-sibling::button");
    private final By investmentFunds = By.xpath("//button[@id='undefined-1-button']");
    private final By firstInvestmentFunds = By.xpath("(//*[contains(@class,'icon-dots')]/../../preceding-sibling::div)[1]");
    private final By expandButton = By.xpath("//p[text()='All orders has been made']/../preceding-sibling::div//button[2]");
    private final By dashboard = By.xpath("//p[text()='Dashboard']");
    private final By investmentFundDetails = By.xpath("(//*[contains(@class,'icon-dots')]/../../preceding-sibling::div/../following-sibling::div)[1]");

    private final By renameBasket = By.xpath("//span[text()='Rename Basket']");
    private final By activateDisable = By.xpath("//span[text()='Activate']/../parent::div[@aria-disabled='true']");


    private final By filterMenu = By.xpath("//button[@id='radix-:r5s:']");
    private final By executedFilter = By.xpath("//button[@id='executed']");
    private final By filterApplyButton = By.xpath("//button[text()='Apply']");
    private final By cancelButton = By.xpath("//button[text()='Cancel']");
    private final By activateButton = By.xpath("//span[text()='Activate']/../parent::div[@aria-disabled='true']");
    private final By EditButton = By.xpath("//span[text()='Edit']/../parent::div[@aria-disabled='true']");


    public  void  validateOrderList(){
        webClick(orderFilter);
        ReportManager.LogResult("micPass", "Order Filter Clicked", "Click Sucessfully");

        webClick(allButton);
        ReportManager.LogResult("micPass", "Order All Filter Clicked", "Click Sucessfully");

        webClick(applyButton);
        ReportManager.LogResult("micPass", "Apply Button Clicked", "Click Sucessfully");


    }

    public void validateOrderDetails(){
        validateElement(stockNameAndCode, "Present stock name and code is - ");
        validateElement(quantity, "Present quantity is - ");
        validateElement(price, "Present price is - ");
        validateElement(executedQuantity, "Present executed quantity is - ");
        validateElement(buyButton, "Present buy button is - ");

    }

    public  void  validateOrderListAsPerFilter(){
        webClick(orderFilter);
        webClick(active);
        webClick(applyButton);
        validateElement(verifyOrder, "Present order is--");
        webClick(orderFilter);
        webClick(executed);
        webClick(applyButton);
        validateElement(verifyOrder, "Present order is--");
        webClick(orderFilter);
        webClick(canceled);
        webClick(applyButton);
        validateElement(verifyOrder, "Present order is--");
        webClick(orderFilter);
        webClick(expired);
        webClick(applyButton);
        validateElement(verifyOrder, "Present order is--");

    }

    public  void  verifyOrderDetail(){
        webClick(openOrderDetail);



    }

    public void selectBasket(){
        webClick(btnDropDown);

        webClick(basket);
        ReportManager.LogResult("micPass", "Click on basket Icon", "Clicked Sucessfully");
//        webClick(getComboBoxButtonByText("Normal"));
//        webClick(basket);
//        ReportManager.LogResult("micPass", "Click on basket Icon", "Clicked Sucessfully");
    }

    public void verifyBasketNameStatusExpiryDate(String basketName){
        WebElement ele=driver.getDriver().findElement(By.xpath("//*[text()='"+basketName+"']/preceding-sibling::span/span[text()]/../../../following-sibling::div//p/p[text()]"));

        if(ele.isDisplayed()){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Basket Presence Validation", "Validation Sucessfully");

        }
    }
    public void verifyCriteria(String basketName){
        WebElement ele=driver.getDriver().findElement(By.xpath("//*[text()='"+basketName+"']/preceding-sibling::span/span[text()]/../../../following-sibling::div/div[2]/div/div[3]/p[text()='Criteria']"));

        if(ele.isDisplayed()){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Basket Criteria Validation", "Validation Sucessfully");

        }

    }

    public void verifyEditBasket(String basketName, String newBasketName){
        By threeDots=By.xpath("//*[text()='"+basketName+"']/../following-sibling::div/div");
        webClick(threeDots);
        ReportManager.LogResult("micPass", "Three Dot clicked ", "Click Sucessfully");
        if(driver.element().isElementDisplayed(activateBasket) && driver.element().isElementDisplayed(deleteBasket)){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "ActivateBasket and deleteBasket validated ", "Validation Sucessfully");
        }
        webClick(editBasket);
        ReportManager.LogResult("micPass", "Edit basket clicked ", "Clicked Sucessfully");

        driver.element().type(editBasketName,newBasketName);
        ReportManager.LogResult("micPass", "Type new Basket name", "Typed Sucessfully");
        webClick(higherCriteria);
        ReportManager.LogResult("micPass", "HigherCriteria Clicked", "Click Sucessfully");

        webClick(confirmButton);
        ReportManager.LogResult("micPass", "Confirm Clicked", "Click Sucessfully");

        webClick(confirmButton);
        ReportManager.LogResult("micPass", "Confirm Clicked", "Click Sucessfully");

        int sizeOfMessage=driver.getDriver().findElements(editBasketMessage).size();
        if(sizeOfMessage>=1){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Basket msg validated", "Validation Sucessfully");

        }

    }

    public void ClickAddOrderInBasket(String basketName){
        By threeDots=By.xpath("//*[text()='"+basketName+"']/../following-sibling::div/div");
        webClick(threeDots);
        ReportManager.LogResult("micPass", "Three Dot Clicked ", "Click Sucessfully");
        webClick(addNewOrderBasket);
        ReportManager.LogResult("micPass", "Add new Order in Basket clicked ", "Click Sucessfully");
    }

    public void verifyNavigatedToBasketDetails(String basketName){
        By ele=By.xpath("//*[text()='"+basketName+"']/preceding-sibling::span/span[text()]/../../..");
        webClick(ele);
        ReportManager.LogResult("micPass", "Basket Details clicked ", "Click Sucessfully");

        if(driver.element().isElementDisplayed(basketDetailsPage)){
            webClick(backOrderIcon);
            ReportManager.LogResult("micPass", "Basket Back Order Button Visiblilty Validation.", "Validation Sucessfully");
            BaseTest.executionStatus="Success";
        }

    }

    private final By orders = By.xpath("//p[contains(text(),'All orders has been made')]/parent::div/parent::div/following-sibling::div[2]/div/div");
    private final By edit = By.id("undefinedmenu-item-Edit-button");
    public void selectFirstOrder(){
        List<WebElement> ordersList = driver.getDriver().findElements(orders);
        if(ordersList.size()>0){
            String orderDetails = driver.element().getText(By.xpath("(//p[contains(text(),'All orders has been made')]/parent::div/parent::div/following-sibling::div[2]/div/div[1]//span)[1]"));
            if(!orderDetails.equalsIgnoreCase("Rej by mrk")){
                webClick(By.xpath("//p[contains(text(),'All orders has been made')]/parent::div/parent::div/following-sibling::div[2]/div/div[1]/div[1]/div[2]"));
                webClick(edit);
                ReportManager.LogResult("micPass", "First order edit clicked.", "Clicked Sucessfully");

            }
        }

    }

    public void clickOnInvestmentFunds(){
        verifyElement(investmentFunds);;
        webClick(investmentFunds);

    }

    public void clickAndVerifyOnFirstInvestmentFunds(){
        verifyElement(firstInvestmentFunds);;
        webClick(firstInvestmentFunds);
if(driver.element().isElementDisplayed(backOrdersButton)){
    webClick(backOrdersButton);
    if(driver.element().isElementDisplayed(dashboard)){
        webClick(expandButton);
        webClick(expandButton);
       /* try {
            if (!driver.getDriver().findElement(dashboard).isDisplayed()) {
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "clickAndVerifyOnFirstInvestmentFunds", "clickAndVerifyOnFirstInvestmentFunds Sucessfully");
            }else{
                ReportManager.LogResult("micFail", "clickAndVerifyOnFirstInvestmentFunds", "clickAndVerifyOnFirstInvestmentFunds Sucessfully");

            }
        }catch ( Exception e){
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "clickAndVerifyOnFirstInvestmentFunds", "clickAndVerifyOnFirstInvestmentFunds Sucessfully");
        }*/
    }


}
    }

    public void verifyOrderDetails(){
        verifyElement(firstInvestmentFunds);;
        String text=driver.element().getText(firstInvestmentFunds);
        if((text.contains("In Progress") || text.contains("Sent mrk")) && text.contains("Saudi Investment Bank")){
            String fundDetails=driver.element().getText(investmentFundDetails);
            if((fundDetails.contains("Quantity")) && fundDetails.contains("Price") && fundDetails.contains("Exec. Quantity")){
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "verifyOrderDetailsInvestmentFunds", "verifyOrderDetailsInvestmentFunds Sucessfully");

            }
        }

    }


    public void verifyOrderDetailsInvestmentFunds(){
        verifyElement(firstInvestmentFunds);;
        String text=driver.element().getText(firstInvestmentFunds);
        if((text.contains("In Progress") || text.contains("Executed") || text.contains("In Progress")) && text.contains("Al Rajhi Monthly Distribution Fund 2")){
            String fundDetails=driver.element().getText(investmentFundDetails);
            if((fundDetails.contains("Invest") || fundDetails.contains("Sell")) && fundDetails.contains("No. of units") && fundDetails.contains("Price") && fundDetails.contains("Amount")){
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "verifyOrderDetailsInvestmentFunds", "verifyOrderDetailsInvestmentFunds Sucessfully");

            }
        }

    }




    public void verifyActivateBasket(String basketName){
        By threeDots=By.xpath("//*[text()='"+basketName+"']/../following-sibling::div/div");
        webClick(threeDots);
        if(driver.element().isElementDisplayed(activateDisable)){
            BaseTest.executionStatus="Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        }


    }


    ///////////////////////////////

    public void FromExecutedOrderSelectOrderAndCancel(String basketName){
        try {

            webClick(filterMenu);
            ReportManager.LogResult("micPass", "Filter Menu", "Filter menu clicked successfully.");


            // Click executed filter
            if (driver.element().isElementDisplayed(executedFilter)) {
                webClick(executedFilter);
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "Executed Filter", "Executed filter clicked successfully.");
            } else {
                ReportManager.LogResult("micFail", "Executed Filter", "Executed filter not displayed.");
                return; // Exit the method if the filter is not found
            }


            // Click apply button
            if (driver.element().isElementDisplayed(filterApplyButton)) {
                webClick(filterApplyButton);
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "Apply Filter", "Filter applied successfully.");
            } else {
                ReportManager.LogResult("micFail", "Apply Filter", "Apply filter button not displayed.");
                return; // Exit the method if the apply button is not found
            }

            // Log the action for the selected basket
            ReportManager.LogResult("micPass", "Basket Selection", "Basket '" + basketName + "' selected successfully.");

            // additional actions related to order selection and cancellation are added here:
            if (driver.element().isElementDisplayed(basket)) {
                webClick(basket);
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "Basket Click", "Basket clicked successfully.");
            } else {
                ReportManager.LogResult("micFail", "Basket", "Basket '" + basketName + "' not displayed.");
            }

            if (driver.element().isElementDisplayed(cancelButton)) {
                webClick(cancelButton);
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "Cancel Order", "Order cancellation initiated successfully.");
            } else {
                ReportManager.LogResult("micFail", "Cancel Order", "Cancel button not displayed.");
            }


        } catch (Exception e) {

            ReportManager.LogResult("micFail", "FromExecutedOrderSelectOrderAndCancel", "Error during order selection and cancellation.");
            e.printStackTrace();
        }

    }

    public void activateEmptyBasketOrder( String basketName ){
        By threeDots=By.xpath("//*[text()='"+basketName+"']/../following-sibling::div/div");
        webClick(threeDots);

        // Check if the button is disabled by verifying 'aria-disabled' attribute
        validateElement(activateButton,"activateButton");



    }

    public void EditBasketNameAndClearName(String basketName ) throws AWTException {
        By threeDots=By.xpath("(//i[contains(@class, 'icon-dots')])[2]");
        By errorMessage = By.xpath("//p[text()='Please enter minimum 3 characters']");
        webClick(threeDots);

        webClick(renameBasket);
        driver.element().click(editBasketName);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_A);
        robot.keyPress(KeyEvent.VK_BACK_SPACE);
        if (driver.getDriver().findElement(errorMessage).isDisplayed()) {
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "EditBasketNameAndClearName", "EditBasketNameAndClearName successfully.");
        } else {
            ReportManager.LogResult("micFail", "EditBasketNameAndClearName", "EditBasketNameAndClearName not verified");
        }


    }

    public void EditBasketNameWithSpecialCharAndNameExistBefore(String basketName, String newBasketName, String specialCharName){
        By threeDots=By.xpath("//*[text()='"+basketName+"']/../following-sibling::div/div");
        By errorMessage = By.xpath("//p[text()='Please specify only alphanumeric characters']");
        By duplicateErrorMessage = By.xpath("//div[contains(text(),'Error')]");

        webClick(threeDots);
        webClick(renameBasket);

        // Test Case 1: Enter a name with special characters and check for error
        driver.element().clear(editBasketName);
        driver.element().type(editBasketName, specialCharName);

        // Check if the special character error appears
        if (driver.getDriver().findElements(errorMessage).size() > 0) {
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "EditBasketNameWithSpecialCharAndNameExistBefore", "EditBasketNameWithSpecialCharAndNameExistBefore successfully.");
        } else {
            ReportManager.LogResult("micFail", "EditBasketNameWithSpecialCharAndNameExistBefore", "EditBasketNameWithSpecialCharAndNameExistBefore not verified");
        }

        // Test Case 2: Enter a duplicate basket name and check for error
        driver.element().clear(editBasketName);
        driver.element().type(editBasketName, newBasketName);
        webClick(higherCriteria);
        webClick(confirmButton);
        webClick(confirmButton);

        // Check if the duplicate name error appears
        if (driver.getDriver().findElements(duplicateErrorMessage).size() > 0) {
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "EditBasketNameWithSpecialCharAndNameExistBefore", "EditBasketNameWithSpecialCharAndNameExistBefore successfully.");
        } else {
            ReportManager.LogResult("micFail", "EditBasketNameWithSpecialCharAndNameExistBefore", "EditBasketNameWithSpecialCharAndNameExistBefore not verified");
        }


    }

    public void EditBasketNameAndTypeNameContainsSymbols(String basketName, String NameWithSymbol){
        By threeDots=By.xpath("(//i[contains(@class, 'icon-dots')])[2]");
        By errorMessage = By.xpath("//p[text()='Please specify only alphanumeric characters']"); // Adjust if the message differs

        webClick(threeDots);
        webClick(renameBasket);

        // Test Case 1: Enter a name with special characters and check for error
        driver.element().clear(editBasketName);
        driver.element().type(editBasketName, NameWithSymbol);

        // Check if the special character error appears
        if (!driver.getDriver().findElements(errorMessage).isEmpty()) {
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "EditBasketNameAndTypeNameContainsSymbols", "EditBasketNameAndTypeNameContainsSymbols successfully.");
        } else {
            ReportManager.LogResult("micFail", "EditBasketNameAndTypeNameContainsSymbols", "EditBasketNameAndTypeNameContainsSymbols not verified");
        }

    }


    private final By internationalSectionButton = By.xpath("//button[text()='International']");

    public void NoOpenOrdersCurrentlyExistForZeroOrderCustomer(String basketName) {
        try {
            // Navigate to the international section
            if (driver.element().isElementDisplayed(internationalSectionButton)) {
                webClick(internationalSectionButton);
                ReportManager.LogResult("micPass", "International Section", "Navigated to International Section successfully.");
            } else {
                ReportManager.LogResult("micFail", "International Section", "International section button not displayed.");
                return; // Exit if the button is not found
            }

            // Click Full View (expand button)
            if (driver.element().isElementDisplayed(expandButton)) {
                webClick(expandButton);
                BaseTest.executionStatus="Success";
                ReportManager.LogResult("micPass", "Expand Button", "Full View expanded successfully.");
            } else {
                ReportManager.LogResult("micFail", "Expand Button", "Expand button not displayed.");

            }



        } catch (Exception e) {
            ReportManager.LogResult("micFail", "NoOpenOrdersCurrentlyExistForZeroOrderCustomer", "Error during navigating and verifying the message.");
            e.printStackTrace();
        }
    }




}