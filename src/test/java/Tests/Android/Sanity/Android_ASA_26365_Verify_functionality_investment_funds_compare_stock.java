package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.StockDetailPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Android_ASA_26365_Verify_functionality_investment_funds_compare_stock extends BaseTest {
    Report.ReportManager ReportManager;
    HomePage homepage;
    DiscoverPage discoverPage;
    MarketsPage marketsPage;
    SaudiMarketPage saudiMarketPage;
    StockDetailPage stockDetailPage;
    @Test(description = "SP 19 || ASA-19766 || Saudi Market || To Verify the functionality of Saudi compare stock|| Android View")
    public void verifyInvesmentFundCompareStock() {
        try {
            ReportManager = new ReportManager(driver);
            homepage = new HomePage(driver);
            marketsPage = new MarketsPage(driver);
            discoverPage = new DiscoverPage(driver);
            saudiMarketPage = new SaudiMarketPage(driver);
//            stockDetailPage = new StockDetailPage(driver);
            Thread.sleep(5000);
//            homepage.clickSkipOnModal();
            homepage.clickOnDiscover();
            Thread.sleep(2000);
            discoverPage.clickOnGotItBtn();
            discoverPage.clickOnExploreFundsBtn();
            marketsPage.clickOnSkipBtn();
            marketsPage.clickOnFundCard(1);
            Thread.sleep(2000);
//            marketsPage.clickExpandForInvestmentFund();
            stockDetailPage.clickOnCompareButton();
            Thread.sleep(2000);
            marketsPage.clickOnFundCard(2);
            Thread.sleep(6000);
            Assert.assertTrue(stockDetailPage.validatePresenceOfElementsForInvestmentFunds(),"Invest button is not present for both stock.");

            Assert.assertTrue(stockDetailPage.clickInvestFirstFund(),"Sell Invest view is not open.");

            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel("","","");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify verifySaudiCompareStock", "Error verifySaudiCompareStock: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
