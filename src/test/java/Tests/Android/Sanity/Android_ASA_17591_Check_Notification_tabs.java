package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_17591_Check_Notification_tabs_Android;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_17591_Check_Notification_tabs extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	ASA_17591_Check_Notification_tabs_Android notification;
	
	
	@Test(priority=1)
  public void invite_friends() {
		
		superapplogin=new SuperAppLogin(driver);
		ReportManager=new ReportManager(driver);
		notification=new ASA_17591_Check_Notification_tabs_Android(driver);
		 String scriptname = this.getClass().getSimpleName();
		 try {
			 ReportManager.CreateResultFile("ASA_17591_Check_Notification_tabs_Android",scriptname);
			notification.check_notification();
			 	 ReportManager.TestCaseExecutiveSummary();
			} catch (Exception e) {
				ReportManager.LogResult("micFail", "Check_Notification_tabs", "Error on Check_Notification_tabs: /n" + e.getMessage());
				e.printStackTrace();

			}
		}
}
