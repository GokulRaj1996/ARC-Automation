package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29022_CF_AddCash_ARC_CF extends BaseTest {
    CrowdFundsPage crowdFundPage;

    @Test
    public void verifyAddCashARCToCFPortfolio() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_regression_ASA_29022_verifyAddCashARCToCFPortfolio", scriptName);
            new TopBar(driver).checkAndDisableLiteMode().selectProductOption("crowdfund");
            new CashTransfersPage(driver).CF_Tranactions("TradersMode", "AddCash", "ARC", "CrowdFund", "Crowd Fund Portfolio", "0901", "USD");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_regression_ASA_29022_verifyAddCashARCToCFPortfolio", e.getMessage());
        }
    }
}
