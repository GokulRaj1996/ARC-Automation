package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17218_To_Validate_Active_Alert_Functionality_In_Saudi_Market extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Saudi Market || To validate Alert functionality- IOS View || ASA-17218")
    public void verifyCreateAlert() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17218_To_Validate_Active_Alert_Functionality_In_Saudi_Market", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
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
                    .verifyOnFeedbackMessage("The new alert has been added successfully");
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
