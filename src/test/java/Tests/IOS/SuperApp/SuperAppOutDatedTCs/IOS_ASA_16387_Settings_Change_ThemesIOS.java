package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_11595_Settings_Change_ThemesIOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16387_Settings_Change_ThemesIOS extends BaseTest {

	SuperAppLogin superapplogin;
	ASA_11595_Settings_Change_ThemesIOS changetheme;
	

	@Test(priority = 1)
	public void changeTheme() {
		
		changetheme = new ASA_11595_Settings_Change_ThemesIOS(driver);
		String scriptname = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("ChangeTheme",scriptname);
    		changetheme.changetheme();
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Change Themes","Error on Change Themes: /n"+e.getMessage());
			e.printStackTrace();
			
		}
	}

}
