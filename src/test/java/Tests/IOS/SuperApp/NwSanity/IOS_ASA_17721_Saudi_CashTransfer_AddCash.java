package Tests.IOS.SuperApp.NwSanity;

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
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnSaudiMarketTab().clickOnSaudiMarketCard();
            new SaudiPortfolioPage(driver).clickOnAddCashBtn()
                    .selectArbAccount(0);
            new CashTransfersPage(driver)
                    .enterCashAmount("1")
                    .hideNumPad()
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
