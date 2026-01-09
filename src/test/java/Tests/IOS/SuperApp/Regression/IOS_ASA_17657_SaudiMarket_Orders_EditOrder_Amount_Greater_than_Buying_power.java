package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17657_SaudiMarket_Orders_EditOrder_Amount_Greater_than_Buying_power extends BaseTest {
    @Test(description = "LB || Edit Orders || Share amounts greater than available buying power - IOS View")
    public void editSaudiOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Orders_EditOrder_Amount_Greater_than_Buying_power", this.getClass().getSimpleName());
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new OrdersPage(driver)
                    .clickOnActiveTab()
                    .clickOnEditBtn();
            new TradePadSaudiPage(driver).editStockQty(999999999)
                    .clickOnEditOrderBtn()
                    .ValidateWarningMsgExist()
                    .clickOnAdjustAmountBtn();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Orders_EditOrder_Amount_Greater_than_Buying_power",
                    "Error on Orders_EditOrder_Amount_Greater_than_Buying_power: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    ReportManager reportManager;
}
