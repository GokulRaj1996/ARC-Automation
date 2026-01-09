package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_4448_SuperApp_Web_SubscriptionWorkflow extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_4448_SuperApp_Web_SubscriptionWorkflow() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_4448_SuperApp_Web_SubscriptionWorkflow",scriptname);
            landingPage.clickUserAvatar();
            landingPage.clickSettingsButtton();
            subscriptionsPage.clickSubscriptionsButton();
            subscriptionsPage.validateServicesAndSubscriptionTitle();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_4448_SuperApp_Web_SubscriptionWorkflow",
                    "Error on ASW_4448_SuperApp_Web_SubscriptionWorkflow: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
