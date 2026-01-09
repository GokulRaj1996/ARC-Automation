package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25342_Verify_user_able_to_view_order_details extends BaseTest {

    Report.ReportManager ReportManager;
    HomePage homepage;
    OrdersPage orderpage;


    @Test(description = "Verify user is able to view orders in correct tab according to condition-Android")
    public void Saudhi_Stoploss_Order_details() {
        ReportManager = new ReportManager(driver);
        orderpage = new OrdersPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Android_ASA_25342_Verify_user_able_to_view_order_details",scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
          new Footer(driver).clickOnOrders();
            orderpage.clickOnsaudhi_market();
            orderpage.Verify_stoploss_edit_delete();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_user_able_to_view_order_details", "Verify_able_view_click_edit_delete_alert");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_user_able_to_view_order_details", "Verify_able_view_click_edit_delete_alert is not working /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
