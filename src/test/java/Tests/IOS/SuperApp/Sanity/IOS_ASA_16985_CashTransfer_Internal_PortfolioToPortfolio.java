package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.SaudiPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16985_CashTransfer_Internal_PortfolioToPortfolio extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Saudi Market || Cash Transfer || To validate cash functionality for Fund Out Portfolio to Portfolio || IOS || ASA-16985")
    public void internalTransfer() {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("validate_cash_functionality_for_Fund_Out_Portfolio_to_current_account_IOS_ASA_16985", scriptname);
            new HomePage(driver).clickOnSaudiPortfolioIOS();
            new SaudiPortfolioPage(driver).clickOnTransferBtn()
                    .selectSaudiPortfolio(0);
            new CashTransfersPage(driver).enterCashAmount("1")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn();
            reportManager.closeSurvey();
            new CashTransfersPage(driver)
                    .clickOnPortfolioDetails()
                    .clickOnNotNowBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            reportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            reportManager.LogResult("micFail", "validate cash functionality for Fund Out Portfolio to current account || IOS || ASA-16985", "Error on validate cash functionality for Fund Out Portfolio to current account || Android || ASA-9985: /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
