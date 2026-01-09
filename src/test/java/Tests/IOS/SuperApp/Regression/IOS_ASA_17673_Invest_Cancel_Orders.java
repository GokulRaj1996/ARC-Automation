package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17673_Invest_Cancel_Orders extends BaseTest {

    @Test(priority = 1)
    public void AM_cancelOrders() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Cancel_AM_Orders", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("investment fund");
            new Footer(driver).clickOnOrders();
            ReportManager.clickSkip();
            new OrdersPage(driver)
                    .clickOnInProgressTab()
                    .cancelInvestOrder()
                    .verifyOnSuccessSheet();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify ReInvest Dividend Button", "Error on Verify ReInvest Dividend Button: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
