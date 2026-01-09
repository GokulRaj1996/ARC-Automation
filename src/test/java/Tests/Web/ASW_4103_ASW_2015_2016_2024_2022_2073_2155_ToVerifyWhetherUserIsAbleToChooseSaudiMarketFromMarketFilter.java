package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4103_ASW_2015_2016_2024_2022_2073_2155_ToVerifyWhetherUserIsAbleToChooseSaudiMarketFromMarketFilter extends BaseTestWeb {
	@Test(priority = 1)
	public void ASW_4103_ASW_2015_2016_2024_2022_2073_2155_ToVerifyWhetherUserIsAbleToChooseSaudiMarketFromMarketFilter() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_4103_ASW_2015_2016_2024_2022_2073_2155_ToVerifyWhetherUserIsAbleToChooseSaudiMarketFromMarketFilter",scriptname);
			landingPage.clickStocksScreenerTab();
			stockScreenerPage.verifySaudiMarket();
			stockScreenerPage.verifyIndexFilter();
			stockScreenerPage.verifySectorFilter();
			stockScreenerPage.verifyOverviewDetails();

			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_4103_ASW_2015_2016_2024_2022_2073_2155_ToVerifyWhetherUserIsAbleToChooseSaudiMarketFromMarketFilter",
					"Error on ASW_4103_ASW_2015_2016_2024_2022_2073_2155_ToVerifyWhetherUserIsAbleToChooseSaudiMarketFromMarketFilter: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}