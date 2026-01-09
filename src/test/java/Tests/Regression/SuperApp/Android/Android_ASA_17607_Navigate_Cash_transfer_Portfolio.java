package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.PortfoliosPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17607_Navigate_Cash_transfer_Portfolio extends BaseTest {

    Report.ReportManager ReportManager;
    HomePage homePage;
    PortfoliosPage portfolio;
    CashTransfersPage cashTransfer;
    @Test(description = "LB || Cash Transfer || Verify user is able to navigate cash transfer from portfolio screen || Android View")
    public void navigateTo_cashTransferpage() {
        ReportManager = new ReportManager(driver);
        //homePage = new HomePage(driver);
        portfolio = new PortfoliosPage(driver);
        cashTransfer = new CashTransfersPage(driver);
        homePage=new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("verify_user_able_to_navigate_cash_transfer_from_portfolio_screen",scriptname);
            portfolio.clickOnAllPortfolios();
            // portfolio.clickOnInvestPortfolio();
            Report.ReportManager.clickSkip();
            //portfolio.clickOnInvestFunds();
            //cashTransfer.clickOnToList();
            homePage.clickOnSaudiPortfolio();
            //cashTransfer.selectInvestmentPortfolio("0");
            cashTransfer.verify_Addcash();
            cashTransfer.verify_withdraw();
            cashTransfer.verify_Transfer();
           BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "navigate_cash_transfer_from_portfolio_screen", "navigate_cash_transfer_from_portfolio_screen is working");
         //   ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
            //ReportManager.LogResult("micPass", "user is able to navigate cash transfer from portfolio screen", "user is able to navigate cash transfer from portfolio screen");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "user is able to navigate cash transfer from portfolio screen", "user is able to navigate cash transfer from portfolio screen");
            e.printStackTrace();
        }

    }




}
