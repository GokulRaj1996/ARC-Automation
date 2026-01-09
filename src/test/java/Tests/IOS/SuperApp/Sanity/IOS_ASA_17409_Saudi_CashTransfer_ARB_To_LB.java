package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.SaudiPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17409_Saudi_CashTransfer_ARB_To_LB extends BaseTest {

    @Test(description = "IOS_ASA_17409_Saudi_CashTransfer_ARB_To_LB")
    public void verifyCashInARBtoLB() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
                ReportManager.CreateResultFile("IOS_ASA_17409_Saudi_CashTransfer_ARB_To_LB", scriptName);
                new HomePage(driver).clickOnSaudiPortfolioIOS();
                new SaudiPortfolioPage(driver).clickOnAddCashBtn()
                        .selectArbAccount(0);
                new CashTransfersPage(driver)
                        .enterCashAmount("1")
                        .hideNumPad()
                        .clickOnTransferBtn()
                        .clickOnConfirmBtn()
                        .enterOtpArb();
                ReportManager.closeSurvey();
                new CashTransfersPage(driver).clickOnDoneBtn();
                ReportManager.clickNotNow();
                BaseTest.executionStatus = "Success";
                new Footer(driver).clickOnHome();
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "verifyCashInARBtoLB",
                        "Error on verifyCashInARBtoLB: /n" + e.getMessage());
                e.printStackTrace();

            }

//        if(OtpReader.smsFlag.equals(Boolean.TRUE)){
//            reportManager.LogResult("micPass","Verify on SMS Notification","SMS Notification received successfully");
//            System.out.println("SMS Pass");
//        }
//        if(OtpReader.mailFlag.equals(Boolean.TRUE)){
//            reportManager.LogResult("micPass","Verify on mail Notification","mail Notification received successfully");
//            System.out.println("mail Pass");
//        }

    }
}
