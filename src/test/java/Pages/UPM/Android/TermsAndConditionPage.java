package Pages.UPM.Android;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

public class TermsAndConditionPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public TermsAndConditionPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By accept_ChBox = AppiumBy.id("com.alrajhicapital:id/upm_terms_conditions_check_box");
    private final By proceed_Btn = AppiumBy.id("com.alrajhicapital:id/terms_conditions_confirm_button");


    /// Actions ///
    @Step("Click on Terms and Conditions CheckBox and Proceed")
    public TermsAndConditionPage AcceptTheTermsAndConditionsThenProceed() throws InterruptedException {

//        utils.tapOnElement(driver, accept_ChBox, 10);

        try {
            System.out.println("Now searching on Terms & Condition CheckBox");
            utils.tapOnElement(driver, accept_ChBox, 20);
            Report.ReportManager.LogResult("micPass", "Click on Terms and Conditions CheckBox", "Check Box clicked Successfully");
            utils.tapOnElement(driver, proceed_Btn, 3);
            Report.ReportManager.LogResult("micPass", "Click on proceed Btn", "Proceed btn clicked Successfully");
        }
        catch (Exception e) {
            System.out.println("No Terms and Condition");
        }

//            boolean eleStatus ;
//            try{
//                System.out.println("Now searching on Terms & Condition CheckBox");
//                driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
//                eleStatus = driver.getDriver().findElement(accept_ChBox).isDisplayed();
//            }
//            catch (Exception e)
//            {
//                System.out.println("No Terms & Condition found");
//                eleStatus = false;
//            }
//            if(eleStatus) {
//                driver.element().verifyThat(accept_ChBox).exists().perform();
//                driver.element().click(accept_ChBox);
//                Report.ReportManager.LogResult("micPass", "Click on Terms and Conditions CheckBox", "Check Box clicked Successfully");
////            driver.element().verifyThat(proceed_Btn).isEnabled().perform();
//                driver.element().verifyThat(proceed_Btn).exists().perform();
//                driver.element().waitToBeReady(proceed_Btn).click(proceed_Btn);
//                Report.ReportManager.LogResult("micPass", "Click on proceed Btn", "Proceed btn clicked Successfully");
//            }
//            else {
//                System.out.println("No Terms and Condition");
//            }
        return this;
    }
}
