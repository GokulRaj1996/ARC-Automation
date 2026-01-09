package Tests.IOS.ROBO.Regression;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.IOS.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.IOS.Home_SDK;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6047_Investment_Verify_InvestmentAmountE2E_Scenario_SDK extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] -Verify_InvestAmount_E2E_Scenario_SDK")
    public void verify_InvestAmount_E2E_Scenario_SDK() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvestAmount_E2E_Scenario_SDK", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            new InvestMyGoal(driver).click_achievingFunds()
                    //  .verify_AmountField()
                    .verify_GreaterThanMaximum_SDK(JsonReaderutils.getValueByKey("RoboTestData", "GreaterThanMaximumAmount_USD"))
                    .verify_LessthanMinimumAmount_SDK(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));
            new TopBar(driver).clickOnBackBtn();
            new GoToMashorah_Portfolio(driver).clickOnGotoMashorah()
                    .selectActivePortfolio_LongPress().click_ActivePortfolio_Invest();
            new InvestMyGoal(driver).verify_LessthanMinimumAmount_ActivePortfolio(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvestAmount_E2E_Scenario_SDK", e.getMessage());
            e.printStackTrace();
        }
    }


}
