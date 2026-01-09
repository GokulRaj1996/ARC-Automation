package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6491_Check_GoToMashorahButtonDisplay_NonRoboCustomer extends BaseTest {
    @Test(description = "Add Mashorah to ARC Quick Action] - Check whether Go to Mashorah button is displayed ")
    public void verify_Validate_InvestmentAmount_GoToMashorah() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Goto_Mashorah_button_displayed", scriptname);
            new Home_SDK(driver).clickQuickAction()
                    .click_AIRajhiMashorah()
                    .verify_RoboSDKPage();
            BaseTest.executionStatus = "Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Goto_Mashorah_button_displayed", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
