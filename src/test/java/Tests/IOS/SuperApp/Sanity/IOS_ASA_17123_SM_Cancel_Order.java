package Tests.IOS.SuperApp.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_17123_SM_Cancel_Order;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_17123_SM_Cancel_Order extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	ASA_17123_SM_Cancel_Order cancel_order;
	
	
	@Test(priority=1)
  public void cancel_order() {
		
		superapplogin=new SuperAppLogin(driver);
		ReportManager=new ReportManager(driver);
		cancel_order=new ASA_17123_SM_Cancel_Order(driver);
		 String scriptname = this.getClass().getSimpleName();
		 try {
			 ReportManager.CreateResultFile("Cancel Order",scriptname);
				cancel_order.cancel_order();
				ReportManager.TestCaseExecutiveSummary();
			} catch (Exception e) {
				ReportManager.LogResult("micFail", "Cancel Order", "Error on Cancel Order: /n" + e.getMessage());
				e.printStackTrace();

			}
		}
}
