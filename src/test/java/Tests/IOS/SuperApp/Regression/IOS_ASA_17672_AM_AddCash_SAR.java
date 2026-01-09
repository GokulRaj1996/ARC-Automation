package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17672_AM_AddCash_SAR extends BaseTest {


    @Test(priority = 1, groups = {"regression"})
    public void cashTransferInvestSAR() {

        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_AM_AddCashSAR", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("investment fund");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver)
                    .clickOnInvestFundPortfolioCard();
            new CashTransfersPage(driver)
                    .select_CF_Add_cash()
                    .clickOnSourceBtn()
                    .selectARBAccounts()
                    .clickOnSelectBtn()
                    .enterCashAmount("1")
                    .clickOnDestinationBtn()
                    .clickOnInvsFundsPortfolio()
                    .selectInvsFundsaccount()
                    .clickOnSelectBtn()
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnSuccessTxt("successfully")
                    .clickOnDoneBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_AM_AddCashSAR",
                    "Error on Verify_AM_AddCashSAR: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}



