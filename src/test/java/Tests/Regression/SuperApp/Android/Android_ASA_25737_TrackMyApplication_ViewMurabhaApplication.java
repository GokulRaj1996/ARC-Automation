package Tests.Regression.SuperApp.Android;

import Helper.utils;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.LocalBrokrageFinancingPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25737_TrackMyApplication_ViewMurabhaApplication extends BaseTest {

    @Test(description = "ASA-25737||SP-18||ASA-13853 || View My Murabaha Applications List || Margin Lending Application || Verify that user can view list of All margin Lending Application with different status ")
    public void verify_TrackMyApplication_ViewMurabhaApplications() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("TrackMyApplication_ViewMurabhaApplication", scriptName);
            new Footer(driver).clickOnDiscover();
            new LocalBrokrageFinancingPage(driver).clickOnTrackMyApplicationsButton()
                    .verify_ListOfAllMarginLendingApplication();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            new TopBar(driver).clickOnBackBtn();
            new DiscoverPage(driver).moveToTop();
            new Footer(driver).clickOnHome();

        } catch (Exception e) {
            ReportManager.LogResult("micfail", "Error on vrify_TrackMyApplication_ViewMurabhaApplications ", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
