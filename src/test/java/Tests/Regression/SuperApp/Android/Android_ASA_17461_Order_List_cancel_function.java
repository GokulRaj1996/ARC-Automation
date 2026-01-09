package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.util.Random;

public class Android_ASA_17461_Order_List_cancel_function extends BaseTest {


    ReportManager ReportManager;
    HomePage homepage;
    OrdersPage orderpage;


    @Test(description = "LB || Order list || To validate order list cancel order functionality in Saudi Market || Android")
    public void verifySaudiCancelOrder() {

        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Android_ASA_17461_validate_order_list_cancel_order_functionality", scriptname);
            ReportManager = new ReportManager(driver);
            orderpage = new OrdersPage(driver);
            homepage = new HomePage(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
            orderpage.clickOnsaudhi_market();
            orderpage.clickOnActive();
             orderpage.clickOnCancelBtn("0");
           // orderpage.clickOnconfirmcancel();
            orderpage.validate_cancel_order();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "validate_order_list_cancel_order_functionality", "validate_order_list_cancel_order_functionality");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify validate order list cancel order functionality in Saudi Market", "Error on validate order list cancel order functionality in Saudi Market: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
