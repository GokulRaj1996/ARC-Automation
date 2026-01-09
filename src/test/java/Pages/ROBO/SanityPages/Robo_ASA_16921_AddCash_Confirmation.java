package Pages.ROBO.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Robo_ASA_16921_AddCash_Confirmation {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_16921_AddCash_Confirmation(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By addcash = By.id("com.alrajhicapital:id/button_0");
    public final static By aRB_Account = By.id("com.alrajhicapital:id/source_card_arb_account");
    public final static By aRB_Account_SAR = By.id("com.alrajhicapital:id/transfer_option_0");
    public final static By aRB_Account_USD = By.id("com.alrajhicapital:id/transfer_option_1");
    public final static By amountInput = By.id("com.alrajhicapital:id/ucm_amount_input");
    public final static By source_Card_Robo = By.id("com.alrajhicapital:id/source_card_robo");
    public final static By sourceOption0 = By.id("com.alrajhicapital:id/transfer_option_0");
    public final static By transferCash = By.id("com.alrajhicapital:id/transfer_cash_button");
public final static By availableCash_SAR=By.xpath("(//android.widget.TextView[contains(@text,'SAR')])[5]");
    public static final By hideKeyBoard=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[6]");
    public Robo_ASA_16921_AddCash_Confirmation verifyAddCash_Robo() {
       try {
           driver.element().click(addcash);
           ReportManager.LogResult("micPass", "Verify Click the Add Cash Btn", "Successfully clcicked the Add Cash Button");
           driver.element().click(aRB_Account);
           ReportManager.LogResult("micPass", "Verify Click the ARB Account", "Successfully clcicked the ARB Button");
           driver.element().click(aRB_Account_SAR);
           ReportManager.LogResult("micPass", "Verify Click the ARB_Account_SAR", "Successfully clcicked the ARB_Account_SAR");
           driver.element().typeAppend(amountInput, "400");
           driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
           ReportManager.LogResult("micPass", "Verify Enter the Amount", "Successfully Entered the Amount");
           driver.element().touch().swipeElementIntoView("Al Rajhi Mashorah Portfolios", TouchActions.SwipeMovement.VERTICAL);
           driver.element().click(source_Card_Robo);
           ReportManager.LogResult("micPass", "Verify Click the AI Rajhi Mashorah Portfolios", "Successfully  Clicked the AI Rajhi Mashorah Portfolios");
           driver.element().click(sourceOption0);
           ReportManager.LogResult("micPass", "Verify the select portfolio", "Successfully  Selected one Portfolio");
           driver.element().click(transferCash);
           ReportManager.LogResult("micPass", "Verify Click the Transfer Cash Button", "Successfully  Clicked the Cash Transfer Button");

           new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(841, 2258)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))).tap(PointOption.point(841, 2258)).perform();

           Thread.sleep(5000);
       } catch (Exception e) {
           ReportManager.LogResult("micFail","Verify the Add the Cash to the Robo Portfolio","Error verified the Add the Cash to the Robo Portfolio");
       e.printStackTrace();
       }
        BaseTest.executionStatus="Success";
        return this;
    }

}


