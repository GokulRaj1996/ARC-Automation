package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class NomucActivationPage {

    private final  SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public NomucActivationPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private By status_txt(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/request_status_"+index);
    }
    private By date_txt(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/request_date_"+index);
    }
    private final By subscribe = AppiumBy.accessibilityId("com.alrajhicapital:id/subscribe");
    private final By proceed = AppiumBy.accessibilityId("om.alrajhicapital:id/proceed");

    /// actions ///

    @Step("verify on request status")
    public NomucActivationPage verifyOnRequestStatus(int index) {
        driver.element().verifyThat(status_txt(index)).exists().perform();
        ReportManager.LogResult("micPass", "verify on request status", "verified Successfully");
        return this;
    }
    @Step("verify on request status")
    public NomucActivationPage verifySortingDates() throws ParseException {
        // Locate and extract date text from the UI
        String date1Text = driver.element().getText(date_txt(0));
        String date2Text = driver.element().getText(date_txt(1));

        // Define the date format (match the format of the dates in your app)
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // Example: "day-month-year"

        // Parse the dates
        Date date1 = dateFormat.parse(date1Text);
        Date date2 = dateFormat.parse(date2Text);

        if (date1.after(date2) || date1.equals(date2)) {
            System.out.println("Date1 is newer: " + date1Text);
            Assert.assertTrue(true);
        } else if (date1.before(date2)) {
            System.out.println("Date2 is newer: " + date2Text);
            Assert.fail();
        } else {
            System.out.println("Both dates are the same: " + date1Text);
        }
        ReportManager.LogResult("micPass", "verify on request status", "verified Successfully");
        return this;
    }

}
