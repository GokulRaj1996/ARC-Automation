package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_409_LanguageSelectionOnLoginScreenCheckTheAvailableLanguageReflectingOnLoginScreen extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;


	@Test(priority = 1)
	public void ASW_409_LanguageSelectionOnLoginScreenCheckTheAvailableLanguageReflectingOnLoginScreen() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_409_LanguageSelectionOnLoginScreenCheckTheAvailableLanguageReflectingOnLoginScreen";
		try {
			ReportManager.CreateResultFile("ASW_409_LanguageSelectionOnLoginScreenCheckTheAvailableLanguageReflectingOnLoginScreen",scriptname);

			loginPage.verifyEnglishLanguage();
			loginPage.verifyArabicLanguage();





			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_409_LanguageSelectionOnLoginScreenCheckTheAvailableLanguageReflectingOnLoginScreen",
					"Error on ASW_409_LanguageSelectionOnLoginScreenCheckTheAvailableLanguageReflectingOnLoginScreen: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
