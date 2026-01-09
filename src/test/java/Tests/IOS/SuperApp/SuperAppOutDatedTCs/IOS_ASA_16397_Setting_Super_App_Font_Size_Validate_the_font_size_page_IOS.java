package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Tests.BaseTest;
import org.testng.annotations.Test;


//import Pages.ASA_12563_International_Brokerage_Portfolio_To_verify_the_functionality_of_portfolio_from_home_screen;
import Pages.Superapp.SanityPages.ASA_16397_Setting_Super_App_Font_Size_Validate_the_font_size_page_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class IOS_ASA_16397_Setting_Super_App_Font_Size_Validate_the_font_size_page_IOS extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16397_Setting_Super_App_Font_Size_Validate_the_font_size_page_IOS changefontsize;

	@Test(priority = 1)
	  public void fontchange_abc() {

		superapplogin = new SuperAppLogin(driver);
		changefontsize= new ASA_16397_Setting_Super_App_Font_Size_Validate_the_font_size_page_IOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Validate the font size_IOS",scriptname);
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
