package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.Home_SDK;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6026_Investment_VerifyAmountField_SDK extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify Invalid AmountFieldEditable (Through SDK")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvestmentFund_AmountFieldEditable", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            new InvestMyGoal(driver).click_achievingFunds();
                            //.verify_AmountField();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Verify_AmountFieldEditable", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
