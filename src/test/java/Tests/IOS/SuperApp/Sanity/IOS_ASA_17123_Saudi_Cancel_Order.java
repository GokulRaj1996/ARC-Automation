package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17123_Saudi_Cancel_Order extends BaseTest {
    ReportManager reportManager;

    @Test(description = "SP 14 || New Design: Saudi Market- Cancel Order || IOS View || ASA-17123")
    public void verifyCancelSaudiOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("SP_14_New_Design_Saudi_Market_Cancel_Order_IOS_View_ASA_17123", this.getClass().getSimpleName());
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnActiveTab()
                    .clickOnCancelBtn();
            BaseTest.executionStatus="Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify SP 14 || New Design: Saudi Market- Cancel Order || IOS View || ASA-17123",
                    "Error on Verify SP 14 || New Design: Saudi Market- Cancel Order || IOS View || ASA-17123: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
