package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.WatchList;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17349_Verify_If_User_Can_Add_MoreThan_5_Watchlist extends BaseTest {
    ReportManager reportManager;


    @Test(description = "LB || Watchlist || Verify if user can add more than 5 watchlist || IOS view || ASA_17349")
    public void Verify_If_User_Can_Add_MoreThan_5_Watchlist() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Verify_If_User_Can_Add_MoreThan_5_Watchlist", this.getClass().getSimpleName());

            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new WatchList(driver)
                    .chooseWatchlistWithIndex("0")
                    .ClickOn3Dots("0")
                    .clickOnManageWatchlistOption()
                    .clickOnCreateNewWatchlist()
                    .ValidateErrorMssgOfCreatingMoreThan5Watchlist();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_If_User_Can_Add_MoreThan_5_Watchlist"
                    , "Error :Verify_If_User_Can_Add_MoreThan_5_Watchlist: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}