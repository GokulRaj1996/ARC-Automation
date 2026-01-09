package Tests.IOS.SuperApp.Regression;

import Helper.RandomStrings;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.WatchList;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17435_Verify_Can_Add_SpecialCharacter_While_CreateWatchlist extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_17435_Verify_Can_Add_SpecialCharacter_While_CreateWatchlist")
    public void Verify_Can_Add_SpecialCharacter_While_CreateWatchlist() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17435_Verify_Can_Add_SpecialCharacter_While_CreateWatchlist", this.getClass().getSimpleName());

            new Footer(driver).clickOnMarkets();
            new TopBar(driver).checkAndSelectProduct("all products");
            new WatchList(driver)
                    .chooseWatchlistWithIndex("0")
                    .ClickOn3Dots("0")
                    .clickOnManageWatchlistOption()
                    .clickOnCreateNewWatchlist()
                    .enterWatchListName("Autom@tion")
                    .validateSpecialCharError("Invaild name. Please, specify only alphanumeric characters")
                    .clickOnCancel();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify_whether_user_create_edit_watchlist"
                    , "Error :Verify_whether_user_create_edit_watchlist: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}