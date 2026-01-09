package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17088_International_View_Orders extends BaseTest {
    @Test(description = "International Brokerage || View Orders || To verify the functionality of Orders - IOS View || ASA-17088")
    public void verifyIbOrders() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("International_Brokerage_View_Orders_To_verify_the_functionality_of_Orders_IOS_View_ASA_17088", this.getClass().getSimpleName());
            ///////////
            new Footer(driver).clickOnOrders();
            ReportManager.clickSkip();
            new OrdersPage(driver)
                    .clickOnInternationalTab()
                    .verifyOnAllOrdersTab();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "International Brokerage || View Orders || To verify the functionality of Orders - IOS View || ASA-17088",
                    "Error on International Brokerage || View Orders || To verify the functionality of Orders - IOS View || ASA-17088: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    ReportManager reportManager;
}
