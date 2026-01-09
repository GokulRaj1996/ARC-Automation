package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_23544_SaudiMarket_Nomuc_Not_Subscribed extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_23544_SaudiMarket_Nomuc_Not_Subscribed")
    public void verifyOnTradeBackButton() throws Exception {
    	reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            reportManager.CreateResultFile("IOS_ASA_23544_SaudiMarket_Nomuc_Not_Subscribed", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSaudiTab()
                    .clickOnNomucTab()
                    .clickOnStock("1")
                    .clickOnBuyBtn();
            new TradePadSaudiPage(driver).verifyOnFeedBackTitle("You are not subscribed in NOMUC for selected Portfolio")
                    .clickOnCancelSubscribeBtn();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_23544_SaudiMarket_Nomuc_Not_Subscribed",
                    "Error on IOS_ASA_23544_SaudiMarket_Nomuc_Not_Subscribed: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
