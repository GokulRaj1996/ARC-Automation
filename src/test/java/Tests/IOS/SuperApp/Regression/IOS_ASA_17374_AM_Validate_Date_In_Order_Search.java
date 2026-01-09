package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17374_AM_Validate_Date_In_Order_Search extends BaseTest {

    @Test(priority = 1)
    public void AM_Validate_Date_In_Order_Search() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17374_AM_Validate_Date_In_Order_Search", scriptname);
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnInvestmentTab()
                    .clickOnSearchIcon()
                    .clickOnFilterIcon().OpenDatePicker()
                    .TapOnMonthBackArrow()
//                    .ChooseDate("2024-08-13")
//                    .ChooseDate("2024-08-28")
                    .validateDate("")
                    .clickSaveDate()
                    .clickOnSearch();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17374_AM_Validate_Date_In_Order_Search", "Error on IOS_ASA_17374_AM_Validate_Date_In_Order_Search: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
