package Tests.IOS.SuperApp.Regression;

import Helper.utils;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.WatchList;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29128_Trader_Mode_LB_Watchlist_Functionality extends BaseTest {

    @Test(description = "IOS_ASA_29128_Trader_Mode_LB_Watchlist_Functionality", groups = {"regression"})
    public void Watchlist_Functionality() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29128_Trader_Mode_LB_Watchlist_Functionality", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Saudi Market");
           /// create watchlist
            new WatchList(driver)
                    .clickOnWatchlist3Dots()
                    .createNewWatchlist()
                    .enterWatchListName(utils.generatingRandomStringBounded(4))
                    .clickAddNewWatchlist()
                    .verifyOnFeedbackTxt("successfully")
                    .clickOnDone()
            /// rename watchlist
                    .clickOnWatchlist3Dots()
                    .clickOnRenameWatchlistOption_TM()
                    .enterWatchListName(utils.generatingRandomStringBounded(4))
                    .clickConfirm()
                    .clickOnDone()
            /// delete watchlist
                    .clickOnWatchlist3Dots()
                    .clickOnDeleteWatchlistBtn()
                    .clickOnconfirm()
                    .verifyOnFeedbackTxt("successfully")
                    .clickOnDone();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29128_Trader_Mode_LB_Watchlist_Functionality",
                    "Error on IOS_ASA_29128_Trader_Mode_LB_Watchlist_Functionality: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
