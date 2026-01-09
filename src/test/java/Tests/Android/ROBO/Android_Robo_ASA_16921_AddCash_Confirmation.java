package Tests.Android.ROBO;

import Pages.ROBO.SanityPages.Robo_ASA_16921_AddCash_Confirmation;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_16921_AddCash_Confirmation extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "ASA-16921||Robo|| Add Cash to Robo || Check the Confirmation screen (Source SAR & USD)- Android")
    public void verify_AddCash_Robo_Confirmation() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Add Cash to Robo Portfoilo", scriptname);
            new Robo_ASA_16921_AddCash_Confirmation(driver)
                    .verifyAddCash_Robo();
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Add the Cash to the Robo Portfolio", e.getMessage());
            e.printStackTrace();
        }
    }
}
