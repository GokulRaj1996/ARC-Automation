package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.LoginPage;
import Pages.Superapp.Android.PasswordPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Android_ASA_17269_Validate_forget_userName_with_valid_National_ID_Iqama_mobile extends BaseTest {

	ReportManager ReportManager;
	LoginPage loginpage;
	PasswordPage passwordPage;
	@Parameters({ "nationalid", "mobileNumber" })
	@Test(description="Integration || Login || Validate forget password functionality with invalid National ID/Iqama No. & invalid mobile number || Android View")
	public void Validate_BioMetric_with_invalid_credential(String nationalid , String mobileNumber) {
		ReportManager = new ReportManager(driver);
		loginpage=new LoginPage(driver);
		passwordPage = new PasswordPage(driver);
		String scriptname = this.getClass().getSimpleName();
		try {
			ReportManager.CreateResultFile("Android_ASA_17264_forget_password_with_invalid_National_ID_Iqama_No_And_invalid",scriptname);
			passwordPage.forgotPasswordFunctionality(nationalid);
			//passwordPage.nationalIdErrorScreen();
			passwordPage.sendMobileNumber(mobileNumber);
			passwordPage.clickonProceedbtn();
			BaseTest.executionStatus="Success";
			ReportManager.LogResult("micPass", "forget_password_with_invalid_National_ID_Iqama_No_And_invali", "forget_password_with_invalid_National_ID_Iqama_No_And_invali");
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Validate_forget_password_with_invalid_National_ID_Iqama_No_And_invali",
					"Validate_forget_password_with_invalid_National_ID_Iqama_No_And_invali /n" + e.getMessage());
			e.printStackTrace();

		}
	}
}


