package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LiquidateHoldingsPage;
import Pages.Superapp.Android.PortfoliosPage;

import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17620_Verify_user_Cash_Transfer_From_HomePage extends BaseTest {
    Report.ReportManager ReportManager;
    HomePage homePage;
    PortfoliosPage portfolio;
    CashTransfersPage cashTransfer;
    HomePage homepage;
    @Test(description = " AM || Cash Transfer || Navigation ||To Verify user is able to navigate to Cash Transfer from home page || Android View")
    public void navigateTo_cashTransferpage() {
        ReportManager = new ReportManager(driver);
        homePage = new HomePage(driver);
        portfolio = new PortfoliosPage(driver);
        cashTransfer = new CashTransfersPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Verify_user_able_to_navigate_Cash_Transfer_from_home_page",scriptname);
            portfolio.clickOnAllPortfolios();
            Report.ReportManager.clickSkip();
            homePage.clickOnSaudiPortfolio();
            //cashTransfer.selectInvestmentPortfolio("0");
            cashTransfer.verify_Addcash();
            cashTransfer.verify_withdraw();
            cashTransfer.verify_Transfer();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify user is able to navigate to Cash Transfer from home page", "Verify user is able to navigate to Cash Transfer from home page");
         //   ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify user is able to navigate to Cash Transfer from home page", "Error on Verify user is able to navigate to Cash Transfer from home page");
        }

    }



}
