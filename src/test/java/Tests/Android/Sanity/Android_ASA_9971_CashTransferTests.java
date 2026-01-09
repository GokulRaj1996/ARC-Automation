package Tests.Android.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.HomePage;

import javax.mail.MessagingException;

public class Android_ASA_9971_CashTransferTests extends BaseTest {


    @Test(description = "AM || Cash transfer USD || Verify if user is able to do Fund Out || Android view || ASA-9971")
    public void addUsdCashToInvestmentFunds() throws MessagingException, InterruptedException {
        new HomePage(driver).clickOnAddCashBtn()
                .clickOnArbAccountsBtn();
        new CashTransfersPage(driver).clickOnToList()
                .selectInvestmentPortfolio("0")
                .enterCashAmount("1")
                .clickOnArbTransferBtn()
                .clickOnConfirmBtn()
                .enterOtp()
                .validateOnSuccessTxt("Your cash transfer has been sent successfully")
                .clickOnDoneBtn();
    }
}
