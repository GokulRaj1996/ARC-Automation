package Tests.Android.Sanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.SaudiMarketOrders;
import Pages.Superapp.Android.SuperAppLogin;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_11697_Verify_Basket_Fuctionality;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16401_Verify_Basket_Fuctionality extends BaseTest {

	Pages.Superapp.Android.SuperAppLogin superapplogin;
	SaudiMarketOrders saudiMarketOrders;
	ReportManager ReportManager;
	Footer footer;
	@Test(priority = 1)
	public void Create_Basket_Verify_DeletedBasket_Visible() {
		superapplogin = new SuperAppLogin(driver);
		saudiMarketOrders = new SaudiMarketOrders(driver);
		footer = new Footer(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Regression_ASA_16401_Create_Basket_Verify_DeletedBasket_Visible", scriptname);
			footer.clickOnOrders();
			saudiMarketOrders.verifyDelete_ExecutedBasket();
			BaseTest.executionStatus="Success";
			//ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Create_Basket_Verify_DeletedBasket_Visible",
					"Error on Create_Basket_Verify_DeletedBasket_Visible: /n" + e.getMessage());
			e.printStackTrace();

		}
	}


	}
