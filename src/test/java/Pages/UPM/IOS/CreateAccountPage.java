package Pages.UPM.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

import static Random.Random.generateUniqueUser;
import static Report.ReportManager.clickSkip;

public class CreateAccountPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    ReportManager reportManager;

    public CreateAccountPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    Random rand = new Random();
//    int RN = rand.nextInt(999);

    /// locators ///
    private final By UserName_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/username");
    private final By Password_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/password");
    private final By confirmPassword_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_password");
    private final By confirmBTN_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By GoToLogin_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By subtitle_feedback = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");
    public static final By tadawel_CHBox = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[3]");
    public static final By acceptTadawel = AppiumBy.accessibilityId("com.alrajhicapital:id/accept");


    /// Actions ///
    @Step("Create An Account")
    public CreateAccountPage EnterUserNameAndPasswordThenConfirm(String NID, String MobileNumber, String IDType) throws InterruptedException {
        Thread.sleep(3000);
//            String userName = "TestAuto" + Integer.toString(RN);
        String userName = generateUniqueUser();
        String Password = "Target@123";
        System.out.println("The UserName is " + userName);
        driver.element().verifyThat(UserName_IN).exists().perform();
        driver.element().click(UserName_IN).typeAppend(UserName_IN, userName);
        ReportManager.LogResult("micPass", "Enter the Username", "Username entered as TestAuto" + userName);
        driver.element().click(Password_IN).typeAppend(Password_IN, Password);
        ReportManager.LogResult("micPass", "Enter the Password", "Password entered as" + Password);
        driver.element().click(confirmPassword_IN);
        driver.element().typeAppend(confirmPassword_IN, Password);
        utils.clickOnReturnKey(driver);
        ReportManager.LogResult("micPass", "Enter the Password again", "Password entered again as" + Password);
        try (PrintWriter out = new PrintWriter(new FileWriter("credentials_IOS.txt", true))) {
            out.println("The NID is : " + NID);
            out.println("The Mobile Number is : " + MobileNumber);
            out.println("The IDType is : " + IDType);
            out.println("The UserName is : " + userName);
            out.println("The Password is : " + Password);
            out.println();
            out.println();
        } catch (IOException e) {
            e.printStackTrace();
        }
        driver.element().click(confirmBTN_IN);
        ReportManager.LogResult("micPass", "tap on Open Account Btn", "Open Account Btn Clicked Successfully");
        return this;
    }

    @Step("Close Tadawel popup")
    public CreateAccountPage closeTadawelScr() {
        boolean eleStatus;
        try {
            eleStatus = driver.getDriver().findElement(tadawel_CHBox).isDisplayed();
        } catch (Exception e) {
            eleStatus = false;
        }
        if (eleStatus) {
            driver.element().click(tadawel_CHBox).click(acceptTadawel);
        }
        ReportManager.LogResult("micPass", "Close Tadawel popup", "closed Successfully");
        return this;
    }


    @Step("Click on Go To Login")
    public CreateAccountPage ClickGoToLogin() throws Exception {
        reportManager = new ReportManager(driver);
        utils.waitForElementToPresent(driver,subtitle_feedback,30);
        driver.element().verifyThat(subtitle_feedback).text().contains("Your customer account opening request has been successfully submitted");
        driver.element().click(GoToLogin_Btn);
        new Pages.Superapp.IOS.LoginPage(driver).enterOTPUPM();
        ReportManager.closeSurvey();
//        Report.ReportManager.acceptTila();


        return this;

    }

    // Auto login then Skip button

}
