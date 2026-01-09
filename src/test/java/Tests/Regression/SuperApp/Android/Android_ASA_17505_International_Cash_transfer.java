package Tests.Regression.SuperApp.Android;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Android_ASA_17505_International_Cash_transfer extends BaseTest {

    public void Android_ASA_17505_International_Cash_transfer(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By Int_Transfer = By.id("com.alrajhicapital:id/button_2");
    public static final By arc_account = By.id("com.alrajhicapital:id/source_card_arc_account");
    public static final By amount_input = By.id("com.alrajhicapital:id/ucm_amount_input");
    public static final By international_portfolio = By.id("com.alrajhicapital:id/source_card_international_market");
    public static final By select_Transfer_portfolio = By.id("com.alrajhicapital:id/transfer_option_0");//Transfer to 1sr row
    public static final By transferCash_button = By.id("com.alrajhicapital:id/transfer_cash_button");
    ReportManager ReportManager;

    @Test(description = "Settings || To validate the functionality of International_Cash_transfer || Android View")
    public void International_cash_Transfer() throws Exception {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            Report.ReportManager.CreateResultFile("Verify_user_able_to_navigate_portfolio_from_homepage",scriptname);
            driver.element().click(Int_Transfer);
            ReportManager.LogResult("micPass", "Click on Int Transfer", "Cash Transfer page should be dispalyed");
            driver.element().click(arc_account);
            ReportManager.LogResult("micPass", "select from account(saudhi portfolio)", "cash Transfer from account has selected");
            driver.element().click(amount_input);
            driver.element().typeAppend(amount_input, "1");
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Entered the cash amount", "Cash Transfer should be entered");
            driver.element().click(international_portfolio); //workaround need to select Internation but no Internation account is avail
            ReportManager.LogResult("micPass", "select International portfolio", "selected the type of portfolio");
            driver.element().click(select_Transfer_portfolio);   //selecting 1st row
            ReportManager.LogResult("micPass", "select the International account", "Selected account to cash Transfer");
            driver.element().click(transferCash_button);
            ReportManager.LogResult("micPass", "clicked the Transfer Cash", "Cash Transfer message should be displayed");
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.navigatetoHome();
            ReportManager.LogResult("micFail", "Cash Transfer to International account", "Cash Transfer to International account is failed");
            e.printStackTrace();


        }


    }
}





