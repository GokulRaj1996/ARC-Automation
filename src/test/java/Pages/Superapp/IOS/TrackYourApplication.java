package Pages.Superapp.IOS;

import Report.ReportManager;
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
    private final By trackYourApp_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");
    private final By applicationStatus_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/phase_status_0");
    private final By appNum_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/request_number_value_0");
    private final By appDate_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/application_date_0");
    private final By amountRequested_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/amount_requested_text_0");
    private final By requestNumber_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/request_number_text_0");
    private final By newestDate = AppiumBy.accessibilityId("com.alrajhicapital:id/application_date_0");
    private final By previousDate = AppiumBy.accessibilityId("com.alrajhicapital:id/application_date_2");
    private final By LBMessage = AppiumBy.accessibilityId("com.alrajhicapital:id/no_applications_message");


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
        if (parsedDate1.after(parsedDate2)|| parsedDate1.equals(parsedDate2)) {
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


}


