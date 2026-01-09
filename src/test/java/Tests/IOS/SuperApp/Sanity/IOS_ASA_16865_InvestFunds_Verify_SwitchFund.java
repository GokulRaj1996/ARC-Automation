package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16865_InvestFunds_Verify_SwitchFund extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Investment Funds || To validate Switch functionality for Low/High Risk Fund - IOS View|| ASA-16865")
    public void switchLowFund() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_16865_InvestFunds_Verify_SwitchFund", scriptname);
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOnSwitchIOS();
            new SwitchPage(driver).clickOnSwitchTo()
                    .selectLowFilterIOS()
                    .selectFunds(0)
                    .clickOnTotalNoOfUnits()
                    .checkTermsIOS()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnBackToProductsBtn();
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validate Switch functionality for Low/High Risk Fund - IOS View|| ASA-16865",
                    "Error on validate Switch functionality for Low/High Risk Fund - IOS View|| ASA-16865: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
