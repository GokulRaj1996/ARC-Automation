package Tests.Android.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.HomePage;

import javax.mail.MessagingException;

public class Android_ASA_9979_CashTransferFundInTests extends BaseTest {



    @Test(description = "Saudi Market || Cash Transfer || To validate cash functionality for Fund in Current Account to Portfolio || Android || ASA-9979")
    public void addCashToSaudiMarket() throws MessagingException, InterruptedException {
        new HomePage(driver).clickOnAddCashBtn()
                .clickOnArbAccountsBtn();
        new CashTransfersPage(driver).clickOnToList()
                .selectSaudiPortfolio("0")
                .enterCashAmount("1")
                .clickOnArbTransferBtn()
                .clickOnConfirmBtn()
                .enterOtp()
                .validateOnSuccessTxt("Your cash transfer has been sent successfully")
                .clickOnDoneBtn();
    }

}
