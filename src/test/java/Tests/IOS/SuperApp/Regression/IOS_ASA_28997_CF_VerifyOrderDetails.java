package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_28997_CF_VerifyOrderDetails extends BaseTest {

    @Test(description = "IOS_ASA_28997_CF_VerifyOrderDetails")
    public void CF_VerifyOrderDetails() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_28997_CF_VerifyOrderDetails", scriptName);
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("crowd fund");
            new OrdersPage(driver)
                    .selectFirstCFOrder()
                    .verifyCFOrderDetails();
            new TopBar(driver).clickOnBackBtn();
            //new OrdersPage(driver).verifyOrdersSorting();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_28997_CF_VerifyOrderDetails",
                    "Error on IOS_ASA_28997_CF_VerifyOrderDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
