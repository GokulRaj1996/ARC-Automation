package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16399_Setting_Change_FontSize;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16399_Setting_Change_FontSize extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16399_Setting_Change_FontSize changefontsize;
	ReportManager ReportManager;
	@Test(priority = 1)
	  public void fontchange_abc() {

		superapplogin = new SuperAppLogin(driver);
		changefontsize= new ASA_16399_Setting_Change_FontSize(driver);
		ReportManager=new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASA_16399_Setting_Change_FontSize",scriptname);
			// superapplogin.appLogin();;
			changefontsize.changefont();
			BaseTest.executionStatus="Success";
			Report.ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Font Size",
					"Error on font size: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
