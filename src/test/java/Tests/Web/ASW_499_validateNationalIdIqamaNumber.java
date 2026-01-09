package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Pages.Web.PasswordRecoveryPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_499_validateNationalIdIqamaNumber extends BaseTestWeb {


	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW499ValidateNationalIdIqamaNumber() {
		ReportManager = new ReportManager(driver);

		String scriptName = "ASW_499_validateNationalIdIqamaNumber";
		try {
			ReportManager.CreateResultFile("ASW_499_validateNationalIdIqamaNumber",scriptName);

			passwordRecoveryPage.clickForgotPasswordLink();

//valid national ID for no error message
			passwordRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","validNationalId"));
			passwordRecoveryPage.validateNoErrorMassageForNationalId();

//enter blank national id to verify error message
			passwordRecoveryPage.enterNationalID("");
			passwordRecoveryPage.validateErrorMassage("National id or Iqama id is required");

//enter less than 10 digit national id to verify error message
			passwordRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","lessThankTenDigitNationalId"));
			passwordRecoveryPage.validateErrorMassage("Please enter a valid National ID/ Iqama number");

//enter less than 10 digit and non number national id to verify error message
			passwordRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","alphaNumericNationalId"));
			passwordRecoveryPage.validateErrorMassage("Please enter a valid National ID/ Iqama number");
			BaseTest.executionStatus = "Success";

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_499_validateNationalIdIqamaNumber",
					"Error on ASW_499_validateNationalIdIqamaNumber: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
