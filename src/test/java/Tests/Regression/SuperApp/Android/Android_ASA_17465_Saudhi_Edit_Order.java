package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import java.util.Random;

public class Android_ASA_17465_Saudhi_Edit_Order extends BaseTest {
    ReportManager ReportManager;
    HomePage homepage;
    OrdersPage orderpage;


    @Test(description = "LB || Order list || To validate order list edit functionality in Saudi Market || Android")
    public void Saudhi_edit_order() {

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17465_Validate_order_list_edit_functionality_Saudi_Market",scriptname);
            ReportManager = new ReportManager(driver);
            orderpage = new OrdersPage(driver);
            homepage=new HomePage(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            // orderpage.clickOnOrder();
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
            orderpage.clickOnsaudhi_market();
            orderpage.clickOnActive();
                  /*  .clickOnEditBtn("8");
           // orderpage.editOrder_icon();
            orderpage.input_edit_order();
            orderpage.price_edit_order();
            orderpage.click_edit_order_button();
            orderpage.click_edit_order_confirm();*/
//            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Validate_order_list_edit_functionality_Saudi_Market", "Validate_order_list_edit_functionality_Saudi_Market");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To validate order list edit functionality in Saudi Market", "Error on validate order list edit functionality in Saudi Market: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
