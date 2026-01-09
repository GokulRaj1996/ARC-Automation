package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_3496_NavigateToProfileIcon extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_3601_ASW_3496_NavigateToProfileIcon() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_3496_NavigateToProfileIcon",scriptname);
			landingPage.clickUserAvatar();
//			landingPage.clickSettingsButtton();
			landingPage.verifyProfileIconDetails();


			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_3496_NavigateToProfileIcon",
					"Error on ASW_3601_ASW_3496_NavigateToProfileIcon: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}