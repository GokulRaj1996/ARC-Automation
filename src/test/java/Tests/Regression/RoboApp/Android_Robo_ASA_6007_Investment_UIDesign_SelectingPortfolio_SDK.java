package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6007_Investment_UIDesign_SelectingPortfolio_SDK extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify UI Design of Selecting Portfolio (Through SDK")
    public void verify_UIDesign_SelectingPortfolio_SDK() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvetementFund_UIDesign_SelectingPortfolio", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            new InvestMyGoal(driver).click_achievingFunds()
                    .verify_UI_SelectingPortfolio();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvetementFund_UIDesign_SelectingPortfolio", e.getMessage());
         e.printStackTrace();
        }
    }

}
