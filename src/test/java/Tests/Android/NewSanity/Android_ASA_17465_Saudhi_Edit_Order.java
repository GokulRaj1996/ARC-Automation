package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.OrdersPage;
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
            ReportManager.CreateResultFile("Validate_order_list_edit_functionality_Saudi_Market",scriptname);
            ReportManager = new ReportManager(driver);
            orderpage = new OrdersPage(driver);
            homepage=new HomePage(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            Thread.sleep(2000);
            orderpage.clickOnOrder();
            orderpage.clickOnsaudhi_market();
            orderpage.clickOnActive()
                    .clickOnEditBtn("4");
           // orderpage.editOrder_icon();
            orderpage.input_edit_order();
            orderpage.price_edit_order();
            orderpage.click_edit_order_button();
            orderpage.click_edit_order_confirm();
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
