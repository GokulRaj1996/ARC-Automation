package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17462_IB_Cancel_Orders extends BaseTest {

    @Test(priority = 1)
    public void IB_cancelOrders() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17462_LB_Cancel_Orders", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
            new TopBar(driver).checkAndSelectProduct("saudi market");
            new OrdersPage(driver)
                    .clickOnActiveTab()
                    .clickOnCancelBtn();
            new HomePage(driver)
                    .validateOnHomeScrExist();
            new Footer(driver)
                    .clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Cancel_Orders", "Error on LB_Cancel_Orders: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
