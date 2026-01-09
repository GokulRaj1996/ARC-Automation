package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.*;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29092_Verify_First_Stock_Details__In_WatchList extends BaseTest {
    SuperAppLogin superapplogin;
    DiscoverPage discoverPage;
    SaudiPortfolioPage saudiPortfolioPage;
    MarketsPage marketsPage;
    Footer footer;
WatchList watchList;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void Android_ASA_29092_Verify_First_Stock_Details__In_WatchList() {
        discoverPage = new DiscoverPage(driver);
        saudiPortfolioPage = new SaudiPortfolioPage(driver);
        footer = new Footer(driver);
        marketsPage = new MarketsPage(driver);
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        watchList=new WatchList(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Verify_First_Stock_Details__In_WatchList", scriptname);
            footer.clickOnMarkets();
       watchList .verifyFirstStockDetailsInWatchlist();


            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_First_Stock_Details__In_WatchList",
                    "Error on Verify_First_Stock_Details__In_WatchList: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

