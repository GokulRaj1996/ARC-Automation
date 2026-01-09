package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25836_LB_Edit_conditional_Order extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;
    OrdersPage order;

    TradePadSaudiPage tradePadSaudiPage;

    @Test(description = "LB || Conditional Order || Edit Order - Android")
    public void verifyConditionalOrder() {
        try {
            String scriptName=this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            tradePadSaudiPage = new TradePadSaudiPage(driver);
            order=new OrdersPage(driver);
            ReportManager.CreateResultFile("verifyConditionalOrder",scriptName);
            //tradePadSaudiPage.clickOnQuickNavigation();
           /* Thread.sleep(5000);
            tradePadSaudiPage.clickOnTradeLocal();
            ReportManager.clickSkip();
            //tradePadSaudiPage.clickOnSkipBtn();
            Thread.sleep(5000);*/
            new Footer(driver).clickOnTradeBtn("Local");
            new MarketsPage(driver).searchAndselect("1020");
            tradePadSaudiPage.enterStockQuantity("1");
            tradePadSaudiPage.enterLimitPrice("18");
            tradePadSaudiPage.updateValidity(0);
            tradePadSaudiPage.selectOrderType("Conditional Order", 1, 1, 1);
            tradePadSaudiPage.clickviewOrder();
            //ReportManager.clickSkip();
            //ToDo: Need to work on this step
           /* order.click_edit_order_button();
            tradePadSaudiPage.editQuantity("2")
            .clickConfirmBtn();*/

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
