package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25409_SaudiMarketTradePad_StopLoss_ViewOfOrderType extends BaseTest {
    ReportManager ReportManager;
    SuperAppLogin superAppLogin;

    @Test(description = "ASA_25409_SaudiMarketTradePad_StopLoss_ViewOfOrderType")
    public void verify_SaudiMarketTradePad_StopLoss_ViewOfOrderType() {
        ReportManager = new ReportManager(driver);
        superAppLogin = new SuperAppLogin(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("SaudiMarket_StopLoss_ViewOfOrderType", scriptName);
            new HomePage(driver).clickOnSaudiPortfolio();
            new SaudiPortfolioPage(driver).clickSellBtn();
            new SaudiMarketPage(driver)
                    .clickOrderTypeDropDown()
                    .selectOrderType("Stop Loss")
             .verify_SaudiMarket_TradePad_StopLoss_TakeProfit();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify SaudiMarket_StopLoss_ViewOfOrderType", "Error_SaudiMarket_StopLoss_ViewOfOrderType/n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
