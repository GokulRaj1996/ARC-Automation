package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.IOS.Smoke_LB_VerifyBuyOrder;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_Smoke_SM_VerifyBuyOrder extends BaseTest {

	SuperAppLogin superapplogin;
	Smoke_LB_VerifyBuyOrder SMBuyOrder;
	ReportManager ReportManager;
	@Test(priority = 1)
	public void SM_Verify_Buy_Order() {
		superapplogin = new SuperAppLogin(driver);
		SMBuyOrder = new Smoke_LB_VerifyBuyOrder(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("SM_Verify_BuyOrder",scriptname);
			SMBuyOrder.SMVerifyBuyOrder();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "SM_Verify_BuyOrder",
					"Error on SM_Verify_BuyOrder: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
