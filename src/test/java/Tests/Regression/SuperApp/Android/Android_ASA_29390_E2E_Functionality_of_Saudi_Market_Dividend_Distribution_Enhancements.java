package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.DividendPage;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Pages.Superapp.IOS.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29390_E2E_Functionality_of_Saudi_Market_Dividend_Distribution_Enhancements extends BaseTest {
    ReportManager ReportManager;
    @Test()
    public void verifyDividendDistributionEnhancements() {
        ReportManager=new ReportManager(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29390_E2E_Functionality_of_Saudi_Market_Dividend_Distribution_Enhancements", scriptname);

            new DiscoverPage(driver).Click_DiscoverTab()
                    .clickOnSaudiMarketTab()
                    .clickOnStockDividend();
           new DividendPage(driver)
                   .searchAndVerifyStockIsDisplayed("4280")

//                    .clickOnMyStocksTab()
//                    .enterStockInSearchField("4280")
//                    .clickOnSearchButton()
//                    .verifySearchResultsForMyStocks("4280")
                    .verifyDividendListSectionVisible()
                    .verifyDividendsDisplayedAndSorted()
                    .verifyAllStocksSectionAndCardFields()
                    .clickOnDividendCardArrow()
                    .clickOnDividendCalculatorButton()
                    .enterStockQuantity(20);

            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To Verify Saudi Market Dividend Distribution Enhancements", "Successfully Verified Scenario");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify Saudi Market Dividend Distribution Enhancements", "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}