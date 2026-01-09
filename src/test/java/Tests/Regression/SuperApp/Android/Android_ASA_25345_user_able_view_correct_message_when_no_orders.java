package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import java.util.Random;

public class Android_ASA_25345_user_able_view_correct_message_when_no_orders extends BaseTest {

    Report.ReportManager ReportManager;
    HomePage homepage;
    OrdersPage orderpage;


    @Test(description = " Verify user is able to view correct message when no orders are placed-Android")
    public void Saudhi_edit_order() {
        ReportManager = new ReportManager(driver);
        orderpage = new OrdersPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Verify_user_able_to_view_correct_message_no_orders_are_placed_Android",scriptname);
            orderpage.clickOnOrder();
            ReportManager.clickSkip();
            orderpage.clickOnsaudhi_market();
            orderpage.Verify_stoploss_Takeon_OrderPage();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_user_able_to_view_correct_message_no_orders_are_placed_Android", "Verify_user_able_to_view_correct_message_no_orders_are_placed_Android");
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_user_able_to_view_correct_message_no_orders_are_placed_Android", "Verify_user_able_to_view_correct_message_no_orders_are_placed_Android is not working /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
