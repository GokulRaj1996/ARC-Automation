package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.PasswordRecoveryPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_544_CheckToClickOnProceedWithInvalidNINOrInvalidMobileNumber extends BaseTestWeb {


	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_544_CheckToClickOnProceedWithInvalidNINOrInvalidMobileNumber() {
		ReportManager = new ReportManager(driver);
		System.out.println("classname:-"+this.getClass().getSimpleName());
		String scriptName = "ASW_544_CheckToClickOnProceedWithInvalidNINOrInvalidMobileNumber";
		try {
			ReportManager.CreateResultFile("ASW_544_CheckToClickOnProceedWithInvalidNINOrInvalidMobileNumber",scriptName);

			passwordRecoveryPage = new PasswordRecoveryPage(driver);
			passwordRecoveryPage.clickForgotPasswordLink();


			passwordRecoveryPage.enterNationalID(JsonReaderutils.getValueByKey("Testdata","validNationalId"));

			passwordRecoveryPage.enterMobileNumber(JsonReaderutils.getValueByKey("Testdata","validMobileNumber"));
			passwordRecoveryPage.clickOnProceedButton();
			passwordRecoveryPage.validateErrorMassageForInvalidNINOrMobileNumber(JsonReaderutils.getValueByKey("Testdata","errorMessageForInvalidNINOrMobileNumber"));

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_544_CheckToClickOnProceedWithInvalidNINOrInvalidMobileNumber",
					"Error on ASW_544_CheckToClickOnProceedWithInvalidNINOrInvalidMobileNumber: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
