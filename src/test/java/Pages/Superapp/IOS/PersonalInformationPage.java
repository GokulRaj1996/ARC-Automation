package Pages.Superapp.IOS;

import Helper.utils;
import Pages.UPM.IOS.OtpPage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static Random.Random.GeneratingRandomStringBounded;

public class PersonalInformationPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public PersonalInformationPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    public static final By burderMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    public static final By Avatar_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/avatar_press");
    public static final By personalinfoLink = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_0");
    public static final By editMobile = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_information_edit_phone_number_button");
    public static final By mobileNum_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/change_mobile_mobile_number_input");
    public static final By save_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_mobile_save_button");
    public static final By backLink = By.xpath("//android.widget.TextView[@text='']");
    public static final By gotitBTN = By.xpath("//android.widget.TextView[@text='Got it!']");
    public static final By HomeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
    public static final By Ok_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By closeKeyBoard_icon = AppiumBy.accessibilityId("com.alrajhicapital:id/i");
    private final By editEmail = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_information_edit_email_button");

    /// Actions ///
    @Step("click on edit email")
    public  PersonalInformationPage clickOnEditEmail(){
        driver.element().verifyThat(editEmail).exists().perform();
        driver.element().click(editEmail);
        ReportManager.LogResult("micPass", "click on edit email", "Clicked Successfully");
        return this;
    }
    @Step("click on edit phone number")
    public  PersonalInformationPage clickOnEditPhoneNumber(){
        driver.element().verifyThat(editMobile).exists().perform();
        driver.element().click(editMobile);
        ReportManager.LogResult("micPass", "click on edit phone number", "Clicked Successfully");
        return this;
    }
    @Step("Change Mobile Number")
    public PersonalInformationPage changeMobileNumber() throws InterruptedException {
        driver.element().click(Avatar_Btn);
        Report.ReportManager.LogResult("micPass", "Click on Avatar Img", "Avatar Img Clicked Sucessfully");
        Report.ReportManager.clickGotit();
        Report.ReportManager.LogResult("micPass", "Click on GotIT Link", "GotIT Link Clicked Sucessfully");
        driver.element().click(personalinfoLink);
        Report.ReportManager.LogResult("micPass", "Click on Personal Info Link", "Personal Info Link Clicked Sucessfully");
        driver.element().click(editMobile);
        Report.ReportManager.LogResult("micPass", "Edit Mobile Number", "User can Edit Mobile Number");
        String RandomMobile = GeneratingRandomStringBounded(5);
        String FullMobileNum = "5746" + RandomMobile;
        driver.element().click(mobileNum_IN).typeAppend(mobileNum_IN, FullMobileNum);
        utils.tapByLocation(driver, 200, 545);
//        driver.element().click(closeKeyBoard_icon);
        Report.ReportManager.LogResult("micPass", "Enter Mobile Number", "User can Enter the new Mobile Number");
        driver.element().click(save_Btn);
        Report.ReportManager.LogResult("micPass", "Click save btn", "save btn clicked");
        new OtpPage(driver).EnterOTP().WaitToPassNafathPage();
        Report.ReportManager.LogResult("micPass", "Enter Otp and wait to pass Nafath Scr", "OTP entered successfully and directed to Nafath Scr");
        driver.element().click(Ok_Btn);
        Thread.sleep(1000);
        driver.element().assertThat(HomeBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "Click OK btn", "OK btn clicked");
        return this;
    }
}
