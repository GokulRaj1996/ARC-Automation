package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17806_Saudi_Delete_Alert extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Saudi Market || Delete Alert || Verify the user is able to delete alert from Alerts screen- IOS View || ASA-17806")
    public void verifyDeleteAlert() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Saudi_Market_Delete_Alert_Verify_the_user_is_able_to_delete_alert_from_Alerts_screen_IOS_ASA_17806", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new DiscoverPage(driver)
                    .clickOnAlertBtn();
            new AlertPage(driver).deleteAlert();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Saudi Market || Delete Alert || Verify the user is able to delete alert from Alerts screen- IOS View || ASA-17806",
                    "Error on Verify Saudi Market || Delete Alert || Verify the user is able to delete alert from Alerts screen- IOS View || ASA-17806: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
