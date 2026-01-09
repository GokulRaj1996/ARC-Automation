package Tests.Android.Sanity;


import Tests.BaseTest;
import org.testng.annotations.Test;


import Pages.Superapp.SanityPages.ASA_13834_Saudi_Market_Trade_Place_Sukuk_Buy_order;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class Android_ASA_13834_Saudi_Market_Trade_Place_Sukuk_Buy_order extends BaseTest {
	
	SuperAppLogin superapplogin;
	ASA_13834_Saudi_Market_Trade_Place_Sukuk_Buy_order sukuk_order;

  @Test(priority = 1)
  public void sukuk_place_buy()
  {
	  superapplogin = new SuperAppLogin(driver);
	  sukuk_order=new ASA_13834_Saudi_Market_Trade_Place_Sukuk_Buy_order(driver);
	  String scriptname = this.getClass().getSimpleName();
	  
	  try {
		  ReportManager.CreateResultFile("Place Sukuk Buy Order", scriptname);
		  sukuk_order.place_sukuk();
		  ReportManager.TestCaseExecutiveSummary();
		}
	  catch (Exception e) {
		  ReportManager.LogResult("micFail", "Saudi Market Trade Place Sukuk Buy Order",
					"Error on Place Sukuk Buy Order: /n" + e.getMessage());
			e.printStackTrace();
			  
	}
  }
}

