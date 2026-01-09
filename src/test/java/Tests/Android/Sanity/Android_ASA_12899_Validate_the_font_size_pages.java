package Tests.Android.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_12899_Validate_the_font_size_page;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class Android_ASA_12899_Validate_the_font_size_pages extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_12899_Validate_the_font_size_page changefontsize;

	@Test(priority = 1)
	  public void fontchange_abc() {

		superapplogin = new SuperAppLogin(driver);
		changefontsize= new ASA_12899_Validate_the_font_size_page(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Validate the font size",scriptname);
			// superapplogin.appLogin();;
			changefontsize.changefont();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Font Size",
					"Error on font size: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}
