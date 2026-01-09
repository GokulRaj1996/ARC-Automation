package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AlertViewFromSideMenuPage extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public AlertViewFromSideMenuPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By activeAlertTab = By.xpath("(//button[@id='alerts-active-button'])");
    private final By createAlertButton = By.id("alerts-create-button");
    private final By reachedAlertButton = By.id("alerts-reached-button");//button[@id='alerts-active-button']
    private final By editAlertButton = By.xpath("(//button[@id='alerts-edit-button'])");
    private final By selectAllAlertCheckBox = By.id("alerts-select-all-checkBox");
    private final By deleteAllSeleectedAlert = By.id("alerts-delete-select-all-button");
    private  By stockNumberFromAlert = By.xpath("//button[@id='alerts-close-sidebar-button']//parent::div/parent::div/following-sibling::div//p[1]/span[2]");
    private final By checkBoxForStockFromAlert = By.xpath("//button[contains(@id,'alerts-card-')]");
    private final By createAlertPopupTitle = By.xpath("//label[contains(text(),'Create alert')]");
    private final By editStockAlert = By.xpath("//*[contains(text(),'Edit')]");
    private final By deleteStockAlert = By.xpath("//*[contains(text(),'Delete')]");
    private final By deleteConfirmButton = By.xpath("//div[contains(text(),'Delete')]");
    private final By closeDeletePopup = By.id("alerts-close-delete-dialog-button");
    private By backButton = By.id("alert-action-back-button");
    private final By stockdetails = By.xpath("(//p[span[text()='RIBL']]/span/following-sibling::span[text()='1010'])[1]");
    private final By fieldname = By.xpath("//p[text()='Price']/following-sibling::p");
    private final By validity = By.xpath("//p[text()='Validity']/following-sibling::p");
    private final By validity_price = By.xpath("(//p[text()='Price']/following-sibling::p/../following-sibling::div/p[text()='Validity'])[1]");
    /////
    private final By stockListBank = By.xpath("//span[text()='Riyad Bank']");
    private final By stockListCode = By.xpath("//span[text()='Riyad Bank']/following-sibling::span[contains(., 'RIBL-1010')]");
    private final By stockProfitLossPercentage = By.xpath("//div[span[text()='Riyad Bank']]/following-sibling::div/span[contains(., '%')]");
    private final By stockAmount = By.xpath("//div[span[text()='Riyad Bank']]/following-sibling::div/p[@aria-label='Amount: 10']");
    //   private final By openAlertForm = By.xpath("(//p[@aria-label='Amount: 11']/following-sibling::button)[1]");
    private final By openAlertForm = By.xpath("(//*[contains(@id, 'alert-stock-add')])[1]");

    private final By pushAlert = By.xpath("//div[text()='Push']");
    private final By inboxAlert = By.xpath("//div[text()='Inbox']");
    private final By emailAlert = By.xpath("//div[text()='Email']");
    private final By smsAlert = By.xpath("//div[text()='SMS']");
