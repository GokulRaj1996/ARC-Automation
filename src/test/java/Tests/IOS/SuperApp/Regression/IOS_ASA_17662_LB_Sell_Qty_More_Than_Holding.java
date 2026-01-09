package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17662_LB_Sell_Qty_More_Than_Holding extends BaseTest {

    @Test(description = "IOS_ASA_17662_LB_Sell_Qty_More_Than_Holding")
    public void sellLimitOrder() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17662_LB_Sell_Qty_More_Than_Holding", scriptName);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sellStock"))
                    .clickOnTradeBtn("LB");
            new TradePadSaudiPage(driver)
                    .clickOnSellBtn()
                    .enterStockQuantity("999999999")
                    .validateWarningMssgNoStocks() ;
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17662_LB_Sell_Qty_More_Than_Holding",
                    "Error on IOS_ASA_17662_LB_Sell_Qty_More_Than_Holding: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
