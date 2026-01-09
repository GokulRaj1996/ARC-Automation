package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29151_Trader_Mode_LB_Create_Alert extends BaseTest {

    @Test(description = "IOS_ASA_29151_Trader_Mode_LB_Create_Alert", groups = {"regression"})
    public void createAlert() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29151_Trader_Mode_LB_Create_Alert", this.getClass().getSimpleName());
            new TopBar(driver)
                    .checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Saudi Market");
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
                    .enterAlertValue()
                    .selectAlertExpDate()
                    .clickOnAlertSaveBtn()
                    .verifyOnFeedbackMessage("The new alert has been added successfully")
                    .verifyActiveAlertBtns();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29151_Trader_Mode_LB_Create_Alert",
                    "Error on IOS_ASA_29151_Trader_Mode_LB_Create_Alert: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
