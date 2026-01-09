package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16423_Ehsan_Quick_Donation_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class IOS_ASA_16423_Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation extends BaseTest {

	ASA_16423_Ehsan_Quick_Donation_IOS ehsan_donation;
	SuperAppLogin superapplogin;

	@Test(priority = 1)
	public void ehsanquickdonation() {
		superapplogin=new SuperAppLogin(driver);
		ehsan_donation = new ASA_16423_Ehsan_Quick_Donation_IOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation_ehsan_donation", scriptname);
			ehsan_donation.ehsan_quick_donation();
			new TopBar(driver).clickOnBackBtn()
					.clickOnBackBtn()
					.clickOnBackBtn();
			new Footer(driver).clickOnHome();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Ehsan_Quick_Donation /n", "Error in Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation" + e.getMessage());
			e.printStackTrace();

		}

	}

}
