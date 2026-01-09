package Tests.Android.NewSanity;


import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.WatchList;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29099_Verify_Max_Limit_Stocks_WatchList extends BaseTest {

    MarketsPage marketsPage;
    Footer footer;

    ReportManager ReportManager;

    @Test(priority = 1)
    public void Android_ASA_29099_Verify_Max_Limit_Stocks_WatchList() {

        footer = new Footer(driver);
        marketsPage = new MarketsPage(driver);

        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Verify_Max_Limit_Stocks_WatchList", scriptname);
            footer.clickOnMarkets();
            new WatchList(driver).verifyMaxLimitOfStocks();
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Max_Limit_Stocks_WatchList",
                    "Error on Verify_Max_Limit_Stocks_WatchList: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

