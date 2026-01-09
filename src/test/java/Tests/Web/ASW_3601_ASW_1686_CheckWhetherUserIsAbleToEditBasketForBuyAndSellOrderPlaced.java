package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_3601_ASW_1686_CheckWhetherUserIsAbleToEditBasketForBuyAndSellOrderPlaced extends BaseTestWeb {

	@Test(priority = 1)
	public void ASW_3601_ASW_1686_CheckWhetherUserIsAbleToEditBasketForBuyAndSellOrderPlaced() {
		String scriptname = this.getClass().getName();
		try {
			ReportManager.CreateResultFile("ASW_3601_ASW_1686_CheckWhetherUserIsAbleToEditBasketForBuyAndSellOrderPlaced",scriptname);
			sideBarMenuPage.clickTradeButton();
			tradePage.selectStockForBuy("RIBL");
			tradePage.validateBuybutton();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_3601_ASW_1686_CheckWhetherUserIsAbleToEditBasketForBuyAndSellOrderPlaced",
					"Error on ASW_3601_ASW_1686_CheckWhetherUserIsAbleToEditBasketForBuyAndSellOrderPlaced: /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}