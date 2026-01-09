package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class PasswordRecovery extends BaseTest {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager reportManager;

    //// constructor ////
    public PasswordRecovery(SHAFT.GUI.WebDriver driver) {
        this.driver=driver;
    }

    ///// locators /////
    private final By nationalID_IN = AppiumBy.accessibilityId("National ID / Iqama No.");
    private final By mobileNum_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/username_password_recovery_mobile_number_input");
    private final By proceed_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/username_password_recovery_proceed_button");
    private final By invalidMssg_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By subTitleMssg_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");
    public final By ok_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");

    //////// actions ///////

    @Step("Click on Ok")
    public PasswordRecovery clickOK() {
        reportManager = new ReportManager(driver);
        driver.element().click(ok_BTN);
        reportManager.LogResult("micPass", "Click on OK", "clicked Successfully");
        return this;
    }

    @Step("Enter NID")
    public PasswordRecovery enterNationalID(String NID) throws InterruptedException {
        utils.waitForElementToPresent(driver,nationalID_IN,5);
        driver.element().click(nationalID_IN);
        driver.element().type(nationalID_IN,NID);
        driver.element().type(nationalID_IN,NID);
        ReportManager.LogResult("micPass","Enter NID","NID entered Successfully");
        return this;
    }
    @Step("Enter Password")
    public PasswordRecovery enterMobileNum(String MobNum) throws InterruptedException {
        utils.waitForElementToPresent(driver,nationalID_IN,5);
        driver.element().click(mobileNum_IN).typeAppend(mobileNum_IN,MobNum);
        ReportManager.LogResult("micPass","Enter Mobile Number","Mobile entered Successfully");
        return this;
    }
    @Step("click AnyWhere")
    public PasswordRecovery clickAnyWhere() throws InterruptedException {
        utils.tapByLocation(driver,273,182);
        ReportManager.LogResult("micPass","click anywhere","clicked Successfully");
        return this;
    }

    @Step("click Proceed")
    public PasswordRecovery clickProceed() {
        driver.element().verifyThat(proceed_Btn).exists().perform();
        driver.element().click(proceed_Btn);
        ReportManager.LogResult("micPass", "click Proceed", "Proceed btn clicked Successfully");
        return this;
    }
    @Step("Validate error message")
    public PasswordRecovery validateErrorMssg() {
        String ActualMssg = driver.element().getText(invalidMssg_TXT);
        System.out.println("The actual message is -> " + ActualMssg);
        String ExpectedMssg = "Invalid NIN and/or Mobile number";
        Assert.assertEquals(ActualMssg,ExpectedMssg);
    driver.element().verifyThat(invalidMssg_TXT).exists().perform();
        ReportManager.LogResult("micPass", "validate error mssg", "error mssg validated Successfully");
        return this;
    }
    @Step("Validate existing general error message")
    public PasswordRecovery validateErrorMssgIsExist() {
        String ActualMssg = driver.element().getText(invalidMssg_TXT);
        System.out.println("The actual message is -> " + ActualMssg);
        String ExpectedMssg = "Invalid NIN and/or Mobile number";
//        Assert.assertEquals(ActualMssg,ExpectedMssg);
    driver.element().verifyThat(invalidMssg_TXT).exists().perform();
        ReportManager.LogResult("micPass", "validate error mssg", "error mssg validated Successfully");
        return this;
    }

      @Step("Validate Incorrect Mobile Number error message")
    public PasswordRecovery validateIncorrectMobileErrorMssg() {
        String ActualMssg = driver.element().getText(subTitleMssg_TXT);
        System.out.println("The actual message is -> " + ActualMssg);
        String ExpectedMssg = "Mobile number is incorrect||Kindly ensure to enter correct number";
        Assert.assertEquals(ActualMssg,ExpectedMssg);
        ReportManager.LogResult("micPass", "validate error mssg", "error mssg validated Successfully");
        return this;
    }
     @Step("Validate InValidNIN_and_ValidMobileNumerror message")
    public PasswordRecovery validateInvalidNiNValidMobNumErrorMssg() {
        String ActualMssg = driver.element().getText(subTitleMssg_TXT);
        System.out.println("The actual message is -> " + ActualMssg);
        String ExpectedMssg = "Ensure to enter correct National ID / Iqama No. and registered mobile number to Proceed.";
        Assert.assertEquals(ActualMssg,ExpectedMssg);
        ReportManager.LogResult("micPass", "validate error mssg", "error mssg validated Successfully");
        return this;
    }
     @Step("Validate InValidNIN_and_ValidMobileNumerror message")
    public PasswordRecovery validateInvalidNinErrorMssg() {
        String ActualMssg = driver.element().getText(subTitleMssg_TXT);
        System.out.println("The actual message is -> " + ActualMssg);
        String ExpectedMssg = "Your National ID does not exist||Kindly ensure to provide valid details";
        Assert.assertEquals(ActualMssg,ExpectedMssg);
        ReportManager.LogResult("micPass", "validate error mssg", "error mssg validated Successfully");
        return this;
    }






}
