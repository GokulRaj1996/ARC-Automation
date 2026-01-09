package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29140_Trader_Mode_LB_Check_user_allowed_select_SaudiMarket_DDL extends BaseTest {

    @Test(description = "IOS_ASA_29140_LB_Check_user_allowed_select_Saudimarket_DDL", groups = {"regression"})
    public void Trader_Mode_LB_Check_user_allowed_select_SaudiMarket_DDL() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29140_LB_Check_user_allowed_select_Saudimarket_DDL", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode();
            new Footer(driver).clickOnOrders();
            new TopBar(driver).checkAndSelectProductTrader("Saudi Market");
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29140_LB_Check_user_allowed_select_Saudimarket_DDL",
                    "Error on IOS_ASA_29140_LB_Check_user_allowed_select_Saudimarket_DDL: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
