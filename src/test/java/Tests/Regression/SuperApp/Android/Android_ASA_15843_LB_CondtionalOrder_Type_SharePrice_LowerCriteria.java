package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_15843_LB_CondtionalOrder_Type_SharePrice_LowerCriteria extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;

    TradePadSaudiPage tradePadSaudiPage;

    @Test(description = "LB || Conditional Order || Create conditional order empty value - Android")
    public void verifyConditionalOrder() {
        try {
            String scriptName=this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            tradePadSaudiPage = new TradePadSaudiPage(driver);
            ReportManager.CreateResultFile("verifyConditionalOrder",scriptName);
           /* tradePadSaudiPage.clickOnQuickNavigation();
            Thread.sleep(5000);
            tradePadSaudiPage.clickOnTradeLocal();
            ReportManager.clickSkip();*/
            //tradePadSaudiPage.clickOnSkipBtn();
            new Footer(driver).clickOnTradeBtn("Local");
            new MarketsPage(driver).searchAndselect("1020");
            tradePadSaudiPage.enterStockQuantity("1");
            tradePadSaudiPage.enterLimitPrice("18");
            tradePadSaudiPage.updateValidity(0);
            tradePadSaudiPage.selectOrderType("Conditional Order", 1, 1, 1);
            //  tradePadSaudiPage.clickOnSelectType();
            // tradePadSaudiPage.clickOnLowerPercent();
            //tradePadSaudiPage.clickOnBuyBtn();
           /* tradePadSaudiPage.clickOnSharePrice();
            tradePadSaudiPage*/

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
