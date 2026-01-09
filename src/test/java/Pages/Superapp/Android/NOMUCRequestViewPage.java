package Pages.Superapp.Android;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class NOMUCRequestViewPage {
    Report.ReportManager ReportManager;
    private final SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public NOMUCRequestViewPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By noRequest = By.xpath("//android.widget.TextView[@content-desc=\"No Requests\"]");
    public final static By noSubmittedRequest = By.xpath("//android.widget.TextView[@content-desc=\"No submitted requests found\"]");
    public final static By subscribe = By.id("com.alrajhicapital:id/subscribe");

    public void validateRequestView(){
        try {
            utils.waitForElementToPresent(driver, subscribe, 20);
            if (driver.element().isElementDisplayed(subscribe)) {
                if (driver.element().isElementDisplayed(subscribe)) {
                    if (driver.element().isElementClickable(subscribe)) {
                        ReportManager.LogResult("micPass", "subscribe button is visible and Clickable", "Successfully Display subscribe and its Clickable");
                    }
                } else if (driver.element().isElementDisplayed(noRequest)) {
                    ReportManager.LogResult("micPass", "noRequest text is visible", "Successfully noRequest text is visible");
                } else if (driver.element().isElementDisplayed(noSubmittedRequest)) {
                    ReportManager.LogResult("micPass", "noSubmittedRequest text is visible", "Successfully Display noSubmittedRequest");
                }
            }
            }catch(Exception e){
                ReportManager.LogResult("micFail", "Element is not visible on no request view", "Error Display no request view");
                e.printStackTrace();
            }
            BaseTest.executionStatus = "Success";
        }
    public void validateNoRequestView(){
        try {
            if (driver.element().isElementDisplayed(subscribe)) {
                if (driver.element().isElementClickable(subscribe))
                    ReportManager.LogResult("micPass", "subscribe button is visible and Clickable", "Successfully Display subscribe and its Clickable");
            }
            if (driver.element().isElementDisplayed(noRequest)) {
                ReportManager.LogResult("micPass", "noRequest text is visible", "Successfully noRequest text is visible");
            }
            if (driver.element().isElementDisplayed(noSubmittedRequest)) {
                ReportManager.LogResult("micPass", "noSubmittedRequest text is visible", "Successfully Display noSubmittedRequest");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Element is not visible on no request view", "Error Display no request view");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
    }
}

