package Tests.IOS.SuperApp.NwSanity;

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
            new TopBar(driver).clickOnProductsDM().selectProductOption("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnInvestFundsTab()
                    .clickOnInvestFundPortfolioCard()
                    .selectPortfolioCurrency("USD");
            new CashTransfersPage(driver).clickOnAddCashBtn()
                    .selectArbBankAccount()
                    .enterCashAmount("1")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp();
            ReportManager.closeSurvey();
            new CashTransfersPage(driver) .validateOnCashOut().clickOnDoneBtn();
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
