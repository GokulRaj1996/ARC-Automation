package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29420_Verify_E2E_Functioanlity extends BaseTest {
    ReportManager ReportManager;
    @Test(priority = 1)
    public void VerifyE2EFunctionality() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_E2E_Functioanlity", scriptname);
            new HomePage(driver).clickOnSettings();
            System.out.println("isDisabled : "+driver.element().verifyThat(SettingsPage.shariaCompliantList).isDisabled().toString());
            driver.element().click(SettingsPage.backBtn);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSaudiTab()
                    .clickTasiTab()
                    .verifyAllARCAndGeneralLists()
                    .clickOnInternationalTab()
                    .clickAmexTab()
                    .verifyAllARCAndGeneralLists();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_E2E_Functioanlity",
                    "Error on Verify_E2E_Functioanlity: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
