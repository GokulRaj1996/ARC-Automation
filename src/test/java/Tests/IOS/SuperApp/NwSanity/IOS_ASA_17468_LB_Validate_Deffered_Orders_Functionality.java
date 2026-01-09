package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17468_LB_Validate_Deffered_Orders_Functionality extends BaseTest {

    @Test(priority = 1)
    public void DefferedOrders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("LB_Validate_Deffered_Orders_Functionality", scriptname);
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new OrdersPage(driver).clickOnDeferredTab();
            new HomePage(driver).validateOnHomeScrExist();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Validate_Deffered_Orders_Functionality", "LB_Validate_Deffered_Orders_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
