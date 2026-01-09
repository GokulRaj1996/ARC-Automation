package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10325_Verify_Edit_Order;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_10325_Verify_Edit_Order extends BaseTest {

	SuperAppLogin superapplogin;
	ASA_10325_Verify_Edit_Order EditOrder;
	ReportManager ReportManager;
	@Test(priority = 1)
	public void VerifyTradeableRights() {
		superapplogin = new SuperAppLogin(driver);
		EditOrder = new ASA_10325_Verify_Edit_Order(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("VerifyEditOrder",scriptname);
			EditOrder.VerifyEditOrder();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_Edit_Order",
					"Error on Verify_Edit_Order: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
