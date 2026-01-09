package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Pages.UPM.Android.InvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29323_Subscription_page_minor_change_UI extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_17659_IF_Sell_Partial")
    public void Subscription_page_change() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_29323_Subscription_page_minor_change_UI", scriptName);
            new TopBar(driver).selectProductOption("investment fund");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnInvestFundTab()
                    .chooseFirstFundCheck()
                    .clickOnInvestBtn();
            new InvestmentOrderDetailsPage(driver)
                    .clickonFundType()
                    .fundTypeMonthly()
                    .setDuedate()
                    .setDuration();
                    //.buyOrder();
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            new Footer(driver)
                    .clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17659_IF_Sell_Partial",
                    "Error on IOS_ASA_17659_IF_Sell_Partial: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
