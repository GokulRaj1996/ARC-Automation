package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6050_Investment_Validating_ChoosingThePortfolio_SelectingPortfolioScreen_SDK extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] -Android_Robo_ASA_6050_Investment_Validating_ChoosingThePortfolio_SelectingPortfolioScreen_SDK")
    public void verify_ChoosingThePortfolio_SelectingPortfolioScreen_SDK() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_ChoosingThePortfolio_SelectingPortfolioScreen_SDK", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            new InvestMyGoal(driver).click_achievingFunds();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_ChoosingThePortfolio_SelectingPortfolioScreen_SDK", e.getMessage());
            e.printStackTrace();
        }
    }


}
