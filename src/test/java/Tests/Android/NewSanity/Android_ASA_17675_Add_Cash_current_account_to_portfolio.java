package Tests.Android.NewSanity;

import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17675_Add_Cash_current_account_to_portfolio extends BaseTest {
    Report.ReportManager ReportManager;
    HomePage homePage;
    CashTransfersPage cashTransfer;

    @Test(description = "AM-Cash transfer SAR || Verify if user is able to do Fund In ( Add Cash ) current account to portfolio")
    public void addCashToInvestmentFunds() throws MessagingException, InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("user_able_to_Fund_In_current_account_to_portfolio",scriptname);
            homePage = new HomePage(driver);
            cashTransfer = new CashTransfersPage(driver);
            //  homePage.clickSkip();
            homePage.clickOnInvestFundsTab();
            homePage.clickOnFirstInvestPortfolio();
            cashTransfer.clickOnAddCash();
            cashTransfer.selectArbBankAccount("0");
            cashTransfer.enterCashAmount("1");
            cashTransfer.TransferCash();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "user_able_to_Fund_In_current_account_to_portfolio", "user_able_to_Fund_In_current_account_to_portfolio");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        }
        catch(Exception e){
            ReportManager.LogResult("micFail", "Verify if user is able to do Fund In ( Add Cash ) current account to portfolio",
                    "Error on  ( Add Cash ) current account to portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
