package Tests.Android.Sanity;



import org.testng.annotations.Test;


import Pages.Superapp.SanityPages.ASA_16392_Reset_password;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import java.util.Random;

public class Android_ASA_16446_Forgot_Password extends BaseTest {
	SuperAppLogin superapplogin;
	ASA_16392_Reset_password forgetpass;
	

	@Test(priority = 1)
	  public void forget_passwd() {

		//superapplogin = new SuperAppLogin(driver);
		forgetpass= new ASA_16392_Reset_password(driver);
		String scriptname = this.getClass().getSimpleName();
		Random rand = new Random();
		int RN=rand.nextInt(999);
		try {
			ReportManager.CreateResultFile("ASA_16389_Reset_password",scriptname);
			
			forgetpass.passwd("Target@"+Integer.toString(RN));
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

