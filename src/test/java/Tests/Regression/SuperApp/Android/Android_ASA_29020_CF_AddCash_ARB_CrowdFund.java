package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29020_CF_AddCash_ARB_CrowdFund extends BaseTest {

    @Test(description = " Android_ASA_29020_CrowdFund_AddCash_ARB to CF")
    public void verifyAddCashARBToCFPortfolio() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_regression_ASA_29020_verifyAddCashARBToCFPortfolio", scriptName);
            new TopBar(driver).checkAndDisableLiteMode().selectProductOption("crowdfund");
            new CashTransfersPage(driver)
                    .CF_Tranactions("TradersMode", "AddCash", "ARB", "CrowdFund", "CrowdFundPortfolio", "0901", "USD");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_regression_ASA_29020_verifyAddCashARBToCFPortfolio", e.getMessage());
        }
    }
}
