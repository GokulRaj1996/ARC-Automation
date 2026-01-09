package Tests.Android.Prod;

import Tests.BaseTest;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.testng.annotations.Test;

import Pages.ProdValidation.ProdValidation;
import Report.ReportManager;

public class Production_HealthCheckLocal extends BaseTest {

	ProdValidation  CheckStockPrice ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void HealthCheckLocal() {
		
		CheckStockPrice  = new ProdValidation(driver);
		ReportManager = new ReportManager(driver);
		Calendar calander = Calendar.getInstance();
		SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yy_HH_mm_ss");
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Production_HealthCheck_"+formater.format(calander.getTime()),scriptname+"_"+formater.format(calander.getTime()));
			CheckStockPrice.CheckMarketPriceDetails();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddARBAccount ",
					"Error on AddARBAccount : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
