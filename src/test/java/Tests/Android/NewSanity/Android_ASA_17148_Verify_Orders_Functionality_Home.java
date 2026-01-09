package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17148_Orders_FunctionlaityOfOrders;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17148_Verify_Orders_Functionality_Home extends BaseTest {
    ReportManager ReportManager;
    ASA_17148_Orders_FunctionlaityOfOrders ordersFunctionlaityOfOrders;

    @Test(description = "ASA-17148 Sp-14 || Dashboard || Orders || To verify the functionality of Orders")

    public void verify_Home_Orders_Functionality() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_17148_Verify_Orders_Functionality_Home", scriptname);
         /*   new ASA_17148_Orders_FunctionlaityOfOrders(driver)
                    .clickOrderTabFromHome();
            new OrdersPage(driver).clickOnSkipBtn_2();*/
            new Footer(driver).clickOnOrders();
            new ASA_17148_Orders_FunctionlaityOfOrders(driver).verify_Display_OrderTab()
                    .verify_SaudiOrders_StatusTabs_DisplayAndClick()
                    .verify_InvestmentFunds_StatusTabDisplayAndClicked()
                    .verify_IB_StatusTabDisplayAndClick();

            BaseTest.executionStatus="Success";
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Dashboard || Orders || To verify the functionality of Orders",
                    "Error Dashboard || Orders || To verify the functionality of Orders: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
