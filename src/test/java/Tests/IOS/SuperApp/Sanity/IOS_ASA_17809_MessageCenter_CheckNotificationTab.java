package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.NotificationPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17809_MessageCenter_CheckNotificationTab extends BaseTest {
    @Test(description = "New Design || Message Centre Notification || Check Notification tabs || IOS View || ASA-17809")
    public void notification() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17809_MessageCenter_CheckNotificationTab", this.getClass().getSimpleName());
            new TopBar(driver).clickOnNotificationIcon();
            new NotificationPage(driver).verifyTabs();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_17809_MessageCenter_CheckNotificationTab",
                    "Error on IOS_ASA_17809_MessageCenter_CheckNotificationTab: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    ReportManager reportManager;
}
