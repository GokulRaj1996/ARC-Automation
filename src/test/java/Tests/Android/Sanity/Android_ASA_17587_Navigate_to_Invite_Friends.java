package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_17587_Navigate_to_Invite_Friends_Android;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_17587_Navigate_to_Invite_Friends extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	ASA_17587_Navigate_to_Invite_Friends_Android invite;
	
	
	@Test(priority=1)
  public void invite_friends() {
		
		superapplogin=new SuperAppLogin(driver);
		ReportManager=new ReportManager(driver);
		invite=new ASA_17587_Navigate_to_Invite_Friends_Android(driver);
		 String scriptname = this.getClass().getSimpleName();
		 try {
			 ReportManager.CreateResultFile("ASA_17587_Navigate_to_Invite_Friends_Android",scriptname);
			invite.Invite_friend();
			 	 ReportManager.TestCaseExecutiveSummary();
			} catch (Exception e) {
				ReportManager.LogResult("micFail", "Navigate to Invite", "Error on Navigate to Invite: /n" + e.getMessage());
				e.printStackTrace();

			}
		}
}
