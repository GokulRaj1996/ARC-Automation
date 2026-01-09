package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17511_Verify_If_User_Can_Add_MoreThan_30Stocks extends BaseTest {

    @Test(description = "Watchlist || Verify if user can add more than 30 stocks while creating and editing watchlist || IOS view || ASA_17511")
    public void Verify_If_User_Can_Add_MoreThan_30Stocks() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Verify_If_User_Can_Add_MoreThan_30Stocks", this.getClass().getSimpleName());

            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new WatchList(driver)
                    .chooseWatchlistWithIndex("1")
                    .ClickOn3Dots("1")
                    .clickOnEditStockOption()
                    .AddStock33()
                    .ValidateSaveBtnIsDisabled()
                    .clickOnCancelEditing();
            BaseTest.executionStatus = "Success";

            //BackToHome
            new Footer(driver).clickOnHome();

            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify_If_User_Can_Add_MoreThan_30Stocks"
                    , "Error :Verify_If_User_Can_Add_MoreThan_30Stocks: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}