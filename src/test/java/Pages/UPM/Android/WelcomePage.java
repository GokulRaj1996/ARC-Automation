package Pages.UPM.Android;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class WelcomePage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public WelcomePage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By Welcome_Txt = AppiumBy.xpath("//android.widget.TextView[@text='Welcome!']");
    private final By letsStart_Btn = By.id("com.alrajhicapital:id/open_account_open_account_start_button");

    /// Actions ///
    @Step("Verify Welcome Text")
    public WelcomePage VerifyThatTheUserIsOnTheWelcomeScr() {
        if (device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(Welcome_Txt).exists().perform();
            Report.ReportManager.LogResult("micPass", "Verify Welcome Text", "Welcome Text appeared");
        } else {
            System.out.println("IOS Code will be written here");
        }
        return this;
    }

    @Step("Click on Lets's Start btn")
    public WelcomePage clickOnLetsStartBtn() {
        if (device.equalsIgnoreCase("Android")) {
            driver.element().verifyThat(letsStart_Btn).exists().perform();
            driver.element().click(letsStart_Btn);
            Report.ReportManager.LogResult("micPass", "Click on Lets's Start btn", "Let's start btn clicked successfully");
        } else {
            driver.element().verifyThat(letsStart_Btn).exists().perform();
            driver.element().click(letsStart_Btn);
            Report.ReportManager.LogResult("micPass", "Click on Lets's Start btn", "Let's start btn clicked successfully");
            System.out.println("IOS Code will be written here");
        }
        return this;
    }


}
