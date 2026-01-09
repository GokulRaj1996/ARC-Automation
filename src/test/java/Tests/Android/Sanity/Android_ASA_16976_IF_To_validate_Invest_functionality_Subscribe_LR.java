package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import org.testng.annotations.Test;
import Report.ReportManager;
import Tests.BaseTest;
import Pages.Superapp.SanityPages.ASA_16976_IF_To_validate_Invest_functionality_Subscribe_LR;

public class Android_ASA_16976_IF_To_validate_Invest_functionality_Subscribe_LR extends BaseTest {

	
	ReportManager ReportManager;
	
	ASA_16976_IF_To_validate_Invest_functionality_Subscribe_LR  investment_fund;
	
	
	@Test(priority = 1)
	public void investment() {
		
		ReportManager = new ReportManager(driver);
		investment_fund = new ASA_16976_IF_To_validate_Invest_functionality_Subscribe_LR (driver);
		 String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("ASA_16976_IF_To_validate_Invest_functionality_Subscribe_LR",scriptname);
			new Footer(driver).clickOnDiscover();
			new DiscoverPage(driver).clickOnInvestmentTab()
					.clickOnExploreFundsBtn();
			new InvestPortfolioPage(driver).clickSmartInvestment()
					.clickFirstPortfolio()
					.clickInvestBtn()
					.verify_DisplayMaxtBtn()
					.clickChangeOfSource()
					.selectTheSourceOfCash()
					.enterAmount(10)
					.clickPlaceOrderBtn()
					.clickAcknoweledge()
					.clickAcceptTerms()
					.clickConfrimBtn();
			//new CashTransfersPage(driver).enterOtp();
			BaseTest.executionStatus="Success";
			//Report.ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Investment Fund To validate Invest functionality Subscribe",
					"Error on Investment Fund to validate functionality subscribe: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
