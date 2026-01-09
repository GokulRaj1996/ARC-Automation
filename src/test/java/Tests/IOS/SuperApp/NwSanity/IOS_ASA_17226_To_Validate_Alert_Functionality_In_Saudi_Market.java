package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17226_To_Validate_Alert_Functionality_In_Saudi_Market extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_17226_To_Validate_Alert_Functionality_In_Saudi_Market")
    public void verifyCreateAlertFunc() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17226_To_Validate_Alert_Functionality_In_Saudi_Market", scriptName);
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
                    .verifyOnFeedbackMessage("The new alert has been added successfully")
            .verifyActiveAlertBtns();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17226_To_Validate_Alert_Functionality_In_Saudi_Market",
                    "Error on IOS_ASA_17226_To_Validate_Alert_Functionality_In_Saudi_Market6" + e.getMessage());
            e.printStackTrace();
        }
    }
}
