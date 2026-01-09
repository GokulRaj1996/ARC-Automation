package Tests.IOS.ROBO.Sanity;

import Pages.Superapp.SanityPages.ASA_17077_IB_Stocks_Discover_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario extends BaseTest {

    @Test(description = "ASA-16504|| Choose Source of Cash] - End to End Scenario\" (SDK) - End to End Scenario (Through SDK)")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Source of Cash - End to End Scenario Discover - End to End Scenario", scriptname);
            Report.ReportManager.clickSkip();
            new ASA_17077_IB_Stocks_Discover_IOS(driver)
                    .clickDiscoverBtn()
                    .clickGotItBtn();
            new Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(driver)
                    .click_InvestMyGoal();
            new Robo_ASA_6504_SourceOfCash_EndToEnd_Scenario_IOS(driver)
                    .VerifyAccountDetails();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Source of Cash - End to End Scenario (SDK) - End to End Scenario", e.getMessage());
            e.printStackTrace();
        }
    }
}
