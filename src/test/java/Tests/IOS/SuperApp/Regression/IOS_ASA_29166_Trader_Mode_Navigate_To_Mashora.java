package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29166_Trader_Mode_Navigate_To_Mashora extends BaseTest {

    @Test(description = "IOS_ASA_29166_Trader_Mode_Navigate_To_Mashora", groups = {"regression"})
    public void Trader_Mode_Navigate_To_Mashora() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29166_Trader_Mode_Navigate_To_Mashora", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Al Rajhi Mashorah");
            new HomePage(driver).verifyMashorahBtns();
                   // .clickOnCancelMashorah();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29166_Trader_Mode_Navigate_To_Mashora",
                    "Error on IOS_ASA_29166_Trader_Mode_Navigate_To_Mashora: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
