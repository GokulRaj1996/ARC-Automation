package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17379_PortfolioDetails extends BaseTest {

    @Test(priority = 1)
    public void verify_WatchList_PortfolioDetails() {

        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Regression_Android_ASA-17379_PortfolioDetails", scriptname);
            new Footer(driver).clickOnMarkets();
            new WatchList(driver).deleteWatchList_All();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).click_SM_Portfolio();
            new SaudiPortfolioPage(driver).selectPortfolio()
                    .clcikthreeDotbutton()
                    .selectAddHoldingsWatchList()
                    .clickCreateANewWatchList()
                    .enterWatchListName()
                    .clickAddWatchListBtn()
                    .clickOnAddStocksToWatchList()
                    .selectStock_WatchList()
                    .click_AddToWatchListBtn()
                    .click_DoneBtn();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickthreeDotbutton()
           .deleteWatchList();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Portfolio_Details",
                    "Error on Verify_PortfolioDetails: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

