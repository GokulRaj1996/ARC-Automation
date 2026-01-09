package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.SanityPages.ASA_16841_Verify_Internal_TransferIOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17381_Verify_Internal_Security_Transfer extends BaseTest {

	
	ASA_16841_Verify_Internal_TransferIOS verifyInternalTransfer;

	@Test(priority = 1)
	public void Verify_Holdings_Transfer() {
		verifyInternalTransfer = new ASA_16841_Verify_Internal_TransferIOS(driver);
		String scriptName = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Verify_Internal_Transfer", scriptName);
			verifyInternalTransfer.VerifyInternalStockTransfer();
			BaseTest.executionStatus = "Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify_Internal_Transfer",
					"Error on Verify_Internal_Transfer: /n" + e.getMessage());
			e.printStackTrace();

		}

	}

}
