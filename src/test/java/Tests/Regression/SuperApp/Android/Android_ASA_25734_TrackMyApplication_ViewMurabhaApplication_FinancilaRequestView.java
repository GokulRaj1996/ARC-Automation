package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.LocalBrokrageFinancingPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25734_TrackMyApplication_ViewMurabhaApplication_FinancilaRequestView extends BaseTest {

    @Test(description = "ASA-25734||SP-18||ASA-13853 || View My Murabaha Applications List || Margin Lending Application || Verify that app displays Message Iff User Has not Applied for LB Financial Request / Application")
    public void ViewMurabhaApplication_FinancilaRequestView() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("ViewMurabhaApplication_FinancilaRequestView", scriptName);
            new Footer(driver).clickOnDiscover();
            new LocalBrokrageFinancingPage(driver).clickOnTrackMyApplicationsButton()
                    .verify_ApplyLocalBrokeargeFinance_Link_Displayed();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            new TopBar(driver).clickOnBackBtn();
            new DiscoverPage(driver).moveToTop();
            new Footer(driver).clickOnHome();

        } catch (Exception e) {
            ReportManager.LogResult("micfail", "Error on ViewMurabhaApplication_FinancilaRequestView ", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
