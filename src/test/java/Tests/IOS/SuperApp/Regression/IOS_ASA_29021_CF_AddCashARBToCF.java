package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29021_CF_AddCashARBToCF extends BaseTest {


    @Test(description = "IOS_ASA_29021_CF_AddCashARBToCF", groups = {"regression"})
    public void CF_AddCashARBToCF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29021_CF_AddCashARBToCF", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("crowd fund");
            new PortfoliosPage(driver).clickOnCFPortfolio();
            new CashTransfersPage(driver)
                    .select_CF_Add_cash()
                    .clickOnSourceBtn()
                    .selectARBAccounts()
                    .clickOnSelectBtn()
                    .enterCashAmount("20")
                    .clickOnTransferCash()
                    .clickOnConfirm()
                    .enterOtpArb()
                    .validateOnSuccessTxt("Success")
                    .clickOnDoneBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29021_CF_AddCashARBToCF",
                    "Error on IOS_ASA_29021_CF_AddCashARBToCF: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
