package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4103_ASW_2152_2149_2150_CheckThatCustomerCanChoosePeriod1D5D3M6M1Y extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4103_ASW_2152_2149_2150_CheckThatCustomerCanChoosePeriod1D5D3M6M1Y() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4103_ASW_2152_2149_2150_CheckThatCustomerCanChoosePeriod1D5D3M6M1Y",scriptname);

			landingPage.clickStocksScreenerTab();
			stockScreenerPage.verifyToChooseThePeriodInCharts();
			stockScreenerPage.verifyToChooseGridsInCharts();
			stockScreenerPage.verifyAreaAndCandle();

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4103_ASW_2152_2149_2150_CheckThatCustomerCanChoosePeriod1D5D3M6M1Y",
					"Error on ASW_4103_ASW_2152_2149_2150_CheckThatCustomerCanChoosePeriod1D5D3M6M1Y: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}