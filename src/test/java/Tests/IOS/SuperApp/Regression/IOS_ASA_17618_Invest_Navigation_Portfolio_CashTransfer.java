package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.sound.sampled.Port;

public class IOS_ASA_17618_Invest_Navigation_Portfolio_CashTransfer extends BaseTest {
	
	@Test(priority = 1,groups = {"regression"})
	public void InvestCashTransferNavigation() {
		 String scriptName = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("IOS_ASA_17618_Invest_Navigation_Portfolio_CashTransfer",scriptName);
//			new Footer(driver).clickOnDiscover();
//			new DiscoverPage(driver).clickOnInvestmentFundTab()
//					.clickOnMyInvestmentPortfoliosBtn();
			new HomePage(driver).clickOnAllPortfoliosBtn();
			new PortfoliosPage(driver).clickOnInvestFundsTab()
					.clickOnInvestFundPortfolioCard();
			new InvestPortfolioPage(driver).verifyOnTransferBtns();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Verify_Portfolio_CashTransfer","Error on Verify_Portfolio_CashTransfer: /n"+e.getMessage());
			e.printStackTrace();
		}

	}

}
