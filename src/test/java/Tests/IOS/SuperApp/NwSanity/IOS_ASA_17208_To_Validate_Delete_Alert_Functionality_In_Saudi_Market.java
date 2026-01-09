package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17208_To_Validate_Delete_Alert_Functionality_In_Saudi_Market extends BaseTest {
    ReportManager reportManager;

    @Test(description = "To_Validate_Delete_Alert_Functionality_In_Saudi_Market || ASA-17208")
    public void verifyDeleteAlert() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("To_Validate_Delete_Alert_Functionality_In_Saudi_Market", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnAlertBtn();
            new AlertPage(driver).clickOn3DotBtn().deleteAlert3Dots();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "To_Validate_Delete_Alert_Functionality_In_Saudi_Market",
                    "Error on To_Validate_Delete_Alert_Functionality_In_Saudi_Market: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
