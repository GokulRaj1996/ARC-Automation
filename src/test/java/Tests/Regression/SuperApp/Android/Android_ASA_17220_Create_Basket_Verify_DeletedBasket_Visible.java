package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.SaudiMarketOrders;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17220_Create_Basket_Verify_DeletedBasket_Visible extends BaseTest {

	SuperAppLogin superapplogin;
	SaudiMarketOrders saudiMarketOrders;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void Create_Basket_Verify_DeletedBasket_Visible() {
		superapplogin = new SuperAppLogin(driver);
		saudiMarketOrders=new SaudiMarketOrders(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Regression_ASA_17220_Create_Basket_Verify_DeletedBasket_Visible", scriptname);
			saudiMarketOrders.createBasket()
					.clickDeleteBasket();
			BaseTest.executionStatus="Success";
		//	ReportManager.navigatetoHome();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Create_Basket_Verify_DeletedBasket_Visible",
					"Error on Create_Basket_Verify_DeletedBasket_Visible: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

}