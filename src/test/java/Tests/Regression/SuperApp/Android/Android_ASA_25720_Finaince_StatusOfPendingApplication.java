package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25720_Finaince_StatusOfPendingApplication extends BaseTest {
    @Test(description = "ASA-25809||SP-18||Murabaha || Edit Finance Allocation portfolio || Validate Pending PO Submission Status")


    public void verifyEditFinanceAllocation() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("EditFinanceAllocation", scriptName);
            new Footer(driver).clickOnDiscover();

            new LocalBrokrageFinancingPage(driver).clickOnTrackMyApplicationsButton();
            new TrackYourApplication(driver)
                    .verify_ApplicationSubmission("0");
                     BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new DiscoverPage(driver).moveToTop();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
                  } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on EditFinanceAllocation", e.getMessage());
        }
    }


}
