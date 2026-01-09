package Tests.IOS.ROBO.Regression;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.IOS.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.IOS.Home_SDK;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6029_Investment_MinimumAmountValidation_SDK extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify \"Minimum amount validation (Through SDK")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvetementFund_MaximumAMount", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            new InvestMyGoal(driver).click_achievingFunds()
                    .verify_EqualAndGreaterThanMinimumAmount_SDK(JsonReaderutils.getValueByKey("RoboTestData", "MinimumAmount_USD"))
                    .verify_EqualAndGreaterThanMinimumAmount_SDK(JsonReaderutils.getValueByKey("RoboTestData", "GreaterThanMinimumAmount"));
            new TopBar(driver).clickOnBackBtn();
            new GoToMashorah_Portfolio(driver)//.clickOnGotoMashorah()
             .selectActivePortfolio_LongPress().click_ActivePortfolio_Invest();
            new InvestMyGoal(driver).verify_LessthanMinimumAmount_ActivePortfolio(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));
            BaseTest.executionStatus="Success";
             ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvetementFund_MaximumAMount", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
