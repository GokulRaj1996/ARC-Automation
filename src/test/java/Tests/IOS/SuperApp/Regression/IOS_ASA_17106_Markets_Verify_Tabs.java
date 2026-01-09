package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17106_Markets_Verify_Tabs extends BaseTest {
    @Test(description = "SP-14 || Dashboard || Markets || To verify the functionality of Markets - IOS View")
    public void verifyMarketTabs(){
        try {
            ReportManager.CreateResultFile("verifyMarketTabs", this.getClass().getSimpleName());
            ///////////
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .verifyOnWatchlistTab()
                    .clickOnSaudiTab()
                    .verifyOnSaudiMarketStocks()
                    .clickOnInvestTab()
                    .verifyOnInvestmentFunds()
                    .clickOnInternationalTab()
                    .verifyOnInternationalStocks();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyMarketTabs",
                    "Error on verifyMarketTabs: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    ReportManager reportManager;
}
