package Tests.IOS.SuperApp.Sanity;

import org.testng.annotations.Test;


import Pages.Superapp.SanityPages.ASA_16389_Reset_password_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import java.util.Random;

public class IOS_ASA_16389_Reset_password extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16389_Reset_password_IOS forgetpass;
	

	@Test(priority = 1)
	  public void forget_passwd() {

		//superapplogin = new SuperAppLogin(driver);
		forgetpass= new ASA_16389_Reset_password_IOS(driver);
		String scriptname = this.getClass().getSimpleName();
		Random rand = new Random();
		int RN=rand.nextInt(999);
		try {
			ReportManager.CreateResultFile("ASA_16389_Reset_password",scriptname);
			
			// superapplogin.appLogin();
			forgetpass.passwd("Target@"+Integer.toString(RN));
			 ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Font Size",
					"Error on font size: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
	
	}

