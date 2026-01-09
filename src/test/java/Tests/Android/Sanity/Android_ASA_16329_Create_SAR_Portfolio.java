package Tests.Android.Sanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.PortfoliosPage;
import Pages.Superapp.Android.Survey;
import Pages.Superapp.SanityPages.ASA_10117_Create_SAR_Portfolio;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16329_Create_SAR_Portfolio extends BaseTest {

	
	
	ASA_10117_Create_SAR_Portfolio createSARportfolio;
	ReportManager ReportManager;
	
	@Test(priority = 1)
	public void createSARPortfolio() {
		
		createSARportfolio = new ASA_10117_Create_SAR_Portfolio(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
    	try {
    		ReportManager.CreateResultFile("Create_SAR_Portfolio",scriptname);

			new HomePage(driver).clickOnAllPortfolios();
			new PortfoliosPage(driver)
					.clickOnNewPortfolioBtn()
					.clickOnInvestmentFundLink()
					.enterPortFoiloName()
					.selectCurrency("SAR")
					.clickOnNextButton();
			new Survey(driver).closeSurvey();
				new PortfoliosPage(driver).validateFeedBack();//.clickOnConfirmButton()
					//.clickOnSubmitButton();
    		//createSARportfolio.createSARportfolio();
			BaseTest.executionStatus="Success";
		//	Report.ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
			e.printStackTrace();
			
		}

	}

}
