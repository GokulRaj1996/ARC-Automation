package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17376_AM_OrderSearch_Validate_FromDateMoreThanToDate extends BaseTest {
    ReportManager ReportManager;
    @Test(priority = 1)
    public void AM_Portfolio_Order_Validate_FromDateMoreThanToDate() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager=new ReportManager(driver);
        try {
            ReportManager.CreateResultFile(" AM_Portfolio_Order_Validate_FromDateMoreThanToDate", scriptname);
            new Footer(driver)
                    .clickOnOrders();
            new OrdersPage(driver)
                  //  .clickOnSkipBtn_2()
                    .clickOnInvestmentTab()
                    .clickOnSearchIcon()
                    .clickOnFilterIcon()
                    .OpenDatePicker()
                    .selectDate_MoreThanTodayDate()
                    .Verify_Not_Allowed_FutureDate();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", " AM_Portfolio_Order_Validate_FromDateMoreThanToDate", " AM_Portfolio_Order_Validate_FromDateMoreThanToDate: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
