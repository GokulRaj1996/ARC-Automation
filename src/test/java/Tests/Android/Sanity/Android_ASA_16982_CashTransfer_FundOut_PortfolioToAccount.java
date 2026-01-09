package Tests.Android.Sanity;

import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_16982_CashTransfer_FundOut_PortfolioToAccount extends BaseTest {
    ReportManager reportManager;
    @Test(description = "Saudi Market || Cash Transfer || To validate cash functionality for Fund Out Portfolio to current account || Android || ASA-16982")
    public void cashOut() throws MessagingException, InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_16982_CashTransfer_FundOut_PortfolioToAccount",scriptname);
            new HomePage(driver).clickOnWithdrawBtn();
            new CashTransfersPage(driver).selectSaudiPortfolio("0")
                    .enterCashAmount("1")
                    .clickOnADDCashSource()
                    .selectArbBankAccount("0")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp();
                    // .validateOnSuccessTxt()
                  //  .clickOnDoneBtn();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        }catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Fund out portfolio to current account || Android view || ASA-16982","Error on Verify Fund out portfolio to current account || Android view || ASA-16982: /n"+e.getMessage());
            e.printStackTrace();

        }

    }



}
