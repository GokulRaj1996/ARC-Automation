package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17804_Saudi_Create_Alert extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Saudi Market || To verify functionality of create New Alert - IOS View || ASA-17804")
    public void verifyCreateAlert() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Saudi_Market_To_verify_functionality_of_create_New_Alert_IOS_ASA_17804", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new DiscoverPage(driver)
                    .clickOnAlertBtn();
            new AlertPage(driver).clickOn3DotBtn()
                    .clickOnCreateAlertBtn()
                    .selectAlertStock()
                    .selectAlertChannels()
                    .selectAlertType()
                    .selectAlertOperator()
                    .enterAlertValue()
                    .selectAlertExpDate()
                    .clickOnAlertSaveBtn()
                    .clickOnDoneBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Saudi Market || To verify functionality of create New Alert - IOS View || ASA-17804",
                    "Error on Verify Saudi Market || To verify functionality of create New Alert - IOS View || ASA-17804: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
