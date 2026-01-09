package Tests.IOS.SuperApp.Sanity;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16393_Verify_Dividend_ListIOS;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16393_Verify_Dividend_List_IOS extends BaseTest {

	
	ASA_16393_Verify_Dividend_ListIOS VerifyDividendList;

	@Test(priority = 1)
	public void Verify_Divident_list() {
		VerifyDividendList = new ASA_16393_Verify_Dividend_ListIOS(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_Dividend_List",scriptname);
			VerifyDividendList.verifydividentlist();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_Dividend_List",
					"Error on Verify_Dividend_List: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
