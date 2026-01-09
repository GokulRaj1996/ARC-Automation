package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17428_Cash_In_Transfer_ARBtoUSD extends BaseTest {


    @Test(description = "IOS_ASA_17428_Cash_In_Transfer_ARBtoUSD")
    public void Cash_In_Transfer_ARBtoUSD() {
        String simpleName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17428_Cash_In_Transfer_ARBtoUSD", simpleName);
            new TopBar(driver).checkAndSelectProduct("investment fund");
            new HomePage(driver)
                    .clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver)
                    .clickOnInvestFundPortfolioCard()
                    .selectPortfolioCurrency("USD");
            new CashTransfersPage(driver)
                    .clickOnif_AddCashBtn()
                    .clickOnSourceBtn()
                    .selectArbBankAccount()
                    .clickOnSelectBtn()
                    .enterCashAmount("1")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnCashOut()
                    .clickOnDoneBtn();
            ReportManager.closeSurvey();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17428_Cash_In_Transfer_ARBtoUSD",
                    "Error on IOS_ASA_17428_Cash_In_Transfer_ARBtoUSD: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