//    private final By disableCreateAlert = By.xpath("//div[text()='Create alert' and @disabled]");
    private final By price = By.xpath("//div[text()='Price']");
    private final By volume = By.xpath("(//div[text()='Volume'])[2]");
    private final By absolutePrice = By.xpath("//div[text()='Absolute Price Variation']");
    private final By percentagePrice = By.xpath("//div[text()='Percentage Price Variation']");
    private final By conditionGreaterOrEqual = By.xpath("//div[text()='Greater or Equal \">=\"']");
    private final By conditionLessOrEqual = By.xpath("//div[text()='Less or Equal \"<=\"']");
    private final By value = By.xpath("//input[@id='alert-type-value-input']");
    private final By valueEdit = By.xpath("//input[@id='alert-edit-type-value-input']");
    private final By oneDay = By.xpath("//div[text()='One Day']");
    private final By week = By.xpath("//div[text()='Week']");
    private final By month = By.xpath("//div[text()='Month']");
    private final By specifyDay = By.xpath("//div[text()='Specify Day']");
    private final By nextMonth = By.xpath("//div[@name='next-month' and @aria-label='Go to next month']");
    private final By disabledNextMonthDate = By.xpath("//td[.//div[contains(text(), '${oneDayAfterAMonth}')]]");
    private final By disabledPreviousDate = By.xpath("//td[.//div[contains(text(), '${yesterday}')]]");
    private final By cancelAlert = By.xpath("//div[text()='Cancel' and @disabled]");


    /////
    public void clickAddIconForGivenStock(String stockNumber){
        webClick(By.id("alert-stock-add-"+stockNumber));
        if (driver.element().isElementDisplayed(backButton) ) {
            ReportManager.LogResult("micPass", "Stock selected for alert.", "Stock selected for alert. Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Stock selected for alert.", "Error inStock selected for alert..");
        }

    }

    public void editCreatedAlert(String stockNumber){

        webClick(By.xpath("(//span[contains(text(),'"+stockNumber+"')]/parent::p/parent::div/following-sibling::div[1])[1]"));
        webClick(editStockAlert);
        ReportManager.LogResult("micPass", "Edit Alert clicked.", "Clicked Sucessfully");

    }

    public void deleteCreatedAlert(String stockNumber){
        webClick(By.xpath("(//span[contains(text(),'"+stockNumber+"')]/parent::p/parent::div/following-sibling::div[1])[1]"));
        webClick(deleteStockAlert);
        ReportManager.LogResult("micPass", "Delete Alert Clicked.", "Click Sucessfully");

        sleep(1);
        webClick(deleteConfirmButton);
        ReportManager.LogResult("micPass", "Click confirm delete button.", "Click Sucessfully");


    }

    public void clickCreateAlertButton(){
        verifyElement(createAlertButton);;
        webClick(createAlertButton);
        sleep(5);
        if (driver.element().isElementDisplayed(createAlertPopupTitle) ) {

            ReportManager.LogResult("micPass", "Create new alerts click.", "Create new alerts click Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Create new alerts click..", "Error in Create new alerts click.");
        }
    }

    public void noAlertmsg(){

        if (driver.element().isElementDisplayed(getPElement("No Alerts!")) && driver.element().isElementDisplayed(getPElement("No active alerts were created")) ) {
            ReportManager.LogResult("micPass", "No Alerts.", "No Alerts. Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "No Alerts.", "Error No Alerts.");
        }

    }

    public void clickEditAlertButton(){
        verifyElement(editAlertButton);;
        webClick(editAlertButton);
        if (driver.element().isElementDisplayed(selectAllAlertCheckBox) ) {
            webClick(selectAllAlertCheckBox);

            ReportManager.LogResult("micPass", "Edit alerts click.", "Edit alerts click Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Edit alerts click..", "Error in Edit alerts click.");
        }
    }

    public void clickDeleteAlertButton(){
        /*webClick(editAlertButton);
        verifyElement(selectAllAlertCheckBox);;
        webClick(selectAllAlertCheckBox);*/
        verifyElement(deleteAllSeleectedAlert);;
        webClick(deleteAllSeleectedAlert);
        if (driver.element().isElementDisplayed(closeDeletePopup)  ) {

            ReportManager.LogResult("micPass", "Delete Selected Alert clicked", "Delete Selected Alert clicked Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Delete Selected Alert clicked", "Error in EDelete Selected Alert clicked.");
        }
    }

    public boolean isAlertVisible(String stockNumber){
        webClick(activeAlertTab);


        try{
            List<WebElement> el =   (driver.getDriver()).findElements(By.xpath("//*[@id='alerts-close-sidebar-button']//parent::div/parent::div/following-sibling::div//p[1]/span[2]"));
            return el.isEmpty();
        }catch(Exception e){
        }
        return false;
    }

    public void clickActiveAlertTab(String stockNumber){
        verifyElement(activeAlertTab);;
        webClick(activeAlertTab);
        sleep(30);
        ReportManager.LogResult("micPass", "Click Active Alert button.", "Click Sucessfully");

        try{
            List<WebElement> el =   (driver.getDriver()).findElements(By.xpath("//button[@id='alerts-close-sidebar-button']//parent::div/parent::div/following-sibling::div//p[1]/span[2]"));
            if(el.size()>1){
                stockNumberFromAlert = By.xpath("(//button[@id='alerts-close-sidebar-button']//parent::div/parent::div/following-sibling::div//p[1]/span[2])[1]");
            }
        }catch(Exception e){
        }
        if (driver.element().isElementDisplayed(stockNumberFromAlert)) {
            BaseTest.loginStatus = true;
            BaseTest.executionStatus="Success";
//            validateElementText(
//                    driver.element().getText(stockNumberFromAlert),
//                    stockNumber,
//                    "Stock Number in Alert match."
//            );
            ReportManager.LogResult("micPass", "Stock Number in Alert match under active.", "Stock Number in Alert match Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Stock Number in Alert match under active.", "Error in Stock Number in Alert match.");
        }
    }

    public void clickOnActiveButton(){
        verifyElement(activeAlertTab);;
        webClick(activeAlertTab);

    }

    public void clickOnReachedButton(){
        verifyElement(reachedAlertButton);;
        webClick(reachedAlertButton);

    }
    public void validateStockDetails(){
        verifyElement(stockdetails);;
        if (driver.element().isElementDisplayed(stockdetails)) {
            if (driver.element().isElementDisplayed(validity_price)) {

                    BaseTest.loginStatus = true;
                    ReportManager.LogResult("micPass", "Validate Stock details", "Validate Stock details Successfully");

            }
        }
        else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Validate Stock details", "Error in Validate Stock details");
        }
    }
    //////////////////////
    public void addNewAlert() {

        verifyElement(openAlertForm);;
        webClick(openAlertForm);

    }

    public void validateStockList() {
        verifyElement(stockListBank);;
        if (driver.element().isElementDisplayed(stockListBank)) {
            if (driver.element().isElementDisplayed(stockListCode)) {
                if (driver.element().isElementDisplayed(stockProfitLossPercentage)) {
                    if (driver.element().isElementDisplayed(stockAmount)) {
                        BaseTest.loginStatus = true;
                        ReportManager.LogResult("micPass", "Validate Stock list", "Validate Stock list details Successfully");
                    }
                }
            }
        } else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Validate Stock list", "Error in Validate Stock list details");
        }
    }

    public void validateModesForAlertNotification(){
        verifyElement(pushAlert);;
        if (driver.element().isElementDisplayed(inboxAlert)) {
            if (driver.element().isElementDisplayed(emailAlert)) {
                if (driver.element().isElementDisplayed(smsAlert)) {
                    BaseTest.loginStatus = true;
                    ReportManager.LogResult("micPass", "validateModesForAlertNotification", "verify Successfully");
                }
            }
        }
        else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "validateModesForAlertNotification", "not verified");
        }
    }

    public void selectMode() {
        verifyElement(pushAlert);;
        webClick(pushAlert);

//        verifyElement(inboxAlert);
//        webClick(inboxAlert);
//
//        verifyElement(emailAlert);
//        webClick(emailAlert);
//
//        verifyElement(smsAlert);
//        webClick(smsAlert);
    }

    public void disabledCreateAlert() {
        verifyElement(createAlertButton);
        WebElement createButton = driver.getDriver().findElement(createAlertButton);
        boolean isDisabled = !createButton.isEnabled()
                || createButton.getAttribute("disabled") != null
                || (createButton.getAttribute("class") != null && createButton.getAttribute("class").contains("disabled"));

        if (isDisabled) {
            ReportManager.LogResult("micPass", "Create Alert Button is Disabled", "Button is disabled as expected before filling fields");
        } else {
            ReportManager.LogResult("micFail", "Create Alert Button should be Disabled", "Button is enabled before filling fields");
        }
//        verifyElement(disableCreateAlert);;
//        validateElementIsNotClickable(disableCreateAlert, "CreateAlert");
    }

    public void clickAlertType(){
        verifyElement(price);;
        validateElementClickable(price, "Price");
        validateElementClickable(volume, "Volume");
        validateElementClickable(absolutePrice, "Absolute Price");
        validateElementClickable(percentagePrice, "Percentage Price");

    }

    public void clickMultipleAlertType(){
        verifyElement(price);;
        webClick(price);
        webClick(volume);

    }

    public void validateConditions() {
        verifyElement(conditionGreaterOrEqual);;
        if (driver.element().isElementDisplayed(conditionLessOrEqual)) {
            BaseTest.loginStatus = true;
            ReportManager.LogResult("micPass", "Validate Conditions", "Validate Conditions Are Showing");
        } else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Validate Conditions", "Error in Validate Conditions");
        }
    }

    public void clickMultipleConditions(){
        verifyElement(conditionGreaterOrEqual);;
        webClick(conditionGreaterOrEqual);
        webClick(conditionLessOrEqual);

    }

    public void value(){
        verifyElement(value);;
        driver.element().clear(value);
//        driver.element().isElementDisplayed(disableCreateAlert);
//        driver.element().click(value);
//        driver.element().type(value,"2");

    }

    public void daysValidity(){
        verifyElement(oneDay);;
        webClick(oneDay);
        if (driver.getDriver().findElement(oneDay).isEnabled()) {
            BaseTest.loginStatus = true;
            /*validateElementText(
                    driver.element().getText(specifyDay),
                    "One Day",
                    "One Day in Specify Day"
            );*/
            ReportManager.LogResult("micPass", "Days Validity", "Validate One Day");
        } else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Days Validity", "Error In Validate One Day");
        }

    }

    public void specifyValidityDate(){
        verifyElement(specifyDay);;
        webClick(specifyDay);
        webClick(nextMonth);
//        webClick(disabledNextMonthDate);

    }

    public void previousDay(){
//        verifyElement(specifyDay);;
//        webClick(specifyDay);
        webClick(disabledPreviousDate);

    }

    public void cancel(){
        verifyElement(cancelAlert);;
        webClick(cancelAlert);

    }

    public void createAlertFinal(){
        verifyElement(pushAlert);;
        webClick(pushAlert);
        webClick(price);
        webClick(conditionGreaterOrEqual);
        driver.element().type(value, "10");
        webClick(oneDay);
        webClick(createAlertButton);

    }


    public void modifyAlert(){
        verifyElement(inboxAlert);;
        driver.element().click(inboxAlert);
        ReportManager.LogResult("micPass", "Alert Inbox clicked.", "Click Sucessfully");

        driver.element().click(volume);
        ReportManager.LogResult("micPass", "Alert Volume clicked.", "Click Sucessfully");

        driver.element().click(conditionLessOrEqual);
        ReportManager.LogResult("micPass", "Alert Condition clicked.", "Click Sucessfully");

        String valueText=driver.element().getText(valueEdit);
        driver.element().type(valueEdit, "abc");

        driver.element().type(valueEdit, "10");
        ReportManager.LogResult("micPass", "Alert Value Edit clicked.", "Click Sucessfully");

        driver.element().click(week);
        ReportManager.LogResult("micPass", "Alert Week clicked.", "Click Sucessfully");

        driver.element().click(createAlertButton);
        ReportManager.LogResult("micPass", "Alert Create button clicked.", "Click Sucessfully");


    }



}
