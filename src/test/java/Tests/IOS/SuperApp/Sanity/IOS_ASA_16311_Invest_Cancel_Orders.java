package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16311_Invest_Cancel_Orders extends BaseTest {

    @Test(priority = 1)
    public void cancelOrders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_ReInvest_Dividend_Button", scriptname);
            new Footer(driver).clickOnOrders();
            Report.ReportManager.clickSkip();
            new OrdersPage(driver)
                    .clickOnInvestmentTab()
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
