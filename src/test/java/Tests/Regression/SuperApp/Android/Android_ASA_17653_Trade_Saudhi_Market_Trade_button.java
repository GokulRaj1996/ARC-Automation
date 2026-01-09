package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;

import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17653_Trade_Saudhi_Market_Trade_button extends BaseTest {

    ReportManager ReportManager;
    MarketsPage marketsPage;
    TradePadSaudiPage tradepadsaudhi;
    Footer footer;
    @Test(description = "LB || Trade pad || Trade for Saudi market from Trade button || Android")
    public void verifySaudiMarketOrderPlacement() {
        ReportManager = new ReportManager(driver);
        marketsPage=new MarketsPage(driver);
        tradepadsaudhi=new TradePadSaudiPage(driver);
      footer=new Footer(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Trade_Saudhi_Market_Trade_button", scriptname);
      footer.clickOnMarkets();
          marketsPage.clickOnSaudiTab()
                    .searchAndClickOnStock("1020");
          tradepadsaudhi.clickOnSell().enterStockQuantity("1")
                    .selectFillOrKill()
                    .clickOnSellBtn()
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn();
                    /*.clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();*/
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Trade_Saudhi_Market_Trade_button", "Trade_Saudhi_Market_Trade_button");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_SaudiMarket_OrderPlacement",
                    "Error on Verify_SaudiMarket_OrderPlacement: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
