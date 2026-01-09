package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17678_AM_CancelSubscribed_RedeemptionOrder extends BaseTest {
    @Test(description = "ASA-17678 || AM || Cancel Subscription & Redemption ||To verify whether user is able to Cancel subscribed or redemption orders")

    public void verify_AM_CancelSubscription_RedemptionOrder() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17678_verify_AM_CancelSubscription_RedemptionOrder", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnInvestmentTab()
                    .clickOnInProgressTab()
                    .clickOnCancelSubscribedOrRedemption();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verify_AM_CancelSubscription_RedemptionOrder", e.getMessage());
        }
    }

}
