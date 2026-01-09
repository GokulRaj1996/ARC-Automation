package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InternalTransferpage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17447_IB_CashTransfer_FromAccountToPortfolio extends BaseTest {
    ReportManager reportManager;

    @Test(description = "CashTransfer", groups = {"regression"})
    public void CashTransfer() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17447_IB_CashTransfer_FromAccountToPortfolio", scriptName);
            new HomePage(driver).clickOnInternalTransfersBtnIOS();
            new InternalTransferpage(driver).clickOnARCAccount().enterTransAmount("1").HideKeyboard().selectIBMarketOption()
                    .selectUSdPortfolioOption().clickTransferBTN().clickConfirmBTN();
            ReportManager.closeSurvey();
            new InternalTransferpage(driver).clickBackToDashboardBTN();
            ReportManager.clickNotNow();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17447_IB_CashTransfer_FromAccountToPortfolio",
                    "Error on IOS_ASA_17447_IB_CashTransfer_FromAccountToPortfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
