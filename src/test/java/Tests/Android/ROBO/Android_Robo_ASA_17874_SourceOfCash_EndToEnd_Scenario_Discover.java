package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.ROBO.SanityPages.Robo_ASA_17864_Confirm_Investment_Details;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_17874_SourceOfCash_EndToEnd_Scenario_Discover extends BaseTest {
    @Test(description = "ASA-17874|| Choose Source of Cash] - End to End Scenario\" Discover - End to End Scenario (Through SDK)")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Source of Cash - End to End Scenario Discover - End to End Scenario", scriptname);
            new Footer(driver).clickOnDiscover();
          //  new DiscoverPage(driver).clickOnProduct("Robo");
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .VerifyAccountDetails_Discover();
            BaseTest.executionStatus = "Success";
           // Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Source of Cash - End to End Scenario Discover - End to End Scenario", e.getMessage());
            e.printStackTrace();
        }
    }
}
