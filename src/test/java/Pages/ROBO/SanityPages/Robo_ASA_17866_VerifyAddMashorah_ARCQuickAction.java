package Pages.ROBO.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;

public class Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction {

    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By homeTradeButton = By.id("com.alrajhicapital:id/home_trade_button");
    //public final static By homeTradeButton=By.name("com.alrajhicapital:id/home_trade_button");
    public final static By viewTermsAndCondition = By.id("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view\"])[1]");
    public final static By agreeAndSubmit = By.id("com.alrajhicapital:id/agree_submit");
    public final static By continuebtn = By.xpath("//android.widget.Button[@content-desc=\"Continue\"]");

    public final By availableCash_ARC_Account = By.xpath("//android.widget.TextView[contains(@text,'Available Cash:  0.00 SAR ')]");

    public Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction clickQuickAction() {
        try {

            driver.element().click(homeTradeButton);
            ReportManager.LogResult("micPass", "verify the Click on Quick Action menue", "Successfully clicked on Action Menue");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify the Click on Quick Action menue", "Error clicked on Action Menue");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction click_AIRajhiMashorah() {
        try {
            Thread.sleep(5000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(553, 1888))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .perform();
              Report.ReportManager.clickContinue();
	   } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Error clicked on AI Rajhi Mashorah from Qucik Action");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction click_AIRajhiMashorah_AgreeAndSubmit() {
        try {
            Thread.sleep(5000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(444, 1919))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .perform();
            ReportManager.LogResult("micPass", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Successfully clicked on AI Rajhi Mashorah from Qucik Action");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Error clicked on AI Rajhi Mashorah from Qucik Action");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    public Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction Verify_ClickAgreeAndSubmit() {
        try {
            driver.element().click(agreeAndSubmit);
            ReportManager.LogResult("micPass", "Verify Click the Agree and Submit", "Successfully Clicked the Agree and Submit");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click the Agree and Submit", "Error Clicked the Agree and Submit");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction verify_Add_Mashorah_to_ARC_Quick_Action() {
        try {
            clickQuickAction()
                    .click_AIRajhiMashorah_AgreeAndSubmit()
                    .Verify_ClickAgreeAndSubmit();
            ReportManager.LogResult("micPass", "Verify The Add Masorah to ARC Quick Action", "Successfullyy Verified The Add Masorah to ARC Quick Action");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Add Masorah to ARC Quick Action", "Error Verified The Add Masorah to ARC Quick Action");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction getAvailableCash() {
        try {
            String s1 = driver.element().getText(availableCash_ARC_Account);
            System.out.println(s1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }
}
