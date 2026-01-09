package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.IOS.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6504_SOurceOfCash_EndToEnd_Scenario_Discover extends BaseTest {

    @Test(description = "ASA-6504|| Choose Source of Cash] - End to End Scenario\" Discover - End to End Scenario (Through Side Menu)")
    public void verify_SourceOfCash_E2E_Scenario() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_SourceOfCash_E2E_Scenario", scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .VerifyAccountDetails();
            //.VerifyAccountDetails_Discover();
            BaseTest.executionStatus = "Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Source of Cash - End to End Scenario Discover - End to End Scenario", e.getMessage());
            e.printStackTrace();
        }

    }
}
