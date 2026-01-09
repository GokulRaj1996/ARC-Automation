package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17376_AM_Orders_SearchDate extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;

    OrdersPage ordersPage;

    @Test(description = "AM || Orders Search || Application should not allow the user to enter From date more than the To date in Search Orders || Android")
    public void verifyOrderSearchDate() {
        try {
            ReportManager = new ReportManager(driver);
            ordersPage =new OrdersPage(driver);
            Thread.sleep(5000);
            ordersPage.clickOnOrder();
            Thread.sleep(4000);
          //  ordersPage.clickOnSkipBtn();
            ReportManager.clickSkip();
            ordersPage.clickOnInternationalBrokerage();
            ordersPage.clickOnSearchIcon();
            ordersPage.clickOnFilterIcon();
            ordersPage.clickOnDatePeriod();
            ReportManager.TestCaseExecutiveSummary();
           // writeDatainExcel("","","");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }






}
