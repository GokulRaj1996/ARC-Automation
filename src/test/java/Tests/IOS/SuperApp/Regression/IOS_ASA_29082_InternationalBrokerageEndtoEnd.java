package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29082_InternationalBrokerageEndtoEnd extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_29082_InternationalBrokerageEndtoEnd", groups = {"regression"})
    public void InternationalBrokerageEndtoEnd() {
        reportManager=new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_29082_InternationalBrokerageEndtoEnd", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("all products")
                    .selectProductOption("international");
            new PortfoliosPage(driver)
                    .clickOnInternationalBrokerageCard();
            new CashTransfersPage(driver)
                    //.clickOnSource()
                    .clickOnAddCashBtn()
                    .clickOnSourceBtn()
                    .selectARBAccounts()
                    .clickOnSelectBtn()
//                    .clickOnDestinationBtn()
//                    .selectARCaccounts()
//                    .clickOnSelectBtn()
                    .enterCashAmount("100")
                    .clickOnTransferCash()
                    .clickOnConfirm()
                    .enterOtp()
                    .validateOnSuccessTxt("sent successfully")
                    .clickOnDoneBtn();
            ReportManager.closeSurvey();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            new TopBar(driver).clickOnProductsDM().checkAndSelectProduct("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnInternationalTab()
                    .clickOnInternationalBrokerageCard();
            new CashTransfersPage(driver)
                    .clickOnWithdraw()
                    .clickOnDestinationBtn()
                    .selectARBAccounts()
                    .clickOnSelectBtn()
                    .enterCashAmount("100")
                    .clickOnTransferCash()
                    .clickOnConfirm()
                    .validateOnSuccessTxt("sent successfully")
                    .clickOnDoneBtn();
            ReportManager.closeSurvey();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            reportManager.closeSurvey();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29082_InternationalBrokerageEndtoEnd",
                    "Error on IOS_ASA_29082_InternationalBrokerageEndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
