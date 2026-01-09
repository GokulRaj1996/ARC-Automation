package Tests.Android.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_14223_Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class Android_ASA_14223_Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation extends BaseTest {

	ASA_14223_Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation ehsan_donation;
	SuperAppLogin superapplogin;

	@Test(priority = 1)
	public void createSARPOrtfolio() {
		superapplogin=new SuperAppLogin(driver);
		ehsan_donation = new ASA_14223_Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation ehsan_donation", scriptname);
			ehsan_donation.ehsan_quick_donation();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Ehsan_Quick_Donation /n", "Error in Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation" + e.getMessage());
			e.printStackTrace();

		}

	}

}
