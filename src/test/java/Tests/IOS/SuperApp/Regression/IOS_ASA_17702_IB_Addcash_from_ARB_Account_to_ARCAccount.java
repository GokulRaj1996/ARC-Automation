package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17702_IB_Addcash_from_ARB_Account_to_ARCAccount extends BaseTest {
    ReportManager reportManager;

    @Test(description = "CashTransfer", groups = {"regression"})
    public void CashTransfer() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17702_IB_Addcash_from_ARB_Account_to_ARCAccount", scriptName);
           //new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products").selectProductOption("international");
            new InternationalBrokeragePage(driver)
                    .tapOnAddCash()
                    .clickOnSource()
                    .selectARBAccounts()
                    .selectBtn()
                    .enterCashAmount("1")
                    .HideKeyboard()
                    .clickOnDestination()
                    .selectARCAccounts()
                    .selectBtn()
                    .clickOnTransferCash()
                    .clickOnConfirm();
            new CashTransfersPage(driver).enterOtpE2E()
                            .clickOnDoneBtn();
            ReportManager.closeSurvey();
//            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17702_IB_Addcash_from_ARB_Account_to_ARCAccount",
                    "Error on IOS_ASA_17702_IB_Addcash_from_ARB_Account_to_ARCAccount: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
