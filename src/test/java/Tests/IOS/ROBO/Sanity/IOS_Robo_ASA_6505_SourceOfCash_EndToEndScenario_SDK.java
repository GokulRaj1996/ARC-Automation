package Tests.IOS.ROBO.Sanity;

import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Pages.ROBO.SanityPages.Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6505_SourceOfCash_EndToEndScenario_SDK extends BaseTest {

    @Test(description = "ASA-6505|| Choose Source of Cash] - End to End Scenario\" (SDK) - End to End Scenario (Through SDK)")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Source of Cash - End to End Scenario (SDK) - IOS", scriptname);
            Report.ReportManager.clickSkip();

            new Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction(driver)
                    .clickQuickAction();
            new Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(driver)
                    .click_AIRajhiMashorah_IOS()
                    .click_achievingFunds()
                    .selctSourceAndTo_SDK("400");
            new Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario_IOS(driver)
                    .VerifyAccountDetails();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Source of Cash - End to End Scenario (SDK) - IOS", e.getMessage());
            e.printStackTrace();
        }
    }
}