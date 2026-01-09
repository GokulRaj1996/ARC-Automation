package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17665_LB_OrderList_Validate_OrderList_Functionality extends BaseTest {

    @Test(priority = 1)
    public void orderList() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17665_LB_OrderList_Validate_OrderList", scriptname);
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver)
                   // .clickOnSaudiMarketTab()
                    .verifyOnSaudiTabs()
                    .verifyOrdersDetails()
                    .verify_cancel_edit_alert();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17665_LB_OrderList_Validate_OrderList", "IOS_ASA_17665_LB_OrderList_Validate_OrderList: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
