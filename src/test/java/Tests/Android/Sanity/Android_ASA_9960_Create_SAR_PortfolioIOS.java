package Tests.Android.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_9960_Create_SAR_PortfolioIOS;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_9960_Create_SAR_PortfolioIOS extends BaseTest {

	ASA_9960_Create_SAR_PortfolioIOS createSARPortfolio;
	ReportManager ReportManager;
	
	
	@Test(priority = 1)
	public void createSARPOrtfolio() {
		createSARPortfolio = new ASA_9960_Create_SAR_PortfolioIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("Create_SAR_Portfolio",scriptname);
    		createSARPortfolio.createSARportfolio();
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
			e.printStackTrace();
			
		}

	}

}
