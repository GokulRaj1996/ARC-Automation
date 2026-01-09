package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29080_SaudiMarket_EndtoEnd extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_29080_SaudiMarket_EndtoEnd", groups = {"regression"})
    public void SaudiMarket_EndtoEnd() {
        reportManager=new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_29080_InternationalBrokerageEndtoEnd", this.getClass().getSimpleName());
            new TopBar(driver)
                    .selectProductOption("saudi market");
            new PortfoliosPage(driver)
                    .clickOnSaudiPortfolio();
            new CashTransfersPage(driver)
                    .clickOnAddCashBtn()
                    .clickOnSourceBtn()
                    .selectARBAccounts()
                    .clickOnSelectBtn()
                    .enterCashAmount("10")
                    .clickOnTransferCash()
                    .clickOnConfirm();

                    //.enterOtp()
                    //.validateOnSuccessTxt("sent successfully")
                   // .clickOnDoneBtn();
            //ReportManager.closeSurvey();
            new TopBar(driver).clickOnBackBtn();
            new TopBar(driver).clickOnBackBtn();
            new CashTransfersPage(driver)
                    .clickonTransfer()
                    .clickOn_withdraw()
                    .clickOnDestinationBtn()
                    .withdrawArbBank()
                    .clickOnSelectBtn()
                    .enterCashAmount("100")
                    .clickOnTransferCash()
                    .clickOnConfirm()
                    .enterOtp()
                    .validateOnSuccessTxt("sent successfully")
                    .clickOnDoneBtn();
            ReportManager.closeSurvey();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29080_SaudiMarket_EndtoEnd",
                    "Error on IOS_ASA_29080_SaudiMarket_EndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
