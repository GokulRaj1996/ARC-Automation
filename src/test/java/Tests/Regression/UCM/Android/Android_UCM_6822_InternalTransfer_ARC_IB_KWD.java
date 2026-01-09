package Tests.Regression.UCM.Android;

import Pages.Superapp.Android.DiscoverPage;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Report.ReportManager;

public class Android_UCM_6822_InternalTransfer_ARC_IB_KWD extends BaseTest {

	UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void InternalTransfer_ARC_IB_KWD() {
		
		UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_UCM_6822_InternalTransfer_ARC_IB_KWD",scriptname);
			//C004096167 - KWD
			UCMTransactionMasterPage.UCM_Tranactions("SuperAppDashboard","InternalTransfer", "ARC", "International Portfolios", "Portfolio1", "None","KWD");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "WithdrawCash",
					"Error on WithdrawCash : /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
