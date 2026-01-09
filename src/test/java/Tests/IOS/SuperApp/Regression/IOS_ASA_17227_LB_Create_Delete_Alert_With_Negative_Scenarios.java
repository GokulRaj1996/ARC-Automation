package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17227_LB_Create_Delete_Alert_With_Negative_Scenarios extends BaseTest {

    @Test(description = "IOS_ASA_17227_LB_Create_Delete_Alert_With_Negative_Scenarios")
    public void verifyAlertFunc(){
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17227_LB_Create_Delete_Alert_With_Negative_Scenarios", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnAlertBtn();
            new AlertPage(driver)
                    .clickOn3DotBtn()
                    .clickOnCreateAlertBtn()
                    .selectAlertStock()
                    .selectAlertChannels()
                    .selectAlertType()
                    .selectAlertOperator()
                    .enterAlertValue("50")
                    .selectAlertExpDate()
                    .clickOnAlertSaveBtn()
                    .verifyOnFeedbackMessage("The new alert has been added successfully")
            .verifyActiveAlertBtns();
            // Negative Scenarios
            new AlertPage(driver).clickOn3DotBtn()
                    .clickOnCreateAlertBtn()
                    .selectAlertStock()
                    .clickOnAlertSaveBtn()
                    .verifyOnFeedbackMessage("Please fill all mandatory fields to create an alert.")
                    .selectAlertChannels()
                    .selectAlertType()
                    .selectAlertOperator()
                    .selectAlertExpDate()
                    .enterAlertValue("sda@$%")
                    .clickOnAlertSaveBtn()
                    .verifyOnFeedbackMessage("Please enter a valid value for the chosen criteria.");
            // Delete Alert
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            new AlertPage(driver).deleteAlert();
            // Navigate Home
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17227_LB_Create_Delete_Alert_With_Negative_Scenarios",
                    "Error on IOS_ASA_17227_LB_Create_Delete_Alert_With_Negative_Scenarios" + e.getMessage());
            e.printStackTrace();
        }
    }
}
