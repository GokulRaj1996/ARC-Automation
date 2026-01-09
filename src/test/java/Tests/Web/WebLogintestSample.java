package Tests.Web;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Regression.UCM.Android.*;
import Pages.Web.WebLogin;
import Report.ReportManager;

public class WebLogintestSample extends BaseTest {

	WebLogin  WebLogin ;
	ReportManager ReportManager;
	//ASW_301
	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		if (loginStatus) {
			System.out.println("SuccessfullyLogintoWeb");
		}else {
			System.out.println("Error on Login");
		}
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
