package Tests.Android.Sanity;

import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_16659_Notifications_CashTransfer extends BaseTest {

    @Test(description = "Settings || Notifications || Verify if user is getting Notification for cash transfer || Android view || ASA-16659")
    public void verifyNotificationForCashTransfer() throws MessagingException, InterruptedException {
        new HomePage(driver).clickOnTransferBtn();
        new CashTransfersPage(driver).selectSaudiPortfolio("0")
                .clickOnToList().selectSaudiPortfolio("0")
                .enterCashAmount("1")
                .clickOnTransferBtn().clickOnConfirmBtn()
                .clickOnDoneBtn()
                .verifyOnSmsAndMailNotifications();

//        if(OtpReader.smsFlag.equals(Boolean.TRUE)){
//            ReportManager.LogResult("micPass","Verify on SMS Notification","SMS Notification received successfully");
//            System.out.println("SMS Pass");
//        }
//        if(OtpReader.mailFlag.equals(Boolean.TRUE)){
//            ReportManager.LogResult("micPass","Verify on mail Notification","mail Notification received successfully");
//            System.out.println("mail Pass");
//        }

    }
}
