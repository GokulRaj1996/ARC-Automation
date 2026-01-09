package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17386_IB_Edit_Order extends BaseTest {

    @Test(description = "IOS_ASA_17386_IB_Edit_Order")
    public void editIbOrder() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17386_IB_Edit_Order", this.getClass().getSimpleName());
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnInternationalTab()
                    .clickOnActiveTab()
                    .clickOnEditIntBtn(0);
            new TradePadInternational(driver).enterQuantity();
            BaseTest.executionStatus = "Success";
            // Back to home
//            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17386_IB_Edit_Order",
                    "Error on IOS_ASA_17386_IB_Edit_Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
