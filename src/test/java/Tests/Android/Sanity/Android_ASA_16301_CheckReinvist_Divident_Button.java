package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10094_ASA_10097_CheckReinvist_Divident_Button;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16301_CheckReinvist_Divident_Button extends BaseTest {

	
	ASA_10094_ASA_10097_CheckReinvist_Divident_Button reinvestdivident;
	ReportManager ReportManager;
	
	@Test(priority = 1)
	public void VerifyReInvestToggleButton() {
		
		reinvestdivident = new ASA_10094_ASA_10097_CheckReinvist_Divident_Button(driver);
		ReportManager = new ReportManager(driver);
		 String scriptname = this.getClass().getSimpleName();

    	try {
    		ReportManager.CreateResultFile("Verify_ReInvest_Dividend_Button",scriptname);
			new HomePage(driver).clickOnInvestFundsTab()
					.clickOnFirstInvestPortfolio();
			new InvestPortfolioPage(driver).clickOn3dotMenu()
					.clickOnDividentListLink();
							new DividendPage(driver).verifyDividentList();
			//reinvestdivident.reinvestdividendbutton();
			BaseTest.executionStatus="Success";
			//Report.ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Verify ReInvest Dividend Button","Error on Verify ReInvest Dividend Button: /n"+e.getMessage());
			e.printStackTrace();
			
		}

	}

}
