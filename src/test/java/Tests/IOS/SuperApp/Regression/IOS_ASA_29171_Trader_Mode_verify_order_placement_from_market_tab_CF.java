package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29171_Trader_Mode_verify_order_placement_from_market_tab_CF extends BaseTest {

    @Test(description = "IOS_ASA_29171_verify_order_placement_from_market_tab_CF", groups = {"regression"})
    public void verify_order_placement_from_market_tab_CF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29154_verify_order_placement_from_market_tab_CF", this.getClass().getSimpleName());

            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("crowd fund");
            new Footer(driver)
                    .clickOnMarkets();
            new CrowdFundPage(driver)
                    .clickOnDeal()
                    .verifyOnCrowdFundDetails()
                    .enter_cf_CashAmount("1")
                    .clickOnAnywhere();
            new LoginPage(driver).clickAnyWhere();
            new CrowdFundPage(driver)
                    .clickOn_cf_InvestBtn()
                    .clickOnTerms()
                    .clickOn_cf_Confirm();
            new LoginPage(driver).enterOtp();
            new CrowdFundPage(driver)
                    .verifyOrdersreceived()
                    .clickOnViewOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29082_InternationalBrokerageEndtoEnd",
                    "Error on IOS_ASA_29082_InternationalBrokerageEndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
