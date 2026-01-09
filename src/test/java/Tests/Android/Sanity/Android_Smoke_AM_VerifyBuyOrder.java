package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.IOS.Smoke_AM_VerifyBuyOrder;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_Smoke_AM_VerifyBuyOrder extends BaseTest {

	SuperAppLogin superapplogin;
	Smoke_AM_VerifyBuyOrder AMBuyOrder;
	ReportManager ReportManager;
	@Test(priority = 1)
	public void AM_Verify_Buy_Order() {
		superapplogin = new SuperAppLogin(driver);
		AMBuyOrder = new Smoke_AM_VerifyBuyOrder(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AM_VerifyBuyOrder",scriptname);
			AMBuyOrder.AMVerifyBuyOrder();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AM_VerifyBuyOrder",
					"Error on AM_VerifyBuyOrder: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
