package Tests.IOS.ROBO.Regression;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.IOS.Home_SDK;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6030_Investment_MaximumAmountValidation_SDK extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify \"Maximum amount validation (Through SuperApp side menu)")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvetementFund_MaximumAMount", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
           new InvestMyGoal(driver).click_achievingFunds()
                   .verify_LessthanMaxAmount_SDK(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMaximumAmount"))
                   .verify_EqualToMaximum_SDK(JsonReaderutils.getValueByKey("RoboTestData", "MaximumAmount_USD"))
                   .verify_GreaterThanMaximum_SDK(JsonReaderutils.getValueByKey("RoboTestData", "GreaterThanMaximumAmount_USD"));
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvetementFund_MaximumAMount", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
