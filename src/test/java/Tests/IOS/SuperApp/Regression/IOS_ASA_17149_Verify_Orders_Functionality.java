package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17149_Verify_Orders_Functionality extends BaseTest {

    @Test(description = "Verify_Orders_Functionality")
    public void Verify_Orders_Functionality() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Orders_Functionality_of_Orders", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver)
                    .verifyOrdersTab()
                    .verifyOnAllTabs();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Dashboard || Orders || To verify the functionality of Orders",
                    "Error Dashboard || Orders || To verify the functionality of Orders: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
