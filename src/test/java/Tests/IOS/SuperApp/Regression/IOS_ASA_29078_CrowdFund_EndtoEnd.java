package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29078_CrowdFund_EndtoEnd extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_29078_CrowdFund_EndtoEnd", groups = {"regression"})
    public void crowdfund_EndtoEnd() {
        reportManager=new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_29078_InternationalBrokerageEndtoEnd", this.getClass().getSimpleName());
            new TopBar(driver)
                    .selectProductOption("crowd fund");
            new PortfoliosPage(driver)
                    .clickOnCFPortfolio();
           /* new CashTransfersPage(driver)
                    .select_CF_Add_cash()
                    .clickOnSourceBtn()
                    .selectARBAccounts()
                    .clickOnSelectBtn()
                    .enterCashAmount("100")
                    .clickOnTransferCash()
                    .clickOnConfirm()
                    .enterOtpArb()
                    .validateOnSuccessTxt("sent successfully")
                    .clickOnDoneBtn();
            reportManager.closeSurvey();
            new TopBar(driver).clickOnBackBtn();
           */ /*new TopBar(driver).clickOnProductsDM().checkAndSelectProduct("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnSaudiMarketTab()
                    .clickOnSaudiMarketCard();*/
            new CrowdFundPage(driver)
                    .clickOnTransfer()
                    .clickOnDest()
                    .selectARBAccounts()
                    .clickOnselctbtn()
                    .enterCashAmount("10")
                    .closeNativeKeyboard()
                    .clickOnTransferCash()
                    .clickOnConfirm()
                    .enterOtp()
                    .validateSuccessMSG("successfully")
                    .clickOnDone();
            reportManager.closeSurvey();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29080_SaudiMarket_EndtoEnd",
                    "Error on IOS_ASA_29080_SaudiMarket_EndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
