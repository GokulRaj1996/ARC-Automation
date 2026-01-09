package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16975_SaudiMarket_Orders_EditOrder extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_16975_SaudiMarket_Orders_EditOrder")
    public void editSaudiOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_16975_SaudiMarket_Orders_EditOrder", scriptname);
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver)
                    .clickOnActiveTab()
                    .clickOnEditBtn();
            new TradePadSaudiPage(driver).clickOnPlusBtnEditPage()
                    .clickOnEditOrderBtn()
                    .clickOnConfirmEditOrderBtn()
                    .clickOnViewActiveOrderBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_16975_SaudiMarket_Orders_EditOrder",
                    "Error on IOS_ASA_16975_SaudiMarket_Orders_EditOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
