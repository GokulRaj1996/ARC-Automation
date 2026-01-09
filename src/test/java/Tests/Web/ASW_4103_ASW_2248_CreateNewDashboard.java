package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4103_ASW_2248_CreateNewDashboard extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4103_ASW_2248_CreateNewDashboard() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4103_ASW_2248_CreateNewDashboard",scriptname);

landingPage.createNewDashboardEditAndDelete("testDashboard1","updatedTestDashboard");
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4103_ASW_2248_CreateNewDashboard",
					"Error on ASW_4103_ASW_2248_CreateNewDashboard: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}