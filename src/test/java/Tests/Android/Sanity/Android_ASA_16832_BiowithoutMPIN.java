package Tests.Android.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.SuperAppBioWithMPIN;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_16832_BiowithoutMPIN extends BaseTest{

	SuperAppBioWithMPIN superapplogin;
	ReportManager ReportManager;
	
    @Test(priority = 1)
    public void BioLoginwithoutMPIN() {
        superapplogin = new SuperAppBioWithMPIN(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_BioMetric_withoutMPIN",scriptname);
            superapplogin.bioLoginwithMPIN(JsonReaderutils.getValueByKey("Testdata","bioLoginwithMPIN"));
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_BioMetric_Login_withoutMPIN",
                    "Error on Verify_BioMetric_Login_withoutMPIN: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
