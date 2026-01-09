package Tests.Android.Sanity;

import Pages.Superapp.IOS.SuperAppBioWithMPIN;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_16934_BiowithMPIN extends BaseTest{

	SuperAppBioWithMPIN superapplogin;
	ReportManager ReportManager;
	
    @Test(priority = 1)
    public void BioLoginwithMPIN() {
        superapplogin = new SuperAppBioWithMPIN(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_BioMetric_withMPIN",scriptname);
            superapplogin.bioLoginwithMPIN("Yes");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_BioMetric_Login_withMPIN",
                    "Error on Verify_BioMetric_Login_withMPIN: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
