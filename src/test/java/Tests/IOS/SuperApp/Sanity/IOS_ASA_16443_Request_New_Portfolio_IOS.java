package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16443_Request_New_PortfolioIOS;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16443_Request_New_Portfolio_IOS extends BaseTest {

	
	ASA_16443_Request_New_PortfolioIOS RequestNewPortfolio;

	@Test(priority = 1)
	public void requestSaudiPortfolio() {
		RequestNewPortfolio = new ASA_16443_Request_New_PortfolioIOS(driver);
		String scriptName = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("IOS_ASA_16443_Request_New_Portfolio_IOS",scriptName);
			new Footer(driver).clickOnDiscover();
			new DiscoverPage(driver).clickOnMySaudiPortfolios();
			new SaudiPortfolioPage(driver).clickOnNewPortfolioUPM()
					.selectSaudiMarketOption()
					.verifyOnFeedBackSheetMsg("The new portfolio has been created successfully.");
			new Footer(driver).clickOnHome();
			new TopBar(driver).clickOnProfileIcon();
			new Profile_SettingsPage(driver).clickOnPortfolioPreferences();
			new PortfolioPreferences(driver).clickOnSaudiMarket()
					.verifyOnPortfolios(1);
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Request_New_Portfolio",
					"Error on Request_New_Portfolio: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
