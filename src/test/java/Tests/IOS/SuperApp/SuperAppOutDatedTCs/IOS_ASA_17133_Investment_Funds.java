package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_17133_Investment_Funds_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_17133_Investment_Funds extends BaseTest {

	SuperAppLogin superapplogin;
	ReportManager ReportManager;
	ASA_17133_Investment_Funds_IOS invest_funds;
	
	
	@Test(priority=1)
  public void inve_fund() {
		
		superapplogin=new SuperAppLogin(driver);
		ReportManager=new ReportManager(driver);
		invest_funds=new ASA_17133_Investment_Funds_IOS(driver);
		 String scriptname = this.getClass().getSimpleName();
		 try {
			 ReportManager.CreateResultFile("Investment Fund view order",scriptname);
			 invest_funds.investment_funds_view_order();
			 	 
				ReportManager.TestCaseExecutiveSummary();
			} catch (Exception e) {
				ReportManager.LogResult("micFail", "Investment Fund view order", "Error on Investment fund view order: /n" + e.getMessage());
				e.printStackTrace();

			}
		}
}
