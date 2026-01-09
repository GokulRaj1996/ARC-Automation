package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_17570_Functionality_of_Profile_Settings_Android;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_17570_Functionality_of_Profile_Settings extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	ASA_17570_Functionality_of_Profile_Settings_Android profile;
	
	
	@Test(priority=1)
  public void profile_funct() {
		
		superapplogin=new SuperAppLogin(driver);
		ReportManager=new ReportManager(driver);
		profile=new ASA_17570_Functionality_of_Profile_Settings_Android(driver);
		 String scriptname = this.getClass().getSimpleName();
		 try {
			 ReportManager.CreateResultFile("ASA_17570_Functionality_of_Profile_Settings_Android",scriptname);
			 	profile.profile_setting();
				 BaseTest.executionStatus="Success";
			     Report.ReportManager.navigatetoHome();
			 	 ReportManager.TestCaseExecutiveSummary();
			} catch (Exception e) {
				ReportManager.LogResult("micFail", "Functionality of Profile r", "Error on Functionality of Profile: /n" + e.getMessage());
				e.printStackTrace();

			}
		}
}
