package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17816_Markets_Navigation extends BaseTest {
    @Test(description = "Superapp || Markets || To verify user should navigate to the markets - IOS View || ASA-17816")
    public void verifyMarketNavigation() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Superapp_Markets_To_verify_user_should_navigate_to_the_markets_IOS_ASA_17816", this.getClass().getSimpleName());
            ///////////
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .verifyOnWatchlistTab()
                    .clickOnSaudiTab()
                    .verifyOnSaudiMarketTab()
                    .clickOnInvestTab()
                    .verifyOnInvestmentTab()
                    .clickOnInternationalTab();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Superapp || Markets || To verify user should navigate to the markets - IOS View || ASA-17816",
                    "Error on Superapp || Markets || To verify user should navigate to the markets - IOS View || ASA-17816: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    ReportManager reportManager;
}
