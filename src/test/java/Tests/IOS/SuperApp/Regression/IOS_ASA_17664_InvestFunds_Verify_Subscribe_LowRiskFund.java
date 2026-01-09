package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17664_InvestFunds_Verify_Subscribe_LowRiskFund extends BaseTest {
    ReportManager reportManager;

    @Test(description = "validate Invest functionality Subscribe for High-Risk Fund - IOS View",groups = {"regression"})
    public void subscribeLowFund() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("subscribeLowFund", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver)
                    .clickOnTradeBtn()
                    .clickOnSubscribeFundsBtn();
            new FundsPage(driver)
                    .clickOnSearchFilterBtn()
                    .selectCurrencyFilter("SAR")
                    .selectRiskFilter("low")
                    .clickOnFilterConfirmBtn()
                    .clickOnFirstFund();
            new TradeInvestmentFundsPage(driver)
                    .enterAmount("invest", "10")
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("invest")
                    .clickOnConfirmBtn();
                   /* .enterOtp()
                    .validateOnInvestSuccessTxt()
                    .clickOnBackToProductsButton();
            new Footer(driver).clickOnHome();*/
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "subscribeLowFund",
                    "Error on subscribeLowFund: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
