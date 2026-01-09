package Tests.Regression.RoboApp;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6042_Investment_Verify_InvestmentAmountE2E_Scenario_Discover extends BaseTest {
    ReportManager ReportManager;
    @Test(description = " Define & Verify Investment Amount] -Verify_InvestAmount_E2E_Scenario_Discover")
    public void verify_InvestAmount_E2E_Scenario_Discover() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Verify_InvestAmount_E2E_Scenario_SDK", scriptname);
            new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver).click_InvestMyGoal()
                    //   .verify_AmountField()
                    .verify_GreaterThanMaximum(JsonReaderutils.getValueByKey("RoboTestData", "GreaterThanMaximumAmount_USD"))
                    .verify_LessthanMinimumAmount(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));

            //TODO:Need to find the exact locators for particular Portfolio

            /* new TopBar(driver).clickOnBackBtn();
            new GoToMashorah_Portfolio(driver).clickOnGotoMashorah()
                    .selectActivePortfolio_LongPress().click_ActivePortfolio_Invest();
            new InvestMyGoal(driver).verify_LessthanMinimumAmount_ActivePortfolio(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));*/
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvestAmount_E2E_Scenario_SDK", e.getMessage());
            e.printStackTrace();
        }
    }


}
