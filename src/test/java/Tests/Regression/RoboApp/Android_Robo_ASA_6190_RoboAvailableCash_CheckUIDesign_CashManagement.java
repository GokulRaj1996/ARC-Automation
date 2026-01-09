package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6190_RoboAvailableCash_CheckUIDesign_CashManagement extends BaseTest {
    @Test(description = " Verify_UIDesign_RoboAvailableCashPortfolio_CashManagement")
    public void Verify_UIDesign_RoboAvailableCashPortfolio_CashManagement() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_UIDesign_RoboAvailableCashPortfolio_CashManagement", scriptname);
            new Home_SDK(driver).verify_CashManagement_AIRajhiBankAccount();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_UIDesign_RoboAvailableCashPortfolio_CashManagement", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
