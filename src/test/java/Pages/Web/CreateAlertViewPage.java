package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class CreateAlertViewPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public CreateAlertViewPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private By title = By.xpath("//p[contains(text(),'Create alert')]");
    private By backButton = By.id("alert-action-back-button");
    private By pushAlertButton = By.id("alert-message-0-button");
    private By inboxAlertButton = By.id("alert-message-1-button");
    private By emailAlertButton = By.id("alert-message-2-button");
    private By smsAlertButton = By.id("alert-message-3-button");
    private By priceAlertTypeButton = By.id("alert-type-0-button");
    private By conditionAlertButton = By.id("alert-condition-0-button");
    private By monthValidityAlertButton = By.id("alert-validity-2-button");

    private By volumeAlertTypeButton = By.id("alert-type-1-button");
    private By cancelAlertActionButton = By.id("alert-action-cancel-button");
    private By submitAlertActionButton = By.id("alert-action-submit-button");
    private By successToast = By.xpath("//div[contains(text(),'Success!')]");

    public void validateCreateAlertPopup(){
        validateElement(title,"Title is present - ");
        validateElement(backButton,"BackButton is present - ");
        validateElement(inboxAlertButton,"InboxAlertButton is present - ");
        validateElement(emailAlertButton,"EmailAlertButton is present - ");
        validateElement(smsAlertButton,"SmsAlertButton is present - ");
        validateElement(volumeAlertTypeButton,"VolumeAlertTypeButton is present - ");
        validateElement(cancelAlertActionButton,"CancelAlertActionButton is present - ");
//        validateElementClickable(cancelAlertActionButton,"CancelAlertActionButton is Clickable - ");
        validateElementClickable(volumeAlertTypeButton,"VolumeAlertTypeButton is Clickable - ");
        validateElementClickable(smsAlertButton,"SmsAlertButton is Clickable - ");
        validateElementClickable(emailAlertButton,"EmailAlertButton is Clickable - ");
        validateElementClickable(inboxAlertButton,"InboxAlertButton is Clickable - ");
    }

    public void createAlert(){
        webClick(pushAlertButton);
        ReportManager.LogResult("micPass", "Alert Push Clicked.", "Clickek Sucessfully");
        webClick(priceAlertTypeButton);
        ReportManager.LogResult("micPass", "Alert Type Clicked.", "Clickek Sucessfully");

        webClick(conditionAlertButton);
        ReportManager.LogResult("micPass", "Alert Condition Clicked.", "Clickek Sucessfully");

        webClick(monthValidityAlertButton);
        ReportManager.LogResult("micPass", "Alert Monthly Clicked.", "Clickek Sucessfully");

        webClick(submitAlertActionButton);
        ReportManager.LogResult("micPass", "Alert Submit Clicked.", "Clickek Sucessfully");


//        if (driver.element().isElementDisplayed(successToast) ) {
//            BaseTest.executionStatus = "Success";
//            ReportManager.LogResult("micPass", "Alert creation Success.", "Alert creation  Sucessfully");
//        }else {
//            BaseTest.loginStatus = false;
//            ReportManager.LogResult("micFail", "Alert creation ", "Error in Alert creation ");
//        }

    }

    public void validateEditAlert(){
        sleep(5);
       String classdata =  driver.element().getAttribute(pushAlertButton,"class");
//       if(classdata.contains("bg-chip-blue")){
//           BaseTest.executionStatus = "Success";
//           ReportManager.LogResult("micPass", "Old value selected.", "Old value selected  Sucessfully");
//       }else{
//           BaseTest.loginStatus = false;
//           ReportManager.LogResult("micFail", "Old value selected ", "Error in Old value selected ");
//       }
//        classdata =  driver.element().getAttribute(priceAlertTypeButton,"class");
//        if(classdata.contains("bg-chip-blue")){
//            BaseTest.executionStatus = "Success";
//            ReportManager.LogResult("micPass", "Old value selected.", "Old value selected  Sucessfully");
//        }else{
//            BaseTest.loginStatus = false;
//            ReportManager.LogResult("micFail", "Old value selected ", "Error in Old value selected ");
//        }
//        driver.element().scrollToElement(conditionAlertButton);
//        classdata =  driver.element().getAttribute(conditionAlertButton,"class");
//        if(classdata.contains("bg-chip-blue")){
//            BaseTest.executionStatus = "Success";
//            ReportManager.LogResult("micPass", "Old value selected.", "Old value selected  Sucessfully");
//        }else{
//            BaseTest.loginStatus = false;
//            ReportManager.LogResult("micFail", "Old value selected ", "Error in Old value selected ");
//        }
//        driver.element().scrollToElement(monthValidityAlertButton);
//        classdata =  driver.element().getAttribute(monthValidityAlertButton,"class");
//        if(classdata.contains("bg-chip-blue")){
//            BaseTest.executionStatus = "Success";
//            ReportManager.LogResult("micPass", "Old value selected.", "Old value selected  Sucessfully");
//        }
    }
//    private By priceAlertTypeButton = By.id("alert-type-3-button");
//    private By priceAlertTypeButton = By.id("alert-type-4-button");
//    private By priceAlertTypeButton = By.id("alert-type-5-button");

}
