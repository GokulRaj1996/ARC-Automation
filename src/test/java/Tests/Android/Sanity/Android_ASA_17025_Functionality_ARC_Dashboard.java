package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_17025_Functionality_ARC_Dashboard;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17025_Functionality_ARC_Dashboard extends BaseTest {

    @Test(description = "ASA-17025||Dashboard || My Trading Area || To verify functionality of customize button - Android view")
    public void verify_Functionality_ARC_DashBoard() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Functionality_ARC_Dashboard", scriptname);
            new ASA_17025_Functionality_ARC_Dashboard(driver)
                    .verify_searchButton()
                    .total_balanceDisplay()
                    .verify_CTAButton_Display()
                    .verify_MyTradingTab_Display()
                    .verify_ExploreTab_Display()
                    .verify_ClickProfileIconAnd_MessageCenter();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
