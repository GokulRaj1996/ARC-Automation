package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25346_Verify_able_view_click_edit_delete_alert extends BaseTest {

    Report.ReportManager ReportManager;
    HomePage homepage;
    OrdersPage orderpage;


    @Test(description = " Verify user is able to view & click on edit, delete & alert option & Edit order functionality -Android")
    public void Saudhi_edit_order() {
        ReportManager = new ReportManager(driver);
        orderpage = new OrdersPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Regression_ASA_25346_Verify_able_view_click_edit_delete_alert",scriptname);
           new Footer(driver).clickOnOrders();
            orderpage.clickOnsaudhi_market();
            orderpage.Verify_stoploss_edit_delete();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_able_view_click_edit_delete_alert", "Verify_able_view_click_edit_delete_alert");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_able_view_click_edit_delete_alert", "Verify_able_view_click_edit_delete_alert is not working /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
