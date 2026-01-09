package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_5911_Investment_Verify_Options_SourceOfCash_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] -Verify_Options_SourceOfCash_Discover ")
    public void Verify_Options_SourceOfCash_Discover () {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Options_SourceOfCash_Discover ", scriptname);
            new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver).click_InvestMyGoal()
                    .verify_Options_SourceOfCash()
                    .backToHome_Invest();
            BaseTest.executionStatus = "Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Options_SourceOfCash_Discover ", e.getMessage());
            e.printStackTrace();
        }
    }


}
