package Tests.Android.NewSanity;


import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;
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
            cashTransfer = new CashTransfersPage(driver);
            homePage.clickOnInvestFundsTab();
            homePage.clickOnFirstInvestPortfolio();
            cashTransfer.clickonInvestwithdraw()
                    .clickOnADDCashSource()
                    .selectArbBankAccount("0")
                    .enterCashAmount("1")
                    .TransferCash();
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