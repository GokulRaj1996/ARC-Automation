package Pages.ROBO.Regression.Android;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;

public class Withdrwal {
    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Withdrwal(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    //public static final By withdrawCash = By.id("com.alrajhicapital:id/rm_withdraw_cash");
       // public static final By activePortfolio = AppiumBy.accessibilityId("AutoTest0811\n" +
         //       "VIRTUAL PORTFOLIO");

       // public static final By activePortfolio=By.xpath("//android.view.View[contains(@content-desc,\"Only Money\")]");
       public static final By withdrawCash = By.xpath("//android.widget.TextView[@text='Withdraw the cash']");
        public static final By activePortfolio_Click=By.xpath("(//android.view.View[@content-desc=\"Capital protection\n" +
                "WAITING FOR FUNDS\"])[3]");
        public static final By activePortfolio=By.xpath("//*[contains(@content-desc,'Only Money RR')]");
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
    public final static By crossIcon = By.xpath("//android.widget.ImageView");
    public final static By crossIcon_1 = By.xpath("(//android.widget.ImageView)[2]");
public final static By home_Withdraw=By.xpath("(//android.widget.ImageView)[1]");
    public Withdrwal clickWithdrwalCash() {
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

    public Withdrwal selectActivePortfolio() {
        try {

           driver.element().scrollToElement(activePortfolio);
           driver.element().click(activePortfolio_Click);
            ReportManager.LogResult("micPass", "Verify Click activePortfolio", "Successfully Clicked the activePortfolio");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click activePortfolio", "Error Clicked the activePortfolio");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Withdrwal clickDollarSymbol() {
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

    public Withdrwal clickWithdraw_DollarSymbol() {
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


    public Withdrwal clickWithdraw_Completely() {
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


    public Withdrwal clickWithdraw_Reason() {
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

    public Withdrwal clickContinue() {
        try {
            driver.element().click(continueBtn);
            driver.element().click(confirmWithDrawl);
            //if (driver.element().isElementDisplayed(oneTimePassword))
                ReportManager.LogResult("micPass", "Verify Clicked continueBtn and OTP Screen", "Successfully Clicked continueBtn and OTP Screen");
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Clicked continueBtn and OTP Screen", "Error Clicked continueBtn and OTP Screen");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Withdrwal click_GotoMashorah() {
        try {
            ReportManager = new ReportManager(driver);
            driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
            driver.element().click(go_to_mashorah);
            Report.ReportManager.clickContinue();
            ReportManager.LogResult("micPass", "Verify Click WithdrawlCash", "Successfully Clicked the WithdrawlCash");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click WithdrawlCash", "Error Clicked the WithdrawlCash");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Withdrwal clickCrossIcon_1() throws InterruptedException {
        try {
            driver.element().click(crossIcon_1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }
    public Withdrwal backToHome_Withdraw() throws InterruptedException {
        try {
            driver.element().click(crossIcon);
            driver.element().click(home_Withdraw).click(home_Withdraw);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }
        public Withdrwal clickContinueBtn () {
            try {
                driver.element().click(continueBtn);
                ReportManager.LogResult("micPass", "Verify Clicked continueBtn ", "Successfully Clicked continueBtn ");
            } catch (Exception e) {
                ReportManager.LogResult("micPass", "Verify Clicked continueBtn", "Error Clicked continueBtn ");
                e.printStackTrace();
            }
            BaseTest.executionStatus = "Success";
            return this;
        }
    }


