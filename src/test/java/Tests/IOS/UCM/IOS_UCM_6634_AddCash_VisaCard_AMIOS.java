package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6634_AddCash_VisaCard_AMIOS;
import Report.ReportManager;

public class IOS_UCM_6634_AddCash_VisaCard_AMIOS extends BaseTest {

	UCM_6634_AddCash_VisaCard_AMIOS AddCash_VisaCard_AMIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_VisaCard_AMIOS = new UCM_6634_AddCash_VisaCard_AMIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_VisaCard_AMIOS",scriptname);
			AddCash_VisaCard_AMIOS.AddCash_VisaCard_AMIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_VisaCard_AMIOS",
					"Error on AddCash_VisaCard_AMIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
