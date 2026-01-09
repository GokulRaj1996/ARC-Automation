package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17466_LB_Edit_Orders_Functionality extends BaseTest {

    @Test(priority = 1)
    public void EditOrders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17466_LB_Edit_Orders_Functionality", scriptname);
            new TopBar(driver).checkAndSelectProduct("saudi market");
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver)
                    .clickOnActiveTab()
                    .clickOnCancelledTab()
                    .clickOnDeferredTab()
                    .clickOnEditBtn();
            new TradePadSaudiPage(driver)
                    .enterStockQuantity("2")
                    .clickOnEditOrderBtn()
                    .clickOnConfirmEditOrderBtn()
                    .verifyOnFeedBackTitle("successfully")
                    .clickOnViewActiveOrderBtn();
            new HomePage(driver)
                    .validateOnHomeScrExist();
            BaseTest.executionStatus = "Success";
            new Footer(driver)
                    .clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17466_LB_Edit_Orders_Functionality", "Error on IOS_ASA_17466_LB_Edit_Orders_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
