package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17721_Saudi_CashTransfer_AddCash extends BaseTest {
    ReportManager reportManager;

    @Test(description = "verifyCashInARBtoLB", groups = {"regression"})
    public void verifyCashInARBtoLB() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("validate_cash_in_functionality_from_ARB_to_LB", scriptname);
            new TopBar(driver).selectProductOption("saudi market");
            new HomePage(driver).selectPortfolio(0);
            new SaudiPortfolioPage(driver)
                    .clickOnAddCashBtn();
            new CashTransfersPage(driver)
                    .clickOnSourceBtn()
                    .selectArbBank()
                    .enterCashAmount("10")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtpArb()
                    .validateOnSuccessTxt("successfully");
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
//            ReportManager.LogResult("micPass","Verify on SMS Notification","SMS Notification received successfully");
//            System.out.println("SMS Pass");
//        }
//        if(OtpReader.mailFlag.equals(Boolean.TRUE)){
//            ReportManager.LogResult("micPass","Verify on mail Notification","mail Notification received successfully");
//            System.out.println("mail Pass");
//        }

    }
}
