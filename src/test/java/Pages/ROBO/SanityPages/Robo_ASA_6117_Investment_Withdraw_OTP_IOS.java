package Pages.ROBO.SanityPages;


import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;

public class Robo_ASA_6117_Investment_Withdraw_OTP_IOS {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    public Robo_ASA_6117_Investment_Withdraw_OTP_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By withdrawCash = By.id("com.alrajhicapital:id/rm_withdraw_cash");
    public static final By activePortfolio = By.xpath("(//android.view.View[@content-desc=\"Achieving income\n" +
            "WAITING FOR FUNDS\"])[3]");
    public static final By dollar = By.xpath("(//XCUIElementTypeImage[@name=\"Composition\"]/following::XCUIElementTypeImage)[1]");
    public static final By invest_Withdraw = By.xpath("//android.view.View[@content-desc=\"Invest\n" + "now\"]");
    public static final By withdraw = By.xpath("//XCUIElementTypeOther[@name='Withdraw']");
    public static final By completely = By.xpath("//XCUIElementTypeStaticText[@name='Completely']");
    public static final By chooseReason = By.xpath("//XCUIElementTypeStaticText[@name='Choose a reason']");
    public static final By confirmWithDrawl = By.xpath("//XCUIElementTypeButton[@name=\"Confirm withdrawal\"]");
    public static final By reason1_Retiring = By.xpath("//XCUIElementTypeStaticText[@name='Retiring']");
    public static final By reason2_LargePurchase = By.xpath("//android.view.View[@content-desc=\"Large purchase (car, house, etc.)\"]");
    public static final By continueBtn = By.xpath("//XCUIElementTypeButton[@name=\"Continue\"]");
    public static final By oneTimePassword = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[40]");
    // public static final By scrollView = By.xpath("//android.widget.ScrollView");

    public Robo_ASA_6117_Investment_Withdraw_OTP_IOS clickWithdrwalCash() {
        try {
            driver.touch().swipeElementIntoView(withdrawCash, TouchActions.SwipeDirection.UP);
            driver.element().click(withdrawCash);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            ReportManager.LogResult("micPass", "Verify Click WithdrawlCash", "Successfully Clicked the WithdrawlCash");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click WithdrawlCash", "Error Clicked the WithdrawlCash");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_6117_Investment_Withdraw_OTP_IOS selectActivePortfolio() {
        try {


            driver.element().scrollToElement(activePortfolio);
            driver.element().click(activePortfolio);
            ReportManager.LogResult("micPass", "Verify Click activePortfolio", "Successfully Clicked the activePortfolio");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click activePortfolio", "Error Clicked the activePortfolio");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_6117_Investment_Withdraw_OTP_IOS clickDollarSymbol() {
        try {
            Thread.sleep(3000);
            driver.element().click(dollar);
            ReportManager.LogResult("micPass", "Verify Click Dollar", "Successfully Clicked the Dollar");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Dollar", "Error Clicked the Dollar");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_6117_Investment_Withdraw_OTP_IOS clickWithdraw_DollarSymbol() {
        try {
            Thread.sleep(3000);
            driver.element().click(withdraw);
            ReportManager.LogResult("micPass", "Verify Click Withdraw", "Successfully Clicked the Withdraw");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Withdraw", "Error Clicked the Withdraw");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_6117_Investment_Withdraw_OTP_IOS clickWithdraw_Completely() {
        try {

            driver.element().click(completely);
            ReportManager.LogResult("micPass", "Verify Click Completely", "Successfully Clicked the Completely");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Completely", "Error Clicked the Completely");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    public Robo_ASA_6117_Investment_Withdraw_OTP_IOS clickWithdraw_Reason() {
        try {
            driver.element().click(chooseReason);
            driver.element().click(reason1_Retiring);
            ReportManager.LogResult("micPass", "Verify Choose a Withdrawl Reason", "Successfully choosed Withdrawl Reason");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Withdrawl Reason", "Error Withdrawl Reason");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_6117_Investment_Withdraw_OTP_IOS clickContinue() {
        try {
            driver.element().click(continueBtn);
            driver.element().click(confirmWithDrawl);
            if (driver.element().isElementDisplayed(oneTimePassword))
                ReportManager.LogResult("micPass", "Verify Clicked continueBtn and OTP Screen", "Successfully Clicked continueBtn and OTP Screen");
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Clicked continueBtn and OTP Screen", "Error Clicked continueBtn and OTP Screen");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

}
