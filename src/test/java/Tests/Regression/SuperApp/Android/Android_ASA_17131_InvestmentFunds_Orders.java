package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17131_InvestmentFunds_Orders extends BaseTest{

    ReportManager ReportManager;
    HomePage homepage;

    OrdersPage ordersPage;

    @Test(description = "LB || Conditional Order || Create conditional order empty value - Android")
    public void verifyConditionalOrder() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager = new ReportManager(driver);
            ReportManager.CreateResultFile("Create_conditional_order_empty_value_Android",scriptname);
            ordersPage =new OrdersPage(driver);
            ordersPage.clickOnOrder();
            ordersPage.clickOnInvestmentTab();
            ordersPage.clickOnInOrder1();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
