package Tests.Android.Sanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17122_SaudiMarket_Orders_CancelOrder extends BaseTest {
    @Test(description = "SP 14 || New Design: Saudi Market- Cancel Order || Android View || ASA-17122")
    public void CaneclSaudiOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("CancelOrder", scriptname);
            ///////////
            new Footer(driver).clickOnOrders();
            reportManager.clickSkip();
            new OrdersPage(driver).clickOnActiveTab()
                    .clickOnCancelBtn("0")
                    .clickOnConfirmCancelBtn()
                    .validateOnSuccessTxt("Order canceled successfully");
            ///////////
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "CancelOrder",
                    "Error on CancelOrder/n" + e.getMessage());
            e.printStackTrace();
        }
    }
    ReportManager reportManager;
}
