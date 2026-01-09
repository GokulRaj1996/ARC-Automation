package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import java.util.Random;

public class Android_ASA_17467_Edit_Deferred_Order extends BaseTest {
    ReportManager ReportManager;
    HomePage homepage;
    OrdersPage orderpage;


    @Test(description = "LB || Order list -To validate order list functionality for deferred order in Saudi Market || Android")
    public void Saudhi_edit_order() {
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("validate_order_list_functionality_deferred_order",scriptname);
            ReportManager = new ReportManager(driver);
            orderpage = new OrdersPage(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            Thread.sleep(2000);
            orderpage.clickOnOrder();
            ReportManager.clickSkip();
            orderpage.clickOnsaudhi_market();
            orderpage.click_on_cancelledTab();
            orderpage.click_on_deferredTab();
            orderpage.editOrder_icon();
            orderpage.input_edit_order();
            orderpage.price_edit_order();
            orderpage.click_edit_order_button();
            orderpage.click_edit_order_confirm();
//            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Edit_Deferred_Order", "Edit_Deferred_Order");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To validate order list functionality for deferred order in Saudi Market", "To validate order list functionality for deferred order in Saudi Market /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

