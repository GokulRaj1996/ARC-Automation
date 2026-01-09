package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.SanityPages.ASA_17025_Functionality_ARC_Dashboard;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17025_Functionality_ARC_Dashboard extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "ASA-17025||Dashboard || My Trading Area || To verify functionality of customize button - Android view")
    public void verify_Functionality_ARC_DashBoard() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Verify_Functionality_ARC_Dashboard", scriptname);
            new HomePage(driver)
                   .verify_searchButton()
                    .total_balanceDisplay()
                    .verify_CTAButton_Display()
                    .verify_MyTradingTab_Display()
                    .verify_ExploreTab_Display();
                   // .verify_ClickProfileIconAnd_MessageCenter();
            BaseTest.executionStatus="Success";
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
