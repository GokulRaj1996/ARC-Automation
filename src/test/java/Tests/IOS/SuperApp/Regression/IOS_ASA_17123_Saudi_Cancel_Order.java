package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Report.ReportManager.TestCaseExecutiveSummary;

public class IOS_ASA_17123_Saudi_Cancel_Order extends BaseTest {

    @Test(description = "IOS_ASA_17123_Saudi_Cancel_Order")
    public void verifyCancelSaudiOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17123_Saudi_Cancel_Order", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver)
                    .clickOnActiveTab()
                    .clickOnCancelBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17123_Saudi_Cancel_Order",
                    "Error on IOS_ASA_17123_Saudi_Cancel_Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
