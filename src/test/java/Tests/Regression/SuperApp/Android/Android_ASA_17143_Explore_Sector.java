package Tests.Regression.SuperApp.Android;

import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_17143_Explore_Sector;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17143_Explore_Sector extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;

    ASA_17143_Explore_Sector verifyExploreSector;

    @Test(priority = 1)
    public void verifyExploreSector() {
        ReportManager = new ReportManager(driver);
        verifyExploreSector = new ASA_17143_Explore_Sector(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Explore_Sector", scriptname);
            verifyExploreSector.verifyExploreSector();
            BaseTest.executionStatus="Success";
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Explore_Sector",
                    "Error on Verify_Explore_Sector: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
