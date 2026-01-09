package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29146_Trader_Mode_AM_End_To_End extends BaseTest {

    @Test(description = "IOS_ASA_29146_InvestFundPageEndtoEnd", groups = {"regression"})
    public void InvestFundPageEndtoEnd() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29146_InvestFundPageEndtoEnd", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).enableLiteMode();
            new Footer(driver).clickOnMarkets();
            new TradeInvestmentFundsPage(driver)
                    .validateInvestFund()
                    .validateInvestFundPagedetails();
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
