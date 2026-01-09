package Tests.Web;

import Helper.JsonReaderutils;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_479_ForgotUsernameCheckTheValidationForValidNIDAndNonRegisteredMobileNumber extends BaseTestWeb {


	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_479_ForgotUsernameCheckTheValidationForValidNIDAndNonRegisteredMobileNumber() {
		ReportManager = new ReportManager(driver);

		String scriptName = "ASW_479_ForgotUsernameCheckTheValidationForValidNIDAndNonRegisteredMobileNumber";
		try {
			ReportManager.CreateResultFile("ASW_479_ForgotUsernameCheckTheValidationForValidNIDAndNonRegisteredMobileNumber",scriptName);

			userNameRecoveryPage.clickForgotUserNameLink();

			userNameRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","validNationalId"));

			userNameRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","nonRegisteredMobileNumber"));
			userNameRecoveryPage.validateErrorMassageForNonExistsNINOrMobileNumber("Mobile number is incorrect||Kindly ensure to enter correct number");
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_479_ForgotUsernameCheckTheValidationForValidNIDAndNonRegisteredMobileNumber",
					"Error on ASW_479_ForgotUsernameCheckTheValidationForValidNIDAndNonRegisteredMobileNumber: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
