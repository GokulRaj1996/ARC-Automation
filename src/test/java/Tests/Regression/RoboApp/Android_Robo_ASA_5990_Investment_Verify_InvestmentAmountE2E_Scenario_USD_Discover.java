package Tests.Regression.RoboApp;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_5990_Investment_Verify_InvestmentAmountE2E_Scenario_USD_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] -Verify_InvestAmount_E2E_Scenario_USD_Discover")
    public void verify_InvestAmount_E2E_Scenario_USD_Discover() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvestAmount_E2E_Scenario_USD_Discover", scriptname);
            new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver).click_InvestMyGoal()
                    .selectSourceOFCash("ARBAccount", "USD")
                    .verify_EnterAmount(String.valueOf(JsonReaderutils.getValueByKey("RoboTestData", "MinimumAmount_USD")))
                    .selectToPortfolioUsingIndex(1)
                    .clickTransfer()
                 //   .verify_ConfirmationDetails_USD()
                    .click_Confirm();
            //TODO:Otp Issue
                    //.verify_OTPPageDisplay();
            BaseTest.executionStatus = "Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvestAmount_E2E_Scenario_USD_SDK", e.getMessage());
            e.printStackTrace();
        }
    }


}
