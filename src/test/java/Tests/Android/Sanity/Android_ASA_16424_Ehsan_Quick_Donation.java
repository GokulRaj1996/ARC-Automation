package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16423_Ehsan_Quick_Donation_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16424_Ehsan_Quick_Donation extends BaseTest {

	ASA_16423_Ehsan_Quick_Donation_IOS ehsan_donation;
	SuperAppLogin superapplogin;

	@Test(priority = 1)
	public void ehsanquickdonation() {
		superapplogin=new SuperAppLogin(driver);
		ehsan_donation = new ASA_16423_Ehsan_Quick_Donation_IOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASA_16424_Ehsan_Quick_Donation", scriptname);
			ehsan_donation.ehsan_quick_donation();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Ehsan_Quick_Donation /n", "Error in Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation" + e.getMessage());
			e.printStackTrace();

		}

	}
	
}
