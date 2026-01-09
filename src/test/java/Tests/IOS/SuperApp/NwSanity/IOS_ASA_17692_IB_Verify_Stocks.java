package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17692_IB_Verify_Stocks extends BaseTest {

    @Test(description = "verifyIbStocks", groups = {"regression"})
    public void verifyIbStocks() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verifyIbStocks", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInternationalTab()
                    .clickOnExploreStocksBtn("global");
            new MarketsPage(driver).verifyOnInternationalStocks();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyIbStocks",
                    "Error on verifyIbStocks: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
