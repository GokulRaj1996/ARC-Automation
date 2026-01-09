package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.PasswordRecoveryPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_513_validateMobileNumber extends BaseTestWeb {


	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_513_validateMobileNumber() {
		ReportManager = new ReportManager(driver);
		System.out.println("classname:-"+this.getClass().getSimpleName());
		String scriptName = "ASW_513_validateMobileNumber";
		try {
			ReportManager.CreateResultFile("ASW_513_validateMobileNumber",scriptName);

			passwordRecoveryPage = new PasswordRecoveryPage(driver);
			passwordRecoveryPage.clickForgotPasswordLink();

			// Validate prefix
			passwordRecoveryPage.validateMobileNumberPrefix(JsonReaderutils.getValueByKey("Testdata","mobileNumberPrefix"));

			// Validate Error message for invalid mobile number
			passwordRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","invalidMobileNumber"));
			passwordRecoveryPage.validateMobileNumberErrorMessage("Mobile number is incorrect");

			// Validate error message for non numeric mobile number
			passwordRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","alphaNumericMobileNumber"));
			passwordRecoveryPage.validateMobileNumberErrorMessage("Mobile number is incorrect");

			// Validate no error for valid mobile number
			passwordRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","validMobileNumber"));
			passwordRecoveryPage.validateNoErrorMassageForMobileNumber();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_513_validateMobileNumber",
					"Error on ASW_513_validateMobileNumber: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
