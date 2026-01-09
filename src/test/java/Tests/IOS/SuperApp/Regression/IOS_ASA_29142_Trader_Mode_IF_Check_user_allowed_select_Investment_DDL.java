package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29142_Trader_Mode_IF_Check_user_allowed_select_Investment_DDL extends BaseTest {

    @Test(description = "IOS_ASA_29142_IF_Check_user_allowed_select_Investment_DDL", groups = {"regression"})
    public void CF_InternalTransfer_IBToCF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29142_IF_Check_user_allowed_select_Investment_DDL", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode();
            new Footer(driver).clickOnOrders();
            new TopBar(driver).checkAndSelectProductTrader("Investment Fund");
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29142_IF_Check_user_allowed_select_Investment_DDL",
                    "Error on IOS_ASA_29142_IF_Check_user_allowed_select_Investment_DDL: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
