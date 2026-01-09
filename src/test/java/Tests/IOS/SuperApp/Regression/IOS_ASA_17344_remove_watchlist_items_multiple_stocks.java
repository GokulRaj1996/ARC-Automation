package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.WatchList;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17344_remove_watchlist_items_multiple_stocks extends BaseTest {
    ReportManager reportManager;

    @Test(description = "LB || watchlist || remove_watchlist_items_multiple_stocks || IOS View| ASA_17344")
    public void remove_watchlist_items_multiple_stocks() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17344_remove_watchlist_items_multiple_stocks", this.getClass().getSimpleName());

            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new WatchList(driver)
                    .chooseWatchlistWithIndex("0")
                    .ClickOn3Dots("0")
                    .clickOnEditStockOption()
                    .ValidateThatWeRemovedOneStock()
                    .clickOnSave()
                    .verifyOnFeedbackTxt("successfully updated")
                    .clickOnDone();
            BaseTest.executionStatus = "Success";

            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "LB || watchlist || remove_watchlist_items_multiple_stocks || IOS View| ASA_17344"
                    , "Error : LB || watchlist || remove_watchlist_items_multiple_stocks || IOS View| ASA_17344: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}