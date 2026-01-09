package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17577_Saudi_Active_Alert extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Saudi Market || To verify functionality of Active Alert - IOS View || ASA-17577")
    public void verifyCreateAlert() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Saudi_Market_To_verify_functionality_of_Active_Alert_IOS_ASA_17577", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            reportManager.clickGotit();
            new DiscoverPage(driver)
                    .clickOnAlertBtn();
            new AlertPage(driver).verifyActiveAlertBtns()
                    .clickOnTradeAlertBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new AlertPage(driver).clickOnEditAlertBtn();
            new TopBar(driver).clickOnBackBtn();
            new AlertPage(driver).clickOnDeleteAlertBtn()
                    .clickOnCancelDeleteBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Saudi Market || To verify functionality of Active Alert - IOS View || ASA-17577",
                    "Error on Verify Saudi Market || To verify functionality of Active Alert - IOS View || ASA-17577: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
