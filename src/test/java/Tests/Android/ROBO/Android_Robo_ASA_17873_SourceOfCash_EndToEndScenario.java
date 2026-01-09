package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.ROBO.SanityPages.Robo_ASA_17864_Confirm_Investment_Details;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_17873_SourceOfCash_EndToEndScenario extends BaseTest {

    @Test(description = "ASA-17873|| Choose Source of Cash] - End to End Scenario\" (SDK) - End to End Scenario (Through SDK)")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Source of Cash - End to End Scenario (SDK) - End to End Scenario", scriptname);
            new Footer(driver).clickOnTradeBtn("Robo");
            new InvestMyGoal(driver)
                    .click_achievingFunds()
                    .VerifyAccountDetails();
            BaseTest.executionStatus = "Success";
           // Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Source of Cash - End to End Scenario (SDK) - End to End Scenario", e.getMessage());
            e.printStackTrace();
        }
    }
}