package Tests.IOS.ROBO.Regression;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.IOS.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6038_Investment_MinimumAmountValidation_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify \"Minimum amount validation (Through SuperApp side menu)")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvestmentFund_MinimumAmount", scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new InvestMyGoal(driver).click_InvestMyGoal()
                    .verify_EqualAndGreaterThanMinimumAmount(JsonReaderutils.getValueByKey("RoboTestData", "MinimumAmount_USD"))
                    .verify_EqualAndGreaterThanMinimumAmount(JsonReaderutils.getValueByKey("RoboTestData", "GreaterThanMinimumAmount"))
                    .verify_LessthanMinimumAmount(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));
            new TopBar(driver).clickOnBackBtn();
            new GoToMashorah_Portfolio(driver).clickOnGotoMashorah().selectActivePortfolio_LongPress().click_ActivePortfolio_Invest();
            new InvestMyGoal(driver).verify_LessthanMinimumAmount_ActivePortfolio(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvestmentFund_MinimumAmount", e.getMessage());
          e.printStackTrace();
        }
    }


}
