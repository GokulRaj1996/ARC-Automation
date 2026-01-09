package Tests.Android.Sanity;

import Pages.Superapp.Android.CashTransfersPage;
import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.IOS.HomePage;

import javax.mail.MessagingException;

public class Android_ASA_9969_CashTransferTests extends BaseTest {




    @Test(description = "AM || Cash transfer SAR || Verify if user is able to do Fund in || Android View || ASA-9969")
    public void addCashToInvestmentFunds() throws MessagingException, InterruptedException {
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
