package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import com.google.api.gax.paging.Pages;
import org.testng.annotations.Test;

public class IOS_ASA_29391_Saudi_Market_Dividend_Distribution_Enhancements extends BaseTest {
    ReportManager ReportManager;

    @Test(priority = 1)
    public void VerifyDividendDistributionEnhancements() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Saudi_Market_Dividend_Distribution_Enhancements", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnSaudiMarketTab();
            new SaudiMarketPage(driver).ClickOnStocksDividend();
            new DividendPage(driver).verifySearchField()
//                    .searchOnStock("0")
                    .clickOnStockArrow("0")
                    .clickOnCalculateDividend()
                    .totalQtyEqualsEnteredQty(10)
                    .totalAmountCalculation(10)
                    .clickOnMyStocks("0")
                    .verifySearchField()
                    .searchOnStock("0")
                    .clickOnStockArrow("0")
                    .clickOnCalculateDividend()
                    .totalQtyEqualsEnteredQty(10)
                    .totalAmountCalculation(10);
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Saudi_Market_Dividend_Distribution_Enhancements",
                    "Verify Dividend Distribution Enhancements: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}
