package Tests.Android.Sanity;

import Pages.Superapp.Android.LoginPage;
import Pages.Superapp.Android.PasswordPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Android_ASA_17266_LoginFunctionality_Validate_forget_password_with_valid_National_ID_Iqama_No_And_invalid_mobile_number extends BaseTest {

	Report.ReportManager ReportManager;
	LoginPage loginpage;
	PasswordPage passwordPage;

	@Parameters({ "nationalid", "mobileNumber" })
	@Test(description="Android_ASA_17264_LoginFunctionality_Validate_forget_password_with_invalid_National_ID_Iqama_No_And_invalid_mobile_number")
	public void Validate_BioMetric_with_invalid_credential(String nationalid , String mobileNumber) {
		ReportManager = new ReportManager(driver);
		loginpage=new LoginPage(driver);
		passwordPage = new PasswordPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_ASA_17264_LoginFunctionality_Validate_forget_password_with_invalid_National_ID_Iqama_No_And_invalid_mobile_number",scriptname);
			passwordPage.forgotPasswordFunctionality(nationalid);
			passwordPage.sendMobileNumber(mobileNumber);
			//passwordPage.clickonProceedbtn();
			passwordPage.mobilePageErrorMessage();
			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Login with Bio Metric Correct user name and invalid Password",
					"Verify_BioMetric_Login with invalid password: /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}


