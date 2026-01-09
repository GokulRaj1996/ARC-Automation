package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17712_Validate_error_message_there_are_no_orders extends BaseTest {

    @Test(priority = 1)
    public void Validate_error_message() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("LB_OrderList_Validate_SearchOrder_Functionality", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
           // new TopBar(driver).selectProductOption("all products");
            new TopBar(driver).selectProductOption("saudi market");
            new OrdersPage(driver).verifyNoOrder();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_OrderList_Validate_SearchOrder_Functionality", "LB_OrderList_Validate_SearchOrder_Functionality: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
