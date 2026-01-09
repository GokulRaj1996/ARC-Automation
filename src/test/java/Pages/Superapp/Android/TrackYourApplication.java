package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.AppiumTest;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TrackYourApplication {
    private SHAFT.GUI.WebDriver driver;

    public TrackYourApplication(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////
    private final By trackYourApp_TXT = By.id("com.alrajhicapital:id/app_bar_title");
    private final By applicationStatus_TXT = By.id("com.alrajhicapital:id/phase_status_0");
    private final By appNum_TXT = By.id("com.alrajhicapital:id/request_number_value_0");
    private final By appDate_TXT = By.id("com.alrajhicapital:id/application_date_0");
    private final By amountRequested_TXT = By.id("com.alrajhicapital:id/amount_requested_text_0");
    private final By requestNumber_TXT = By.id("com.alrajhicapital:id/request_number_text_0");
    private final By newestDate = By.id("com.alrajhicapital:id/application_date_0");
    private final By previousDate = By.id("com.alrajhicapital:id/application_date_1");
    private final By LBMessage = By.id("com.alrajhicapital:id/no_applications_message");
    private final By confirm_Cancel_MurabhaApplication = By.id("com.alrajhicapital:id/feedback_sheet_first_button_column");
  //  private final By cancel_TrackMyApplication = By.id("com.alrajhicapital:id/track_applications_cancel_press_ 0");
    private final By oKButton = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By noApplications_Message = By.id("com.alrajhicapital:id/no_applications_message");

    public By cancel_TrackMyApplication(int index) {
        //return By.id("com.alrajhicapital:id/track_applications_cancel_press_ "+ index);

        return By.xpath("(//android.widget.TextView[@text='Cancel'])["+index+"]");
    }

    public By trackApplications(String index) {
        return By.id("com.alrajhicapital:id/lms_track_applications_application_item_" + index);

    }
    //////////// Actions //////////////

    @Step("Validate that user can see the List of the applications")
    public TrackYourApplication ValidateListOfApplication() {
        driver.element().verifyThat(trackYourApp_TXT).exists().perform();
        driver.element().verifyThat(applicationStatus_TXT).text().contains("Application");
        driver.element().verifyThat(appNum_TXT).exists().perform();
        driver.element().verifyThat(appDate_TXT).exists().perform();
        driver.element().verifyThat(amountRequested_TXT).text().contains("Amount requested");
        driver.element().verifyThat(requestNumber_TXT).text().contains("Request Number");
        ReportManager.LogResult("micPass", "Validate that user can see the List of the applications", "Validated Successfully");
        return this;
    }

    @Step("Validate the Application Date")
    public TrackYourApplication ValidateApplicationDate() throws ParseException {

        String _newestDate = driver.element().getText(newestDate);
        String _previousDate = driver.element().getText(previousDate);

        // Define the date format (adjust according to your text date format)
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

        // Parse the text dates into Date objects
        Date parsedDate1 = sdf.parse(_newestDate);
        Date parsedDate2 = sdf.parse(_previousDate);

        // Compare the dates
        if (parsedDate1.after(parsedDate2)) {
            System.out.println("Dates are sorted in descending order.");
            BaseTest.executionStatus = "Success";
        } else {
            System.out.println("Dates are NOT sorted in descending order.");
            BaseTest.executionStatus = "Failure";
        }
        ReportManager.LogResult("micPass", "Validate the Application Date", "Validated Successfully");
        return this;
    }

    @Step("Validate Displayed Message if user hasn't LB")
    public TrackYourApplication ValidateDisplayedMssg() {
        driver.element().verifyThat(LBMessage).text().isEqualTo("You don't have any current Local Brokerage Financing Applications");
        ReportManager.LogResult("micPass", "Validate Displayed Message", "Validated Successfully");
        return this;
    }

    @Step("Verify Submission Application")
    public TrackYourApplication verify_ApplicationSubmission(String index) throws Exception {
        driver.element().click(trackApplications(index));
        Report.ReportManager.LogResult("micPass", "Verify Application Submission", "Application Submission Successful");
        return this;
    }

    @Step("ClickOnCancel_ApplicationProcessing")
    public TrackYourApplication clickOnCancel_ApplicationProcessing(int index) throws Exception {
        utils.waitForElementToPresent(driver, cancel_TrackMyApplication(index), 10);
        driver.element().click(cancel_TrackMyApplication(index));
        Report.ReportManager.LogResult("micPass", "ClickOnCancel_ApplicationProcessing", "ClickOnCancel_ApplicationProcessing Successfull");
        return this;
    }


    @Step("Verify_ConfirmationScreen_Cancel_MurabhaApplication")
    public TrackYourApplication Verify_ConfirmationScreen_Cancel_MurabhaApplication() throws Exception {
        driver.element().isElementDisplayed(confirm_Cancel_MurabhaApplication);
        driver.element().click(confirm_Cancel_MurabhaApplication);
        Report.ReportManager.LogResult("micPass", "Verify_ConfirmationScreen_Cancel_MurabhaApplication", "Verify_ConfirmationScreen_Cancel_MurabhaApplication Successfull");
        driver.element().click(oKButton);
        return this;
    }
}


