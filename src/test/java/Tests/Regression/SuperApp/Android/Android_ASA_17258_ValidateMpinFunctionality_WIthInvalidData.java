package Tests.Regression.SuperApp.Android;

import Pages.Superapp.SanityPages.ASA_9960_Create_SAR_PortfolioIOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17258_ValidateMpinFunctionality_WIthInvalidData extends BaseTest {

	ASA_9960_Create_SAR_PortfolioIOS createSARPortfolio;
	ReportManager ReportManager;
	
	
	@Test(priority = 1)
	public void MpinNegativeScenarioWithInvalidPassword() {
		createSARPortfolio = new ASA_9960_Create_SAR_PortfolioIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("ASA_17528MpinNegativeScenarioWithInvalidPassword",scriptname);

			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
			e.printStackTrace();
			
		}

	}

}
