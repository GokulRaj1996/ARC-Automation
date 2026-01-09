package Tests.Web;

import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_411_LanguageSelectionOnLoginScreenValidateChangeLanguageFunctionality extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;


	@Test(priority = 1)
	public void ASW_411_LanguageSelectionOnLoginScreenValidateChangeLanguageFunctionality() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_411_LanguageSelectionOnLoginScreenValidateChangeLanguageFunctionality";
		try {
			ReportManager.CreateResultFile("ASW_411_LanguageSelectionOnLoginScreenValidateChangeLanguageFunctionality",scriptname);

			loginPage.verifyEnglishToArabic();
			loginPage.verifyArabicToEnglish();

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_411_LanguageSelectionOnLoginScreenValidateChangeLanguageFunctionality",
					"Error on ASW_411_LanguageSelectionOnLoginScreenValidateChangeLanguageFunctionality: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
