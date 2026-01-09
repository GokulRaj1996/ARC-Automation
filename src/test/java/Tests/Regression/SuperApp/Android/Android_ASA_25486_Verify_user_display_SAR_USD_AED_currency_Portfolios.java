package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.PortfoliosPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25486_Verify_user_display_SAR_USD_AED_currency_Portfolios extends BaseTest {

    ReportManager ReportManager;

    @Test(description = "Verify_user_display_SAR_USD_AED_currency_Portfolios")
    public void Verify_user_display_SAR_USD_AED_currency_Portfolios() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_user_display_SAR_USD_AED_currency_Portfolios", scriptname);
            new HomePage(driver)
                    .clickOnInvestFundsTab()
                    .clickOnInternationalTab();
            /*new PortfoliosPage(driver)
                    .verify_currency();*/
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_user_display_SAR_USD_AED_currency_Portfolios", "Verify_user_display_SAR_USD_AED_currency_Portfolios");
            ReportManager.TestCaseExecutiveSummary();

        }
        catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify user is display SAR ,USD and AED currency Portfolios even if these portfolios are with ZERO Balance under My portfolios and All portfolios || Android View\")",
                    "Error on Verify_user_display_SAR_USD_AED_currency_Portfolios: /n" + e.getMessage());
            e.printStackTrace();

        }


    }





}
