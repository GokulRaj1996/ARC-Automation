package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29018_investment_funds_Reports_redesign extends BaseTest {

	

	@Test(priority = 1)
	public void investment_funds_Reports_redesign() {
		String scriptName = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("investment_funds_Reports_redesign",scriptName);
			new Footer(driver).clickOnDiscover();
			new DiscoverPage(driver)
					.clickOnInvestmentFundTab()
					.clickOnInvestReporting();
			new ReportingInvestPage(driver)
					.autoInvestmentReport()
					.dividendReport()
					.cashTransReport();
			new TopBar(driver).clickOnBackBtn();
			new Footer(driver).clickOnHome();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "investment_funds_Reports_redesign",
					"Error on investment_funds_Reports_redesign /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
