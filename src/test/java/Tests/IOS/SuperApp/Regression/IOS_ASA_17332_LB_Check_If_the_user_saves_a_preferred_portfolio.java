package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Pages.Superapp.SanityPages.ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17332_LB_Check_If_the_user_saves_a_preferred_portfolio extends BaseTest {
	ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view save_prefered_portfolio;

	@Test(priority = 1)
	  public void verifyPreferredPortfolio() {
		save_prefered_portfolio= new ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view(driver);
		String scriptnameame = this.getClass().getSimpleName();
	
		try {
			ReportManager.CreateResultFile("User_Saves_a_preferred_portfolio", scriptnameame);
			new TopBar(driver).clickOnProfileIcon();
			new Profile_SettingsPage(driver).clickOnPortfolioPreferences();
			new PortfolioPreferences(driver)
					.clickOnSaudiMarket()
							.selectPreferredPortfolio();
			new TopBar(driver).clickOnBackBtn();
			//new Footer(driver).clickOnTradeBtn("Local");
			/*new Footer(driver).clickOnMarkets();
			new TradePadSaudiPage(driver)
					.clickOnAllStocksTab()
					.clickOnStock("2")
					.verifyPreferredPortfolio();
			new TopBar(driver).clickOnBackBtn()
					.clickOnBackBtn();*/
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Save Prefered Portfolio",
					"Error on Save Prefered Portfolio: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
	
	}

