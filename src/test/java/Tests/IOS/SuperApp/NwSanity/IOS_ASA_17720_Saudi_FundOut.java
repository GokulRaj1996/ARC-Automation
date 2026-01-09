package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17720_Saudi_FundOut extends BaseTest {
    ReportManager reportManager;

    @Test(description = "verifySaudiFundOut", groups = {"regression"})
    public void verifySaudiFundOut() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("verifySaudiFundOut", scriptname);

            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnSaudiMarketTab().clickOnSaudiMarketCard();
            new SaudiPortfolioPage(driver).clickOnWithdrawBtn()
                    .selectArbAccount(0);
            new CashTransfersPage(driver).enterCashAmount("1")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp();
            ReportManager.closeSurvey();
            new CashTransfersPage(driver).validateOnCashOut()
                    .clickOnDoneBtn()
                    .clickOnNotNowBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifySaudiFundOut",
                    "Error on verifySaudiFundOut: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
