package Pages.Superapp.Android;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PasswordRecovery extends BaseTest {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    //// constructor ////
    public PasswordRecovery(SHAFT.GUI.WebDriver driver) {
        this.driver=driver;
    }

    ///// locators /////
    private final By nationalID_IN = By.id("com.alrajhicapital:id/username_password_recovery_national_id_input");
    private final By mobileNum_IN = By.id("com.alrajhicapital:id/username_password_recovery_mobile_number_input");
    private final By proceed_Btn = By.id("com.alrajhicapital:id/username_password_recovery_proceed_button");
    private final By invalidMssg_TXT = By.id("com.alrajhicapital:id/feedback_sheet_title");

    //////// actions ///////

    @Step("Enter NID")
    public PasswordRecovery enterNationalID(String NID){

        driver.element().click(nationalID_IN).typeAppend(nationalID_IN,NID);
        ReportManager.LogResult("micPass","Enter NID","NID entered Successfully");
        return this;
    }
    @Step("Enter Password")
    public PasswordRecovery enterMobileNum(String MobNum){

        driver.element().click(mobileNum_IN).typeAppend(mobileNum_IN,MobNum);
        ReportManager.LogResult("micPass","Enter Mobile Number","Mobile entered Successfully");
        return this;
    }
    @Step("click AnyWhere")
    public PasswordRecovery clickAnyWhere(){
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(273, 182)).perform();
        ReportManager.LogResult("micPass","click anywhere","clicked Successfully");
        return this;
    }

    @Step("click Proceed")
    public PasswordRecovery clickProceed() {
    driver.element().click(proceed_Btn);
        ReportManager.LogResult("micPass", "click Proceed", "Proceed btn clicked Successfully");
        return this;
    }
    @Step("Validate error message")
    public PasswordRecovery validateErrorMssg() {
        String ActualMssg = driver.element().getText(invalidMssg_TXT);
        System.out.println("The actual message is " + ActualMssg);
    driver.element().verifyThat(invalidMssg_TXT).exists().perform();
        ReportManager.LogResult("micPass", "validate error mssg", "error mssg validated Successfully");
        return this;
    }



}
