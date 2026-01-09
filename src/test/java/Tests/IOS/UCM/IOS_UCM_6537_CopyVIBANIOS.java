package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6537_CopyVIBANIOS;
import Report.ReportManager;

public class IOS_UCM_6537_CopyVIBANIOS extends BaseTest {

	UCM_6537_CopyVIBANIOS  CopyVIBAN ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void CopyVIBAN() {
		
		CopyVIBAN  = new UCM_6537_CopyVIBANIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("CopyVIBANIOS ",scriptname);
			CopyVIBAN.CopyVIBANIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "CopyVIBANIOS ",
					"Error on CopyVIBANIOS : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
