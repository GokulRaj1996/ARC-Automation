package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.PortfoliosPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17615_Invest_Navigation_Portfolio_HomeScreen extends BaseTest {
	
	@Test(priority = 1,groups = {"regression"})
	public void InvestPortfolioNavigation() {
		 String scriptname = this.getClass().getSimpleName();

    	try {
    		ReportManager.CreateResultFile("Verify_Portfolio_Navigation",scriptname);
			new HomePage(driver).clickOnAllPortfoliosBtn();
			new PortfoliosPage(driver).clickOnInvestFundsTab()
					.clickOnInvestFundPortfolioCard();
			new Footer(driver).clickOnHome();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Verify_Portfolio_Navigation","Error on Verify_Portfolio_Navigation: /n"+e.getMessage());
			e.printStackTrace();
		}

	}

}
