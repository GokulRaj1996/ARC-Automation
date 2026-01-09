package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16659_Notifications_CashTransfer extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Settings || Notifications || Verify if user is getting Notification for cash transfer || IOS view || ASA-16659")
    public void verifyNotificationForCashTransfer() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            reportManager.CreateResultFile("Verify if user is getting Notification for cash transfer || IOS view || ASA-16659", scriptname);

            new HomePage(driver).clickOnInternalTransfersBtnIOS();
            new CashTransfersPage(driver).selectSaudiPortfolio("0")
                    .enterCashAmount("1")
                    .selectSaudiPortfolio("0")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .clickOnDoneBtn()
                    .verifyOnSmsAndMailNotifications();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify if user is getting Notification for cash transfer || IOS view || ASA-16659", "Error on Verify if user is getting Notification for cash transfer || IOS view || ASA-16659: /n" + e.getMessage());
            e.printStackTrace();

        }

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
