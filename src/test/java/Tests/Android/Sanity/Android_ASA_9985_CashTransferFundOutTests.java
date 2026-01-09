package Tests.Android.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;

import javax.mail.MessagingException;

public class Android_ASA_9985_CashTransferFundOutTests extends BaseTest {

    @Test(description = "Saudi Market || Cash Transfer || To validate cash functionality for Fund Out Portfolio to current account || Android || ASA-9985")
    public void cashOut() throws MessagingException, InterruptedException {
        new HomePage(driver).clickOnWithdrawBtn();
        new CashTransfersPage(driver).selectSaudiPortfolio("0")
                .clickOnToList().selectAccount()
                .enterCashAmount("1")
                .clickOnTransferBtn().clickOnConfirmBtn()
                .enterOtp()
                .validateOnSuccessTxt("Your cash transfer has been sent successfully")
                .clickOnDoneBtn();
    }



}
