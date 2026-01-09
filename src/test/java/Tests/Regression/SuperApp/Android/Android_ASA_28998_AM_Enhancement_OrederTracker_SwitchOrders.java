package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestmentFundsDetailsPage;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_28998_AM_Enhancement_OrederTracker_SwitchOrders extends BaseTest {
    ReportManager ReportManager;
    @Test(description = "SP 21 || ARCD-13896||Investment Funds-Enhancements- Order Details || Verify order tracker in switch orders")

    public void verify_AM_OrderTracker_SwitchOrders() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile(" verify_AM_OrderTracker_SwitchOrders", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver)
                    .clickOnInvestmentTab()
                    .clickOnInProgressTab()
                    .clickOnInvestmentPortfolio_Inprogress();
            new InvestmentFundsDetailsPage(driver)
                    .verify_InProgress_BuyOrder_OrderTrackerDetails();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

            //TODO:Clubbed Test Cases:ASA_29004
            writeDatainExcel("Android_ASA_29004_AM_OrderDetails", "Pass", scriptName);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on  verify_AM_OrderTracker_SwitchOrders", e.getMessage());
        }
    }

}
