package Pages.UPM.Android;

import Helper.OtpReader;
import Helper.utils;
import Pages.Superapp.IOS.PopUps;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

public class LoginPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public LoginPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By openAccount_BTN = By.id("com.alrajhicapital:id/login_open_account_register");
    public static final By set_Env = By.id("com.alrajhicapital:id/login_environment_sit");
    public static final By select_Language = By.id("com.alrajhicapital:id/login_language_button");
    public static final By tadawel_CHBox = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[3]");
    public static final By acceptTadawel = By.id("com.alrajhicapital:id/accept");
    public final By loginBtn_android = AppiumBy.id("com.alrajhicapital:id/login_login_button");
    private final By UserName_IN = AppiumBy.id("com.alrajhicapital:id/username");

    /// Actions ///
    @Step("Select SIT Env and English Language")
    public LoginPage selectSITAndEn() throws InterruptedException {
        if (device.equalsIgnoreCase("Android")) {

            if (driver.element().isElementDisplayed(set_Env) && driver.element().isElementClickable(set_Env)) {
                driver.element().touch().tap(set_Env);
            } else {
                Thread.sleep(30000);
            }
            ReportManager.LogResult("micPass", "Select the Env as SIT", "SIT Env Selected Successfully");
            Thread.sleep(10000);
            driver.element().click(select_Language);
            ReportManager.LogResult("micPass", "Select the language as English", "English Selected as App Launguage");
        } else {
            if (driver.element().isElementDisplayed(set_Env) && driver.element().isElementClickable(set_Env)) {
                driver.element().touch().tap(set_Env);
            } else {
                Thread.sleep(30000);
            }
            ReportManager.LogResult("micPass", "Select the Env as SIT", "SIT Env Selected Successfully");
            Thread.sleep(10000);
            driver.element().click(select_Language);
            ReportManager.LogResult("micPass", "Select the language as English", "English Selected as App Launguage");
            System.out.println("IOS Code will be written here");
        }
        return this;
    }

    @Step("Click on Open Account button")
    public LoginPage clickOpenAccountBtn() {
        if (device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(openAccount_BTN).exists().perform();
            driver.touch().tap(openAccount_BTN);
            Report.ReportManager.LogResult("micPass", "tap on Open Account Btn", "Open Account Btn Clicked Successfully");
        } else {
            driver.touch().tap(openAccount_BTN);
            Report.ReportManager.LogResult("micPass", "tap on Open Account Btn", "Open Account Btn Clicked Successfully");
            System.out.println("IOS Code will be written here");
        }
        return this;
    }

    @Step("Open Account flow")
    public LoginPage createAccount() throws InterruptedException {
        if (!utils.waitForElementToPresentBoolean(driver,UserName_IN,20)) {
            Thread.sleep(Duration.ofSeconds(pendWait).toMillis());
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).enterNidAndMobileNumber(ID_UPM, Mobile_UPM);
            new OtpPage(driver).EnterOTP();
            new PopUps(driver).waitForLoaderToDisappear();
            Report.ReportManager.LogResult("micPass", "Open Account", "opened Successfully");
        }
        return this;
    }

    @Step("Close Tadawel popup")
    public LoginPage closeTadawelScr() {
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

    @Step("Click on Login button")
    public LoginPage clickLoginUPM() throws Exception {
        driver.element().click(loginBtn_android);
        Report.ReportManager.LogResult("micPass", "Click on login Btn", "login Btn Clicked Sucessfully");
        return this;
    }

    @Step("Enter Static OTP")
    public LoginPage enterOTPUPM() throws InterruptedException {
        if (otpLogin.equalsIgnoreCase("on")) {
            String OTP = OtpReader.otpReader(driver, "NotUCM");
            OtpReader.sendAction(driver, OTP);
            ReportManager.LogResult("micPass", "Enter Static OTP", "Entered Successfully");
        } else {
            System.out.println("No OTP Required");
        }
        return this;
    }
}
