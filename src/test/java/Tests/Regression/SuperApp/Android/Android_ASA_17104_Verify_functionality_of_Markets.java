package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17104_Verify_functionality_of_Markets extends BaseTest {

    ReportManager reportManager;

    @Test(description = "SP-14 || Dashboard || Markets || To verify the functionality of Markets - Android View || ASA-17104")
    public void verifyMarketsTab() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Markets_Tab", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSkipBtn()
                    .verifyOnWatchlistTab()
                    .clickOnSaudiTab()
                    .verifyOnSaudiMarketTab()
                    .clickOnInvestTab()
                    .verifyOnInvestmentTab();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Markets_Tab",
                    "Error on Verify_Markets_Tab: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
