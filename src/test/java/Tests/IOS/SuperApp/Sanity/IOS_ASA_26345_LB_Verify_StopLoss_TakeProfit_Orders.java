package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_26345_LB_Verify_StopLoss_TakeProfit_Orders extends BaseTest {
    ReportManager reportManager;
    @Test(priority = 1)
    public void LB_Verify_StopLoss_TakeProfit_Orders() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            reportManager.CreateResultFile("LB_Verify_StopLoss_TakeProfit_Orders", scriptname);
            Thread.sleep(5000);
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnStopLossTab().validateOrdersExistInTab()
                    .clickOnTakeProfitTab().validateOrdersExistInTab();
            new HomePage(driver).validateOnHomeScrExist();
            BaseTest.executionStatus = "Success";
            //BackToHome
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Verify_StopLoss_TakeProfit_Orders", "Error on LB_Verify_StopLoss_TakeProfit_Orders: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
