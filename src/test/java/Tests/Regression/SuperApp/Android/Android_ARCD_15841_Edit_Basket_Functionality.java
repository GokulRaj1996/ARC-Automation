package Tests.Regression.SuperApp.Android;

import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_11697_Verify_Basket_Fuctionality;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ARCD_15841_Edit_Basket_Functionality extends BaseTest {

	SuperAppLogin superapplogin;
	ASA_11697_Verify_Basket_Fuctionality verifybasketfunctionality;
	ReportManager ReportManager;
	@Test(priority = 1)
	public void VerifyBasketFunctionality() {
		superapplogin = new SuperAppLogin(driver);
		verifybasketfunctionality = new ASA_11697_Verify_Basket_Fuctionality(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_Basket_Functionality",scriptname);
			verifybasketfunctionality.createBasket();
			verifybasketfunctionality.edit_Basket();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_Basket_Functionality",
					"Error on Verify_Basket_Functionality: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}
