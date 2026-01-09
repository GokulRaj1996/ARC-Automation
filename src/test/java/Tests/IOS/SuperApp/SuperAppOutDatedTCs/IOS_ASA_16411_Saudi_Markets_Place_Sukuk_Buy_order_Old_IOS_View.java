package Tests.IOS.SuperApp.SuperAppOutDatedTCs;


import Pages.Superapp.IOS.Footer;
import org.testng.annotations.Test;


import Pages.Superapp.SanityPages.ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_IOS_View;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_Old_IOS_View extends BaseTest {
	
	SuperAppLogin superapplogin;
	ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_IOS_View sukuk_order;

  @Test(priority = 1)
  public void sukuk_place_buy()
  {
	  superapplogin = new SuperAppLogin(driver);
	  sukuk_order=new ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_IOS_View(driver);
	  String scriptname = this.getClass().getSimpleName();
	  
	  try {
		  ReportManager.CreateResultFile("Place_Sukuk_Buy_Order", scriptname);
		  sukuk_order.place_sukuk();
		  ReportManager.clickSkip();
		  //new OrdersPage(driver).clickOnSkipBtn();
		  new Footer(driver).clickOnHome();
		  ReportManager.TestCaseExecutiveSummary();
		}
	  catch (Exception e) {
		  ReportManager.LogResult("micFail", "Saudi Market Trade Place Sukuk Buy Order",
					"Error on Place Sukuk Buy Order: /n" + e.getMessage());
			e.printStackTrace();
			  
	}
  }
}

