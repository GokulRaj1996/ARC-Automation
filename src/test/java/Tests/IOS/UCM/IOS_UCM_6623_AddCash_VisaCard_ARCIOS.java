package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6623_AddCash_Visa_ARCIOS;
import Report.ReportManager;

public class IOS_UCM_6623_AddCash_VisaCard_ARCIOS extends BaseTest {

	UCM_6623_AddCash_Visa_ARCIOS AddCash_VisaCard_ARCIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_VisaCard_ARCIOS = new UCM_6623_AddCash_Visa_ARCIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_VisaCard_ARCIOS",scriptname);
			AddCash_VisaCard_ARCIOS.AddCash_VisaCard_ARCIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_VisaCard_ARCIOS",
					"Error on AddCash_VisaCard_ARCIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
