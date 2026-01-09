package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16905_InvestFunds_Verify_Subscribe_HighRiskFund extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Backend || Investment Fund || To validate Invest functionality Subscribe for High-Risk Fund - IOS View || ASA-16905")
    public void subscribeHighFund() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Backend_Investment_Fund_To_validate_Invest_functionality_Subscribe_for_High_Risk_Fund_IOS_View_ASA_16905", scriptname);
            new HomePage(driver).clickOnTradeBtn()
                    .clickOnSubscribeFundsBtn();
            reportManager.clickSkip();
            new FundsPage(driver)
                    .clickOnSearchFilterBtn()
                    .selectCurrencyFilter("SAR")
                    .selectRiskFilter("High")
                    .clickOnFilterConfirmBtn()
                    .clickOnFirstFund();
            new TradeInvestmentFundsPage(driver)
                    .enterAmount("invest", "10")
                    .clickOnPlaceOrderBtn()
                    .clickOnAcknowledgeBtn()
                    .clickOntermsCheckBox("invest")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnInvestSuccessTxt()
                    .clickOnBackToProductsButton();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Backend || Investment Fund || To validate Invest functionality Subscribe for High-Risk Fund - IOS View || ASA-16905",
                    "Error on Backend || Investment Fund || To validate Invest functionality Subscribe for High-Risk Fund - IOS View || ASA-16905: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
