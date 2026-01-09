package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29158_InternationalBrokerageEndtoEnd extends BaseTest {

    @Test(description = "IOS_ASA_29158_InternationalBrokerageEndtoEnd", groups = {"regression"})
    public void InternationalBrokerageEndtoEnd() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29158_InternationalBrokerageEndtoEnd", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("International");
            new MarketsPage(driver)
                    .searchAndClickOnStock_Trader(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuystockTrader();
                   // .clickOnBuyTogglTradere();
            new TradePadInternational(driver).buyOrderTrader();
            new Footer(driver).clickOnHome();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29082_InternationalBrokerageEndtoEnd",
                    "Error on IOS_ASA_29082_InternationalBrokerageEndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
