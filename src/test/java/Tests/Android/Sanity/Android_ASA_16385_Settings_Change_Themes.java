package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_11594_Settings_Change_Themes;
import Pages.Superapp.SanityPages.ASA_17595_SuperApp_LiteMode;
import org.testng.annotations.Test;

import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16385_Settings_Change_Themes extends BaseTest {

	ASA_11594_Settings_Change_Themes changetheme;
	ReportManager ReportManager;
	
	@Test(priority = 1)
	public void changeTheme() {		
		changetheme = new ASA_11594_Settings_Change_Themes(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("ChangeTheme",scriptname);
    	new ASA_17595_SuperApp_LiteMode(driver).click_ProfileIcon();
    		changetheme.changetheme();
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Change Themes","Error on Change Themes: /n"+e.getMessage());
			e.printStackTrace();
			
		}
	}

}
