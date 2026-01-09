package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29143_Trader_Mode_CF_Check_user_allowed_select_crowdFund_DDL extends BaseTest {

    @Test(description = "IOS_ASA_29146_InvestFundPageEndtoEnd", groups = {"regression"})
    public void CF_InternalTransfer_IBToCF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29143_CF_Check_user_allowed_select_crowdFund_DDL", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode();
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductTraderOption("crowd fund");
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29143_CF_Check_user_allowed_select_crowdFund_DDL",
                    "Error on IOS_ASA_29143_CF_Check_user_allowed_select_crowdFund_DDL: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
