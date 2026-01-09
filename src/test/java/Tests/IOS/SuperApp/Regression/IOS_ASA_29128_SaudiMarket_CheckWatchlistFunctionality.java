package Tests.IOS.SuperApp.Regression;

import Helper.RandomStrings;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29128_SaudiMarket_CheckWatchlistFunctionality extends BaseTest {
    ReportManager reportManager;
    public String watchListName = RandomStrings.GeneratingRandomStringBounded(6);
    public String watchListReName = "Auto" + RandomStrings.GeneratingRandomStringBounded(4);

    @Test(description = "IOS_ASA_29128_SaudiMarket_CheckWatchlistFunctionality")
    public void Verify_whether_user_create_edit_watchlist() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_29128_SaudiMarket_CheckWatchlistFunctionality", this.getClass().getSimpleName());
            //new TopBar(driver).clickOnProfileIcon();
            //new Profile_SettingsPage(driver).enableLiteMode();
            // check and select Saudi Market option from DDL
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnWatchlistTab();
            new WatchList(driver)
                    .createWatchlist()
                    .enterWatchListName(watchListName)
                    .clickAddNewWatchlist()
                    .verifyOnFeedbackTxt("successfully created")
                    .clickDone()
                    .clickOnRenameWatchlist()
                    .renameWatchListName(watchListReName)
                    .clickConfirm()
                    .verifyOnFeedbackTxt("You have successfully changed the watchlist name")
                    .clickDone()
                    .clickOnRemoveStocksOption()
                    .clickOnconfirm()
                    .verifyOnFeedbackTxt("deleted successfully")
                    .clickDone();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).disableLiteMode();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29128_SaudiMarket_CheckWatchlistFunctionality"
                    , "Error :IOS_ASA_29128_SaudiMarket_CheckWatchlistFunctionality: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}