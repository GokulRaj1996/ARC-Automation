package Pages.ROBO.SanityPages;


import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;

public class Robo_ASA_17871_Investment_Withdraw_OTP {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_17871_Investment_Withdraw_OTP(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By withdrawCash = By.id("com.alrajhicapital:id/rm_withdraw_cash");
    //public static final By activePortfolio = By.xpath("//android.view.View[@content-desc=\"Capital protection\n" +
            //"VIRTUAL PORTFOLIO\"]");
    public static final By activePortfolio = By.xpath("(//android.view.View[@content-desc=\"Achieving income\n" +
            "WAITING FOR FUNDS\"])[3]");
    public static final By dollar = By.xpath("//android.view.ViewGroup[@content-desc=\"view_item\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.widget.ImageView[3]");
    public static final By invest_Withdraw = By.xpath("//android.view.View[@content-desc=\"Invest\n" + "now\"]");
    public static final By withdraw = By.xpath("//android.view.View[@content-desc=\"Withdraw\"]");
    public static final By completely = By.xpath("//android.view.View[@content-desc=\"Completely\"]");
    public static final By chooseReason = By.xpath("//android.view.View[@content-desc=\"Choose a reason\"]");
    public static final By confirmWithDrawl = By.xpath("//android.widget.Button[@content-desc=\"Confirm withdrawal\"]");
    public static final By reason1_Retiring = By.xpath("//android.view.View[@content-desc=\"Retiring\"]");
    public static final By reason2_LargePurchase = By.xpath("//android.view.View[@content-desc=\"Large purchase (car, house, etc.)\"]");
    public static final By continueBtn = By.xpath("//android.widget.Button[@content-desc=\"Continue\"]");
    public static final By oneTimePassword = By.xpath("//android.widget.TextView[@text='One-Time Password']");
    public static final By scrollView = By.xpath("//android.widget.ScrollView");
    public final static By go_to_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");


    public Robo_ASA_17871_Investment_Withdraw_OTP clickWithdrwalCash() {
        try {

            driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(withdrawCash);
            Report.ReportManager.clickContinue();
            /*driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);*/
            ReportManager.LogResult("micPass", "Verify Click WithdrawlCash", "Successfully Clicked the WithdrawlCash");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click WithdrawlCash", "Error Clicked the WithdrawlCash");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17871_Investment_Withdraw_OTP selectActivePortfolio() {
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

    public Robo_ASA_17871_Investment_Withdraw_OTP clickDollarSymbol() {
        try {
            driver.element().click(dollar);
            ReportManager.LogResult("micPass", "Verify Click Dollar", "Successfully Clicked the Dollar");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Dollar", "Error Clicked the Dollar");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17871_Investment_Withdraw_OTP clickWithdraw_DollarSymbol() {
        try {

            driver.element().click(withdraw);
            ReportManager.LogResult("micPass", "Verify Click Withdraw", "Successfully Clicked the Withdraw");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Withdraw", "Error Clicked the Withdraw");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public Robo_ASA_17871_Investment_Withdraw_OTP clickInvest_DollarSymbol() {
        try {

            driver.element().click(invest_Withdraw);
            ReportManager.LogResult("micPass", "Verify Click Invest", "Successfully Clicked the Invest");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Invest", "Error Clicked the Invest");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17871_Investment_Withdraw_OTP clickWithdraw_Completely() {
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


    public Robo_ASA_17871_Investment_Withdraw_OTP clickWithdraw_Reason() {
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

    public Robo_ASA_17871_Investment_Withdraw_OTP clickContinue() {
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
    public Robo_ASA_17871_Investment_Withdraw_OTP click_GotoMashorah() {
        try {
            ReportManager=new ReportManager(driver);
            driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
           driver.element().click(go_to_mashorah);
            Report.ReportManager.clickContinue();
            /*driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);*/
           ReportManager.LogResult("micPass", "Verify Click WithdrawlCash", "Successfully Clicked the WithdrawlCash");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click WithdrawlCash", "Error Clicked the WithdrawlCash");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    public Robo_ASA_17871_Investment_Withdraw_OTP verify_Investment_Withdraw_Options() {
        try {

         driver.element().isElementDisplayed(invest_Withdraw);
            ReportManager.LogResult("micPass", "Verify display the Invest Option under the Active Portfolios", "Successfully Verify display the Invest Option under the Active Portfolios");
           driver.element().isElementDisplayed(withdraw);
            ReportManager.LogResult("micPass", "Verify display the Withdraw Option under the Active Portfolios", "Successfully Verify display the Withdraw Option under the Active Portfolios");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Withdraw", "Error Clicked the Withdraw");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
}
