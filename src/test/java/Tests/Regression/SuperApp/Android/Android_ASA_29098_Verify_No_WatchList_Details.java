package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.*;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29098_Verify_No_WatchList_Details extends BaseTest {
    SuperAppLogin superapplogin;
    DiscoverPage discoverPage;
    SaudiPortfolioPage saudiPortfolioPage;
    MarketsPage marketsPage;
    Footer footer;
WatchList watchList;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void Android_ASA_29098_Verify_No_WatchList_Details() {
        discoverPage = new DiscoverPage(driver);
        saudiPortfolioPage = new SaudiPortfolioPage(driver);
        footer = new Footer(driver);
        marketsPage = new MarketsPage(driver);
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        watchList=new WatchList(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Verify_No_WatchList_Details", scriptname);
            footer.clickOnMarkets();
       watchList .deleteWatchList_All();
            footer.clickOnMarkets();
            watchList.verifyNoThreeDotsInWatchLists();

            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_No_WatchList_Details",
                    "Error on Verify_No_WatchList_Details: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

