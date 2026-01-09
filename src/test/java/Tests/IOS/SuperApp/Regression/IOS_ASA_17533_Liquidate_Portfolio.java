package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17533_Liquidate_Portfolio extends BaseTest {
	
	@Test(priority = 1,groups = {"regression"})
	public void LiquidatePortfolio() {
		 String scriptname = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("Verify_LiquidatePortfolio",scriptname);
			new TopBar(driver).checkAndDisableLiteMode();
			new TopBar(driver).checkAndSelectProduct("all products");
			new HomePage(driver).clickOnAllPortfoliosBtn();
			new PortfoliosPage(driver)
					.clickOnSaudiMarketTab()
					.clickOnSaudiMarketCard();
			new TopBar(driver).clickOn3DotsBtn();
			new SaudiPortfolioPage(driver)
					.clickOnLiquidatePortfolio()
					.clickOnSelectLiquidateHolding();
			new LiquidateHoldingsPage(driver)
					.selectHoldings("1")
					.editHoldingsValues("0")
					.clickOnConfirmLiquidateBtn()
					.validateOnSuccessTxt();
			BaseTest.executionStatus="Success";
			new Footer(driver).clickOnHome();
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Verify_LiquidatePortfolio","Error on Verify LiquidatePortfolio: /n"+e.getMessage());
			e.printStackTrace();
			
		}

	}

}
