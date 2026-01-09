package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17459_LB_CondtionalOrder_SharePrice_LowerCriteria extends BaseTest {

 ReportManager ReportManager;

    TradePadSaudiPage tradePadSaudiPage;

    @Test(description = "LB || Conditional Order || Create conditional order empty value - Android")
    public void verifyConditionalOrder() {
        try {
            String scriptName=this.getClass().getSimpleName();
            ReportManager=new ReportManager(driver);
            tradePadSaudiPage = new TradePadSaudiPage(driver);
            ReportManager.CreateResultFile("verifyConditionalOrder",scriptName);
           new Footer(driver).clickOnTradeBtn("Local");
            ReportManager.clickSkip();
            new MarketsPage(driver).searchAndselect("1020");
            tradePadSaudiPage.enterStockQuantity("1");
            tradePadSaudiPage.enterLimitPrice("18");
            tradePadSaudiPage.updateValidity(0);
            tradePadSaudiPage.selectOrderType("Conditional Order", 1, 1, 1);
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
