package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29129_Verify_Creating_updating_Deleting_WatchList extends BaseTest {
    SuperAppLogin superapplogin;
    DiscoverPage discoverPage;
    SaudiPortfolioPage saudiPortfolioPage;
    MarketsPage marketsPage;
    Footer footer;
WatchList watchList;
   ReportManager ReportManager;

    @Test()
    public void Android_ASA_29129_Verify_Creating_updating_Deleting_WatchList() {
        discoverPage = new DiscoverPage(driver);
        saudiPortfolioPage = new SaudiPortfolioPage(driver);
        footer = new Footer(driver);
        marketsPage = new MarketsPage(driver);
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
       watchList=new WatchList(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Android_ASA_29129_Verify_Creating_updating_Deleting_WatchList", scriptname);
            footer.clickOnMarkets();
       watchList.VerifyCreatingUpdatingAndDeletingWatchlist();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29129_Verify_Creating_updating_Deleting_WatchList",
                    "Error on Android_ASA_29129_Verify_Creating_updating_Deleting_WatchList: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

