package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_16378_SaudiMarket_Verify_Action_MenuIOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17338_LB_Verify_Action_Menu_Functionality extends BaseTest {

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
