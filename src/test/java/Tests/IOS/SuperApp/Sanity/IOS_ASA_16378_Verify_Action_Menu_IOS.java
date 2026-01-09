package Tests.IOS.SuperApp.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16378_SaudiMarket_Verify_Action_MenuIOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16378_Verify_Action_Menu_IOS extends BaseTest {

	SuperAppLogin superapplogin;
	ASA_16378_SaudiMarket_Verify_Action_MenuIOS verifyActionMenu;
	

	@Test(priority = 1)
	public void Verify_Action_Menu() {
		
		verifyActionMenu = new ASA_16378_SaudiMarket_Verify_Action_MenuIOS(driver);
		String scriptname = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("Verify_Action_Menu",scriptname);
    		verifyActionMenu.verifyActionMenu();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Verify_Action_Menu","Error on Verify_Action_Menu: /n"+e.getMessage());
			e.printStackTrace();
			
		}
	}

}
