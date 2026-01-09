package Pages.UPM.IOS;

import Helper.utils;
import Pages.Superapp.IOS.PopUps;
import Tests.BaseTest;
import com.shaft.driver.DriverFactory;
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
    private final By hideMarketStatus = AppiumBy.accessibilityId("com.alrajhicapital:id/market_status_toggle");
    private final By openAccount_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/login_open_account_register");
    public static final By set_Env = AppiumBy.accessibilityId("com.alrajhicapital:id/login_environment_sit");
    public static final By select_Language = AppiumBy.accessibilityId("com.alrajhicapital:id/login_language_button");
    public static final By tadawel_CHBox = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[3]");
    public static final By acceptTadawel = AppiumBy.accessibilityId("com.alrajhicapital:id/accept");

    /// Actions ///
    @Step("hide market status")
    public LoginPage hideMarketStatus() throws InterruptedException {
        driver.element().verifyThat(hideMarketStatus).exists().perform();
        driver.element().click(hideMarketStatus);
        return this;
    }

    @Step("hide market status")
    public LoginPage createAccount() throws InterruptedException {
        utils.waitForElementToPresent(driver,acceptTadawel,pendWait);
//        Thread.sleep(Duration.ofSeconds(pendWait).toMillis());
        new LoginPage(driver).clickOpenAccountBtn();
        new WelcomePage(driver).clickOnLetsStartBtn();
        new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
        new AuthenticationPage(driver).enterNidAndMobileNumber(ID_UPM, Mobile_UPM);
        new OtpPage(driver).EnterOTP();
        new PopUps(driver).waitForLoaderToDisappear();
        return this;
    }

    @Step("Select SIT Env and English Language")
    public LoginPage selectSITAndEn() throws InterruptedException {
        if (driver.element().isElementDisplayed(set_Env) && driver.element().isElementClickable(set_Env)) {
            driver.element().touch().tap(set_Env);
        } else {
            Thread.sleep(30000);
        }
        ReportManager.LogResult("micPass", "Select the Env as SIT", "SIT Env Selected Successfully");
        Thread.sleep(10000);
        driver.element().click(select_Language);
        ReportManager.LogResult("micPass", "Select the language as English", "English Selected as App Launguage");
        return this;
    }

    @Step("Click on Open Account button")
    public LoginPage clickOpenAccountBtn() {
        driver.element().verifyThat(openAccount_BTN).exists().perform();
        driver.touch().tap(openAccount_BTN);
        Report.ReportManager.LogResult("micPass", "tap on Open Account Btn", "Open Account Btn Clicked Successfully");
        return this;
    }

    @Step("Close Tadawel popup")
    public LoginPage closeTadawelScr() {
        if (device.equalsIgnoreCase("Android")) {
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
        } else {
            System.out.println("IOS Code will be written here");
        }
        return this;
    }


}
