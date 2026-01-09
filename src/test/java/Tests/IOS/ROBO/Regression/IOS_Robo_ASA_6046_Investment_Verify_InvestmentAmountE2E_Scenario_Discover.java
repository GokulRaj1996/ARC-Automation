package Tests.IOS.ROBO.Regression;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.IOS.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6046_Investment_Verify_InvestmentAmountE2E_Scenario_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] -Verify_InvestAmount_E2E_Scenario_SDK")
    public void verify_InvestAmount_E2E_Scenario_SDK() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvestAmount_E2E_Scenario_SDK", scriptname);
         new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver).click_InvestMyGoal()
                 //   .verify_AmountField()
                     .verify_GreaterThanMaximum(JsonReaderutils.getValueByKey("RoboTestData", "GreaterThanMaximumAmount_USD"))
                    .verify_LessthanMinimumAmount(JsonReaderutils.getValueByKey("RoboTestData","LessThanMinimumAmount_USD"))
                    .verify_LessthanMinimumAmount_ActivePortfolio(JsonReaderutils.getValueByKey("RoboTestData","LessThanMinimumAmount_USD"));
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvestAmount_E2E_Scenario_SDK", e.getMessage());
        e.printStackTrace();
        }
    }


}
