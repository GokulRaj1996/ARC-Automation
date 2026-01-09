package Tests.IOS.UCM;

import Tests.BaseTest;
import org.testng.annotations.Test;

import Pages.UCM.IOS.UCM_6628_AddCash_Visa_LBIOS;
import Report.ReportManager;

public class IOS_UCM_6628_AddCash_VisaCard_LBIOS extends BaseTest {

	UCM_6628_AddCash_Visa_LBIOS AddCash_Visa_LBIOS;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void WithdrawCash_ARC_ARB() {
		
		AddCash_Visa_LBIOS = new UCM_6628_AddCash_Visa_LBIOS(driver);
		ReportManager = new ReportManager(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("AddCash_Visa_LBIOS",scriptname);
			AddCash_Visa_LBIOS.AddCash_VisaCard_LBIOS();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "AddCash_Visa_LBIOS",
					"Error on AddCash_Visa_LBIOS: /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
