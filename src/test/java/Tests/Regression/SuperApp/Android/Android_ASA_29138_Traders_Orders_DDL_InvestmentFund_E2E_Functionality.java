package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradersModePage_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29138_Traders_Orders_DDL_InvestmentFund_E2E_Functionality extends BaseTest {

    @Test(description = "ARCD-20291 || Traders Mode: Orders- All products || Check whether user is allowed to select any product from the DDL (Crowd Funds)E2E")

    public void verify_DashBoard_AM_E2E_Functionality() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29138_verify_DashBoard_Crowd_E2E_Functionality", scriptName);
            new TopBar(driver).checkAndEnableLiteMode();
            new TopBar(driver).selectProductTraderOption("investment");
            new TradersModePage_SP24(driver)
                    .Validate_SelectedProducts("InvestmentFund");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verify_DashBoard_Saudi_E2E_Functionality", e.getMessage());


            e.printStackTrace();
        }
    }
}
