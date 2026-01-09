package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17460_LB_CondtionalOrder_EmptyValue extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;
    MarketsPage marketsPage;
    TradePadSaudiPage tradePadSaudiPage;
Footer footer;
    @Test(description = "LB || Conditional Order || Create conditional order empty value - Android")
    public void verifyConditionalOrder() {
        try {
            ReportManager = new ReportManager(driver);
            tradePadSaudiPage =new TradePadSaudiPage(driver);
            marketsPage=new MarketsPage(driver);
            footer=new Footer(driver);
          footer.clickOnTradeBtn("Local");
            Report.ReportManager.clickSkip();
            marketsPage.searchAndClickOnStock("1020");
            tradePadSaudiPage.enterStockQuantity("1");
            tradePadSaudiPage.enterLimitPrice();
            tradePadSaudiPage.updateValidity(1);
            tradePadSaudiPage.clickOnOrderType();
            tradePadSaudiPage.clickOnSelectType();
            tradePadSaudiPage.clickOnLowerPercent();
            tradePadSaudiPage.clickOnBuyBtn1();
           /* tradePadSaudiPage.clickOnSharePrice();
            tradePadSaudiPage*/


            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel("","","");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
