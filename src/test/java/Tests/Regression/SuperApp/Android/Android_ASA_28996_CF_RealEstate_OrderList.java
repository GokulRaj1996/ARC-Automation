package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_28996_CF_RealEstate_OrderList extends BaseTest {
    CrowdFundsPage crowdFundPage;

    @Test
    public void verifyRealEstateOrderList() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_28996_CF_RealEstate_OrderList", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnCrowdFundTab().clickOnFirstCrowdFundCard();
            crowdFundPage = new CrowdFundsPage(driver);
            crowdFundPage.validatingOrderDetailsPage();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verifyInvestRealEstateProjectOrderDetails", e.getMessage());
        }
    }
}
