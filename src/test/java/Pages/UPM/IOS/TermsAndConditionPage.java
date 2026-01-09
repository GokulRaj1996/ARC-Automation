package Pages.UPM.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;
import java.time.Instant;

public class TermsAndConditionPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public TermsAndConditionPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By accept_ChBox = AppiumBy.accessibilityId("com.alrajhicapital:id/upm_terms_conditions_check_box");
    private final By proceed_Btn =AppiumBy.accessibilityId("com.alrajhicapital:id/terms_conditions_confirm_button");


    /// Actions ///
    @Step("Click on Terms and Conditions CheckBox and Proceed")
    public TermsAndConditionPage AcceptTheTermsAndConditionsThenProceed() throws InterruptedException {
        Instant start = Instant.now();
        try {
            utils.tapOnElement(driver, accept_ChBox, 25);
            Report.ReportManager.LogResult("micPass", "Click on Terms and Conditions CheckBox", "Check Box clicked Successfully");
            utils.tapOnElement(driver, proceed_Btn, 3);
            Report.ReportManager.LogResult("micPass", "Click on proceed Btn", "Proceed btn clicked Successfully");
        }
        catch (Exception e) {
            System.out.println("No Terms and Condition");
        }
//        boolean eleStatus;
//        try {
//            eleStatus = driver.getDriver().findElement(accept_ChBox).isDisplayed();
//        } catch (Exception e) {
//            eleStatus = false;
//        }
//        if (eleStatus) {
//            driver.element().verifyThat(accept_ChBox).exists().perform();
//            driver.element().click(accept_ChBox);
//            Report.ReportManager.LogResult("micPass", "Click on Terms and Conditions CheckBox", "Check Box clicked Successfully");
//            driver.element().verifyThat(proceed_Btn).exists().perform();
//            driver.element().click(proceed_Btn);
//            Report.ReportManager.LogResult("micPass", "Click on proceed Btn", "Proceed btn clicked Successfully");
//        } else {
//            System.out.println("No Terms and Condition");
//        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
        return this;
    }
}
