package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17371_AM_Orders_ShowDetails extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;

    OrdersPage ordersPage;

    @Test(description = "AM || Orders Search || Application should not display order details of portfolio 1 when user selects to search order for portfolio 2 in Search Orders || Android")
    public void verifyOrderShowDetails() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Application_should_not_display_order_details_portfolio 1", scriptname);
            ReportManager = new ReportManager(driver);
            ordersPage = new OrdersPage(driver);
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnInvestmentTab()
                    .clickOnSearchIcon()
                    .clickOnFilterIcon()
                    .clickOnPortfolioDrpdown()
                    .selectPortfolio_IF(0)
                    .clickOnSearchBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
           } catch (Exception e) {
            ReportManager.LogResult("micFail", "Application_should_not_display_order_details_portfolio", "Error Application_should_not_display_order_details_portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
