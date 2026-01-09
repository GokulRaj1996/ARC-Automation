package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.FundsPage;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TradeInvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16977_InvestFunds_Verify_Subscribe_LowRiskFund extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Backend || Investment Fund || To validate Invest functionality Subscribe for Low-Risk Fund - IOS View || ASA-16977")
    public void subscribeLowFund() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Investment_Fund_validate_Invest_functionality_Subscribe_for_Low_Risk_Fund_IOS_ASA_16977", scriptname);
            new HomePage(driver).clickOnTradeBtn()
                    .clickOnSubscribeFundsBtn();
            reportManager.clickSkip();
            new FundsPage(driver)
                    .clickOnSearchFilterBtn()
                    .selectCurrencyFilter("SAR")
                    .selectRiskFilter("low")
                    .clickOnFilterConfirmBtn()
                    .clickOnFirstFund();
            new TradeInvestmentFundsPage(driver).enterAmount("invest", "10")
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("invest")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnInvestSuccessTxt()
                    .clickOnBackToProductsButton();
//            new TopBar(driver).clickOnBackTradeBtn();
//            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Backend || Investment Fund || To validate Invest functionality Subscribe for Low-Risk Fund - IOS View || ASA-16977",
                    "Error on Backend || Investment Fund || To validate Invest functionality Subscribe for Low-Risk Fund - IOS View || ASA-16977: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
