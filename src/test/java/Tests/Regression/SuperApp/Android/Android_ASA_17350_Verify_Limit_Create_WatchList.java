package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Pages.Superapp.Android.WatchList;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17350_Verify_Limit_Create_WatchList extends BaseTest {

  ReportManager ReportManager;

    @Test(priority = 1)
    public void verify_ErrorMessage_CreatWatchList() {

        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Regression_ASA_17350_Verify_Limit_CreateWatchList", scriptname);
           new Footer(driver).clickOnMarkets();
       new WatchList(driver).deleteWatchList_All();
            new DiscoverPage(driver).click_SM_Portfolio();
            new SaudiPortfolioPage(driver).selectPortfolio()
                    .verify_NoOfWatchListCreated();
            BaseTest.executionStatus = "Success";
            //   ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Limit_Create_WatchList",
                    "Error on Verify_Limit_Create_WatchList: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

