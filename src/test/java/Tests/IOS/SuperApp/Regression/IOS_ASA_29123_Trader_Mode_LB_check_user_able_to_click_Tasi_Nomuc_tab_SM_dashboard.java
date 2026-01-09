package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29123_Trader_Mode_LB_check_user_able_to_click_Tasi_Nomuc_tab_SM_dashboard extends BaseTest {

    @Test(description = "IOS_ASA_29123_LB_check_user_able_to_click_Tasi_Nomuc_tab_SM_dashboard", groups = {"regression"})
    public void check_user_able_to_click_Tasi_Nomuc_tab_SM_dashboard() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29123_LB_check_user_able_to_click_Tasi_Nomuc_tab_SM_dashboard", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Saudi Market");
            new HomePage(driver)
                    .validate_Tasi_Numac_exist()
                    .click_Tasi_Numac();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29123_LB_check_user_able_to_click_Tasi_Nomuc_tab_SM_dashboard",
                    "Error on IOS_ASA_29123_LB_check_user_able_to_click_Tasi_Nomuc_tab_SM_dashboard: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
