package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17805_Saudi_Edit_Alert extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Saudi Market || Edit alert || To verify user should navigate to the Edit alert button - IOS View || ASA-17805")
    public void verifyEditAlert() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Saudi_Market_Edit_alert_To_verify_user_should_navigate_to_the_Edit_alert_button_IOS_ASA_17805", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new DiscoverPage(driver)
                    .clickOnAlertBtn();
            new AlertPage(driver).clickOnEditAlertBtn()
                    .editAlertChannels()
                    .clickOnAlertSaveBtn()
                    .clickOnDoneBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Saudi Market || Edit alert || To verify user should navigate to the Edit alert button - IOS View || ASA-17805",
                    "Error on Verify Saudi Market || Edit alert || To verify user should navigate to the Edit alert button - IOS View || ASA-17805: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
