package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29141_Trader_Mode_IB_Check_user_allowed_select_International_DDL extends BaseTest {

    @Test(description = "IOS_ASA_29141_IB_Check_user_allowed_select_International_DDL", groups = {"regression"})
    public void Trader_Mode_IB_Check_user_allowed_select_International_DDL() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29141_IB_Check_user_allowed_select_International_DDL", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode();
            new Footer(driver).clickOnOrders();
            new TopBar(driver).checkAndSelectProductTrader("International");
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29141_IB_Check_user_allowed_select_International_DDL",
                    "Error on IOS_ASA_29141_IB_Check_user_allowed_select_International_DDL: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
