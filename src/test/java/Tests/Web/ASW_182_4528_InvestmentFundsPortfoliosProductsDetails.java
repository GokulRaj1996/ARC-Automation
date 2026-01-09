package Tests.Web;

import Helper.JsonReaderutils;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_182_4528_InvestmentFundsPortfoliosProductsDetails extends BaseTestWeb {

	LoginPage WebLogin ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void ASW_182_4528_InvestmentFundsPortfoliosProductsDetails() {
		ReportManager = new ReportManager(driver);

		String scriptname = "ASW_182_4528_InvestmentFundsPortfoliosProductsDetails";
		try {
			ReportManager.CreateResultFile("ASW_182_4528_InvestmentFundsPortfoliosProductsDetails",scriptname);
			loginPage.switchToSIT();
			loginPage.enterUsername(JsonReaderutils.getValueByKey("Testdata","validUsername"));
			loginPage.enterPassword(JsonReaderutils.getValueByKey("Testdata","validPassword"));
			loginPage.clickLoginWithoutVerification();
			landingPage.clickPortfoliosTab();

portFoliosPage.verifyTotalPortfoliosValues();
portFoliosPage.verifyMarketValues();
portFoliosPage.verifyTotalCashValues();

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_182_4528_InvestmentFundsPortfoliosProductsDetails",
					"Error on ASW_182_4528_InvestmentFundsPortfoliosProductsDetails: /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
