package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17462_LB_Cancel_Orders extends BaseTest {

    @Test(priority = 1)
    public void cancelOrders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("LB_Cancel_Orders", scriptname);
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new OrdersPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnActiveTab().clickOnCancelBtn();
            new HomePage(driver).validateOnHomeScrExist();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Cancel_Orders", "Error on LB_Cancel_Orders: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
