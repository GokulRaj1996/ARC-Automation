package Pages.UPM.Android;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static Random.Random.GeneratingRandomStringBounded;

public class PersonalInformationPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public PersonalInformationPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    public static final By burderMenu = By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By Avatar_Btn = By.id("com.alrajhicapital:id/avatar_press");
    //    public static final By Avatar_Btn = AppiumBy.accessibilityId("Profile and Settings, Button");
    public static final By personalinfoLink = By.id("com.alrajhicapital:id/settings_accordions_0_0");
    public static final By editMobile = By.id("com.alrajhicapital:id/personal_information_edit_phone_number_button");
    public static final By mobileNum_IN = By.id("com.alrajhicapital:id/change_mobile_mobile_number_input");
    public static final By save_Btn = By.id("com.alrajhicapital:id/edit_mobile_save_button");
    public static final By backLink = By.xpath("//android.widget.TextView[@text='']");
    public static final By gotitBTN = By.xpath("//android.widget.TextView[@text='Got it!']");
    public static final By HomeBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By Ok_Btn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By titleMssg = By.id("com.alrajhicapital:id/feedback_sheet_title");

    /// Actions ///
    @Step("Change Mobile Number")
    public PersonalInformationPage changeMobileNumber() throws InterruptedException {
        Report.ReportManager.clickSkip();
        driver.element().verifyThat(Avatar_Btn).exists().perform();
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
        driver.element().click(mobileNum_IN).type(mobileNum_IN, FullMobileNum);
        driver.element().touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter Mobile Number", "User can Enter the new Mobile Number");
        driver.element().click(save_Btn);
        Report.ReportManager.LogResult("micPass", "Click save btn", "save btn clicked");
        new OtpPage(driver).EnterOTP().WaitToPassNafathPage();
        Report.ReportManager.LogResult("micPass", "Enter Otp and wait to pass Nafath Scr", "OTP entered successfully and directed to Nafath Scr");
        driver.element().verifyThat(titleMssg).text().isEqualTo("Number Updated");
        Report.ReportManager.LogResult("micPass", "Validate that the number is updated", "Validated");
        driver.element().click(Ok_Btn);
        Report.ReportManager.LogResult("micPass", "Click OK btn", "OK btn clicked");
        Thread.sleep(1000);
        Report.ReportManager.clickSkip();
        driver.element().verifyThat(HomeBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "Validate the user is back to Home scr", "Validated");
//            new HomePage(driver).Logout();
        BaseTest.executionStatus = "Success";
        return this;
    }
}
