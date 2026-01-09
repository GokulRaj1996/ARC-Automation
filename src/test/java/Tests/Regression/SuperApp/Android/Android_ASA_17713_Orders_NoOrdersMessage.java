package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17713_Orders_NoOrdersMessage extends BaseTest {
    ReportManager ReportManager;

    @Test(groups = {"Regression"}, description = "ASA-17713|| AM || Orders_Validate the error message If there are no orders are available on history")
    public void validate_AM_NoOrderPlaced() {
        String scriptName = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            Report.ReportManager.CreateResultFile("To_Verify_AM_ErrorMessage_NoOrders_Placed", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver)
                    .clickOnOrders();
            new OrdersPage(driver)
                    .clickOnInvestmentTab()
                    .clickOnInvest_Executed_Tab()
                    .validate_IF_NoOrders_Message("No Orders Available.");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "To_Verify_AM_ErrorMessage_NoOrders_Placed", "Error on To_Verify_AM_ErrorMessage_NoOrders_Placed:/n" + e.getMessage());
            e.printStackTrace();
        }
    }


}
