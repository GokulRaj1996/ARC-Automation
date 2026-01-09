package Pages.UPM.Android;

import Helper.utils;
import Pages.Superapp.IOS.LoginPage;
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

public class CreateAccountPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public CreateAccountPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    Random rand = new Random();
//    int RN = rand.nextInt(999);

    /// locators ///
    private final By createAccount_Txt = By.xpath("//android.widget.TextView[@text='Create an account']");
    private final By UserName_IN = AppiumBy.id("com.alrajhicapital:id/username");
    private final By Password_IN = AppiumBy.id("com.alrajhicapital:id/password");
    private final By confirmPassword_IN = AppiumBy.id("com.alrajhicapital:id/confirm_password");
    private final By confirmBTN_IN = AppiumBy.id("com.alrajhicapital:id/btn_confirm");
    private final By GoToLogin_Btn = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By tadawel_CHBox = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[3]");
    public static final By acceptTadawel = By.id("com.alrajhicapital:id/accept");
    private final By subtitle_feedback = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_subtitle");
    private final By homeFooterBtn = By.id("com.alrajhicapital:id/homepage_tab_0");


    /// Actions ///
    @Step("Create An Account")
    public CreateAccountPage EnterUserNameAndPasswordThenConfirm(String NID, String MobileNumber, String IDType) throws InterruptedException {
        Thread.sleep(3000);

        driver.element().verifyThat(createAccount_Txt).exists().perform();
//            String userName = "TestAuto" + Integer.toString(RN);
        String userName = generateUniqueUser();

        String Password = "Target@123";
        System.out.println("The UserName is " + userName);
        driver.element().click(UserName_IN).type(UserName_IN, userName);
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter the Username", "Username entered as TestAuto" + userName);
        driver.element().click(Password_IN).type(Password_IN, Password);
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter the Password", "Password entered as" + Password);
        driver.element().click(confirmPassword_IN);
        driver.touch().hideNativeKeyboard();
        driver.element().type(confirmPassword_IN, Password);
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter the Password again", "Password entered again as" + Password);
        try (PrintWriter out = new PrintWriter(new FileWriter("credentials.txt", true))) {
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

        Report.ReportManager.LogResult("micPass", "tap on Open Account Btn", "Open Account Btn Clicked Successfully");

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
        Report.ReportManager.LogResult("micPass", "Close Tadawel popup", "closed Successfully");

        return this;
    }


    @Step("Click on Go To Login")
    public CreateAccountPage ClickGoToLogin() throws InterruptedException {
        utils.waitForElementToPresent(driver,GoToLogin_Btn,60);
        driver.element().verifyThat(GoToLogin_Btn).exists();
        driver.element().verifyThat(subtitle_feedback).text().contains("Your customer account opening request has been successfully submitted");
        driver.element().click(GoToLogin_Btn);
        closeTadawelScr();
        new LoginPage(driver).enterOTPUPM();
//        Thread.sleep(5000);
//        utils.tapByLocation(driver,551,2009);
        Report.ReportManager.clickSkip();
//        Report.ReportManager.clickSkip();
        driver.element().verifyThat(homeFooterBtn).exists().perform();
        driver.element().click(homeFooterBtn);
//        new HomePage(driver).validateOnHomeScrExist();
        return this;
    }


    // Auto login then Skip button

}
