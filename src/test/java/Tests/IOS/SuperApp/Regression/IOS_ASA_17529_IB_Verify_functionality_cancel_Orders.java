package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17529_IB_Verify_functionality_cancel_Orders extends BaseTest {

    @Test(priority = 1)
    public void cancelOrders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("LB_Cancel_Orders", scriptname);
            new TopBar(driver).selectProductOption("international");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .selectStock("1")
                    .clickOnTradeBtn("IB");
            new TradePadInternational(driver)
                    .clickOnQtyPlusBtn()
                    .clickOnPricePlusBtn()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            new OrdersPage(driver)
//                    .clickOnActiveTab()
                    .clickOnCancel_btn(0)
                    .clickOnConfirmBtn()
                    .validateOnSuccessTxt("CancelOrder");
            //new HomePage(driver).validateOnHomeScrExist();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Cancel_Orders", "Error on LB_Cancel_Orders: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
