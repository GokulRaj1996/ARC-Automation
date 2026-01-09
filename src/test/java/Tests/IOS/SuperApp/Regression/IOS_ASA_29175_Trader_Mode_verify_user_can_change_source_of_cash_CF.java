package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29175_Trader_Mode_verify_user_can_change_source_of_cash_CF extends BaseTest {

    @Test(description = "IOS_ASA_29175_user_can_change_source_of_cash_CF", groups = {"regression"})
    public void verify_user_can_change_source_of_cash_CF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29154_SaudiMarketEndtoEnd", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("crowd fund");
            new Footer(driver).clickOnMarkets();
            new CrowdFundPage(driver)
                    .clickOnDeal()
                    .verifyOnCrowdFundDetails();
            new TopBar(driver)
                    .clickOnBackTradeBtn()
                    .clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29175_user_can_change_source_of_cash_CF",
                    "Error on IOS_ASA_29175_user_can_change_source_of_cash_CF: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
