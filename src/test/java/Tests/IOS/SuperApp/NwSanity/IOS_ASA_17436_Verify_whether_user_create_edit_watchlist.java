package Tests.IOS.SuperApp.NwSanity;

import Helper.RandomStrings;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.WatchList;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17436_Verify_whether_user_create_edit_watchlist extends BaseTest {
    ReportManager reportManager;
    public String watchListName = RandomStrings.GeneratingRandomStringBounded(6);
    public String watchListReName = "Auto" + RandomStrings.GeneratingRandomStringBounded(4);

    @Test(description = "Watchlist || Verify whether user can create and edit watchlist || IOS view|| ASA_17436")
    public void Verify_whether_user_create_edit_watchlist() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17436_Verify_whether_user_create_edit_watchlist", this.getClass().getSimpleName());
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).checkAndSelectProduct("all products");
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
                    .verifyOnFeedbackTxt("The new Watchlist has been successfully created.")
                    .clickOnSubmit()
//                    .chooseWatchlistWithIndex("1")
//                    .ClickOn3Dots("1")
//                    .clickOnManageWatchlistOption()
                    .clickOnRenameWatchlistOption()
                    .renameWatchListName(watchListReName)
                    .clickConfirm()
                    .verifyOnFeedbackTxt("You have successfully changed the watchlist name")
                    .clickOnSubmit()
                    .removeWatchlist()
                    .verifyOnFeedbackTxt("deleted successfully")
                    .clickOnSubmit();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_whether_user_create_edit_watchlist"
                    , "Error :Verify_whether_user_create_edit_watchlist: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}