package Tests.IOS.SuperApp.Regression;

import Helper.RandomStrings;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.WatchList;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17436_Verify_whether_user_create_edit_watchlist extends BaseTest {
    public String watchListName = RandomStrings.GeneratingRandomStringBounded(6);
    public String watchListReName = "Auto" + RandomStrings.GeneratingRandomStringBounded(4);

    @Test(description = "Watchlist || Verify whether user can create and edit watchlist || IOS view|| ASA_17436")
    public void Verify_whether_user_create_edit_watchlist() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17436_Verify_whether_user_create_edit_watchlist", this.getClass().getSimpleName());
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).checkAndSelectProduct("all products");
            new Footer(driver).clickOnMarkets();
            new WatchList(driver)
                    .chooseWatchlistWithIndex("0")
                    .ClickOn3Dots("0")
                    .clickOnManageWatchlistOption()
                    .clickOnCreateNewWatchlist()
                    .enterWatchListName("@3!@#$$$")
                    .clickAddNewWatchlist()
                    .verifyErrorOnFeedbackTxt("Invaild name. Please, specify only alphanumeric characters")
                    .clickOnCancel()
                    .clickOnCreateNewWatchlist()
                    .enterWatchListName(watchListName)
                    .clickAddNewWatchlist()
                    .verifyOnFeedbackTxt("successfully created.")
                    .clickOnSubmit()
                    .chooseWatchlistWithIndex("1")
                    .ClickOn3Dots("1")
                    .clickOnManageWatchlistOption()
                    .clickOnRenameWatchlistOption()
                    .renameWatchListName(watchListReName)
                    .clickConfirm()
                    .verifyOnFeedbackTxt("You have successfully changed the watchlist name")
                    .clickOnSubmit()
                    .removeWatchlist()
                    .verifyOnFeedbackTxt("deleted successfully")
                    .clickOnSubmit();
            //new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_whether_user_create_edit_watchlist"
                    , "Error :Verify_whether_user_create_edit_watchlist: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}