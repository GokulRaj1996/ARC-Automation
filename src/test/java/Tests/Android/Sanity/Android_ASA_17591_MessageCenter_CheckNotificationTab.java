package Tests.Android.Sanity;

import Pages.Superapp.Android.NotificationPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17591_MessageCenter_CheckNotificationTab extends BaseTest {
    ReportManager reportManager;

    @Test(description = "New Design || Message Centre Notification || Check Notification tabs || Android View || ASA-17591")
    public void MessageCenter_CheckNotificationTab() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("New Design_Message_Centre_Notification_Check_Notification_tab", this.getClass().getSimpleName());
            new TopBar(driver).clickOnNotificationIcon();
            new NotificationPage(driver).verifyTabs()
                    .clickOnFilterIcon()
                    .verifyFilterOptions();
                    //.clickOnClearFilterBtn();
            BaseTest.executionStatus="Success";
           // ReportManager.navigatetoHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify New Design || Message Centre Notification || Check Notification tabs || Android View || ASA-17591",
                    "Error on Verify New Design || Message Centre Notification || Check Notification tabs || Android View || ASA-17591: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
