package Tests.IOS.ROBO.Regression;


import Pages.ROBO.Regression.IOS.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.SanityPages.ASA_17077_IB_Stocks_Discover_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_5975_E2E_scenario_investment_process_SAR_invest_now_Discover extends BaseTest {


    @Test(description = "ASA-6095|| [Robo Advisory- Confirm Investment Details] - End to End Scenario -Discover")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Confirm button on Investment Confirmation page while performing Investment from Accounts_Discover", scriptname);
            ReportManager.clickSkip();
            new ASA_17077_IB_Stocks_Discover_IOS(driver)
                    .clickDiscoverBtn();
            ReportManager       .clickGotit();
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .selctSourceAndTo_SAR("400")
                    .clickTransfer()
                    .verify_TransferConfirmation()
                    .click_Cancel();
            //   .clickTransfer()
            //   .click_Confirm();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify Confirm button on Investment Confirmation page while performing Investment from Accounts_Discover:/n", e.getMessage());
            e.printStackTrace();
        }
    }
}
