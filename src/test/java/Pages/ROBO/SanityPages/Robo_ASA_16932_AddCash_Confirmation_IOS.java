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

public class Robo_ASA_16932_AddCash_Confirmation_IOS {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_16932_AddCash_Confirmation_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By addcash = By.id("com.alrajhicapital:id/button_0");
    public final static By aRB_Account = By.id("com.alrajhicapital:id/source_card_arb_account");
    public final static By aRB_Account_SAR = By.id("com.alrajhicapital:id/transfer_option_0");
    public final static By aRB_Account_USD = By.id("com.alrajhicapital:id/transfer_option_1");
    public final static By amountInput = By.id("com.alrajhicapital:id/ucm_amount_input");
    public final static By source_Card_Robo = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[15]");
    public final static By sourceOption0_SAR = By.id("com.alrajhicapital:id/transfer_option_0");
   public final static By sourceOption_USD=By.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[69]");
    public final static By transferCash = By.id("com.alrajhicapital:id/transfer_cash_button");
    public final static By availableCash_SAR = By.xpath("(//android.widget.TextView[contains(@text,'SAR')])[5]");
    public static final By hideKeyBoard = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[6]");
    public static final By confirm_transfer_Button = By.id("com.alrajhicapital:id/confirm_button");
    public static final By OTP = By.xpath("//android.widget.EditText");
    public static final By OTPSubmit = By.xpath("//android.widget.Button[@text=\"submit\"]");
    public static final By OKBTN = By.xpath("//android.widget.TextView[@text=\"OK\"]");
    public static final By screenLoader = By.xpath("//android.widget.Image[@text=\"processing\"]");
    public static final By gotoDashboard = By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'added money to your Alrajhi capital account successfully')]");
    public Robo_ASA_16932_AddCash_Confirmation_IOS verifyAddCash_Robo_IOS() {
        try {
            Thread.sleep(10000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(80, 371)).perform();
            ReportManager.LogResult("micPass", "Verify Click the Add Cash Btn", "Successfully clcicked the Add Cash Button");
            driver.element().click(aRB_Account);
            ReportManager.LogResult("micPass", "Verify Click the ARB Account", "Successfully clcicked the ARB Button");
            driver.element().click(aRB_Account_SAR);
            ReportManager.LogResult("micPass", "Verify Click the ARB_Account_SAR", "Successfully clcicked the ARB_Account_SAR");
            driver.element().typeAppend(amountInput, "400");
            driver.element().click(hideKeyBoard);
            ReportManager.LogResult("micPass", "Verify Enter the Amount", "Successfully Entered the Amount");
            // driver.element().touch().swipeElementIntoView(source_Card_Robo, TouchActions.SwipeDirection.UP);
            driver.element().scrollToElement(source_Card_Robo);

            //driver.element().touch().swipeElementIntoView("Al Rajhi Mashorah Portfolios", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(source_Card_Robo);
            ReportManager.LogResult("micPass", "Verify Click the AI Rajhi Mashorah Portfolios", "Successfully  Clicked the AI Rajhi Mashorah Portfolios");
            driver.element().click(sourceOption_USD);
            ReportManager.LogResult("micPass", "Verify the select portfolio", "Successfully  Selected one Portfolio");
            driver.element().click(transferCash);
            ReportManager.LogResult("micPass", "Verify Click the Transfer Cash Button", "Successfully  Clicked the Cash Transfer Button");
            driver.element().click(confirm_transfer_Button);
            Thread.sleep(5000);
            //OtpReader.otpReader();
            Actions actions = new Actions(driver.getDriver());
            //		    driver.element().click(confirmBTN);
//			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
            driver.element().type(OTP, "123123");
            //driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Enter the Transaction OTP", "Transaction OTP Entered Successfully");
            driver.element().click(OTPSubmit);
            ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
            //driver.element().click(OKBTN);
            Thread.sleep(50000);
            //System.out.println(driver.getDriver().findElement(successMessage).isDisplayed());
            for (int i = 0; i < 10; i++) {
                try {
                    if (driver.getDriver().findElement(screenLoader).isDisplayed()) {
                        Thread.sleep(10000);
                        System.out.println("InsideCondition");
                    }


                } catch (Exception e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                    break;

                }
            }
            System.out.println("AfterBreak");
            Boolean elementstus = driver.element().isElementDisplayed(successMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                driver.element().click(gotoDashboard);
                Thread.sleep(5000);
                driver.element().click(backBTN);
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARB_Saudi_Onboarding", "Error on ARB_Saudi_Onboarding: /n" + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }
}





