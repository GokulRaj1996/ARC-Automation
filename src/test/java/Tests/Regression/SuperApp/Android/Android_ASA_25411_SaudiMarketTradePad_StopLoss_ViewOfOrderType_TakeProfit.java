package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25411_SaudiMarketTradePad_StopLoss_ViewOfOrderType_TakeProfit extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "ASA_25409_SaudiMarketTradePad_StopLoss_ViewOfOrderType")
    public void verify_SaudiMarketTradePad_StopLoss_ViewOfOrderType_TakeProfit() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("SaudiMarket_StopLoss_ViewOfOrderType_TakeProfit", scriptName);
            new HomePage(driver).clickOnSaudiPortfolio();
            new SaudiPortfolioPage(driver).clickSellBtn();
            new SaudiMarketPage(driver)
                    .clickOrderTypeDropDown()
                    .selectOrderType("Take Profit");
                    //.verify_SaudiMarket_TradePad_StopLoss_TakeProfit();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify SaudiMarket_StopLoss_ViewOfOrderType_TakeProfit", "Error_SaudiMarket_StopLoss_ViewOfOrderType_TakeProfit/n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
