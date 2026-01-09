package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25732_TrackMyApplication_CancelMurabhaApplication extends BaseTest {

    @Test(description = "ASA_25732||SP-18||ASA-13853 || View My Murabaha Applications List || Margin Lending Application || Verify that user can Cancel the Application While Application is in progress")
    public void verify_TrackMyApplication_CancelMurabhaApplications() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_TrackMyApplication_CancelMurabhaApplications", scriptName);
            new Footer(driver).clickOnDiscover();
            new LocalBrokrageFinancingPage(driver).clickOnTrackMyApplicationsButton();
                new TrackYourApplication(driver).clickOnCancel_ApplicationProcessing(1)
                    .Verify_ConfirmationScreen_Cancel_MurabhaApplication();
                  //  .clickOnCancel_ApplicationProcessing();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            new TopBar(driver).clickOnBackBtn();
            new DiscoverPage(driver).moveToTop();
            new Footer(driver).clickOnHome();
        } catch (Exception e) {
            ReportManager.LogResult("micfail", "Error on verify_TrackMyApplication_CancelMurabhaApplications ", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
