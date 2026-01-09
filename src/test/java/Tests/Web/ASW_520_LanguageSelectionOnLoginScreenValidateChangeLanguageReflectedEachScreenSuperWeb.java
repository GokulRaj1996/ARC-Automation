package Tests.Web;

import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_520_LanguageSelectionOnLoginScreenValidateChangeLanguageReflectedEachScreenSuperWeb extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;


	@Test(priority = 1)
	public void ASW_520_LanguageSelectionOnLoginScreenValidateChangeLanguageReflectedEachScreenSuperWeb() {
		String scriptname = "ASW_520_LanguageSelectionOnLoginScreenValidateChangeLanguageReflectedEachScreenSuperWeb";
		ReportManager = new ReportManager(driver);
		try {
			ReportManager.CreateResultFile("ASW_520_LanguageSelectionOnLoginScreenValidateChangeLanguageReflectedEachScreenSuperWeb",scriptname);

			loginPage.verifyEnglishToArabic();
			loginPage.verifyArabicLanguageOnLoginScreen();
			loginPage.verifyArabicToEnglish();
			loginPage.verifyEnglishLanguageOnLoginScreen();

			BaseTest.executionStatus="Success";
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_520_LanguageSelectionOnLoginScreenValidateChangeLanguageReflectedEachScreenSuperWeb",
					"Error on ASW_520_LanguageSelectionOnLoginScreenValidateChangeLanguageReflectedEachScreenSuperWeb: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
