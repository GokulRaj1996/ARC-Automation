package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17676_Fund_out_Cash_Out_portfolio_to_current_account extends BaseTest {
    Report.ReportManager ReportManager;
    HomePage homePage;
    CashTransfersPage cashTransfer;
    String scriptname = this.getClass().getSimpleName();

    @Test(description = "AM-Cash transfer SAR || Verify if user is able to do Fund In ( Add Cash ) current account to portfolio || Android view")

    public void addCashToInvestmentFunds() throws MessagingException, InterruptedException {
        try {
            ReportManager.CreateResultFile("Android_ASA_17676_Fund_out_Cash_Out_portfolio_to_current_account", scriptname);
            homePage = new HomePage(driver);
            new TopBar(driver).checkAndDisableLiteMode();
           /* cashTransfer = new CashTransfersPage(driver);
            new TopBar(driver).checkAndDisableLiteMode();
            homePage.clickOnInvestFundsTab();
            homePage.clickOnFirstInvestPortfolio();
            cashTransfer.clickonInvestwithdraw()
                    .clickOnADDCashSource()
                    .selectArbBankAccount("0")
                    .enterCashAmount("1")
                    .TransferCash();*/
            new CashTransfersPage(driver).CF_Tranactions("PortFolioDashboard","InternalTransfer","AM","ARB Accounts","Account - (**9500) ﷼","0901","USD");
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Fund_out_Cash_Out_portfolio_to_current_account", "Fund_out_Cash_Out_portfolio_to_current_account");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "user is able to do Fund Out from AM Portfolio to ARB USD",
                    "Error on  user is able to do Fund Out from AM Portfolio to ARB USD: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}