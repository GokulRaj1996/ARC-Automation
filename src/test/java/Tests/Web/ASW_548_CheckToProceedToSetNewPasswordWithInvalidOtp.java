package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.PasswordRecoveryPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_548_CheckToProceedToSetNewPasswordWithInvalidOtp extends BaseTestWeb {


	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_548_CheckToProceedToSetNewPasswordWithInvalidOtp() {
		ReportManager = new ReportManager(driver);
		System.out.println("classname:-"+this.getClass().getSimpleName());
		String scriptName = "ASW_548_CheckToProceedToSetNewPasswordWithInvalidOtp";
		try {
			ReportManager.CreateResultFile("ASW_548_CheckToProceedToSetNewPasswordWithInvalidOtp",scriptName);

			passwordRecoveryPage = new PasswordRecoveryPage(driver);
			passwordRecoveryPage.clickForgotPasswordLink();

			passwordRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","validNationalId"));

			passwordRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","validMobileNumber"));
			passwordRecoveryPage.enterOTP("1234");
			passwordRecoveryPage.validateErrorMassageForInvalidOTP(JsonReaderutils.getValueByKey("Testdata","errorMessageForInvalidOTP"));
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_513_validateMobileNumber",
					"Error on ASW_513_validateMobileNumber: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
