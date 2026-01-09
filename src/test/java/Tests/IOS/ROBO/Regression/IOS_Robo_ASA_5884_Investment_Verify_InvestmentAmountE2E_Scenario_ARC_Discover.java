package Tests.IOS.ROBO.Regression;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_5884_Investment_Verify_InvestmentAmountE2E_Scenario_ARC_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] -Verify_InvestAmount_E2E_Scenario_ARC_Diacover")
    public void verify_InvestAmount_E2E_Scenario_ARC_Discover() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvestAmount_E2E_Scenario_ARC_Diacover", scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();

            new InvestMyGoal(driver).click_InvestMyGoal()
                    .selectSourceOFCash("ARCAccount", "USD")
                    .verify_EnterAmount(String.valueOf(JsonReaderutils.getValueByKey("RoboTestData", "MinimumAmount_USD")))
                    .selectToPortfolioUsingIndex(1)
                    .clickTransfer()
                    .verify_TransferConfirmation()
                    .click_Confirm();
            //TODO:otp
                    //.verify_OTPPageDisplay();
            BaseTest.executionStatus = "Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvestAmount_E2E_Scenario_ARC_Diacover", e.getMessage());
            e.printStackTrace();
        }
    }


}
