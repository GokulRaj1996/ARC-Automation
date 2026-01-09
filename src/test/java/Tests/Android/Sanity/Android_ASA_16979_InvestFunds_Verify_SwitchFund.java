package Tests.Android.Sanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.SwitchPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16979_InvestFunds_Verify_SwitchFund extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Investment Funds || To validate Switch functionality for Low/High Risk Fund - Android View || ASA-16979")
    public void verifyOnManageAutoSubBtn() {
    	ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_16979_InvestFunds_Verify_SwitchFund", scriptname);
            new HomePage(driver).clickOnInvestFundsTab()
                    .clickOnInvestPortfolio();
            new InvestPortfolioPage(driver).clickOnSwitch();
            new SwitchPage(driver).clickOnSwitchTo()
                    //.selectLowFilter()
                    // .firstFundCheck()
                    .selectFunds(0)
                    .enterSwitchAmount()
                    .checkTerms()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnBackToProductsBtn();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ManageAutoSubBtn",
                    "Error on Verify_ManageAutoSubBtn\": /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
