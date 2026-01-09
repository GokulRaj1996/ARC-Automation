package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17720_Saudi_FundOut extends BaseTest {

    @Test(description = "verifySaudiFundOut", groups = {"regression"})
    public void verifySaudiFundOut() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verifySaudiFundOut", scriptName);

            new TopBar(driver).checkAndSelectProduct("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnSaudiMarketCard();
            new CashTransfersPage(driver)
                    .clickonTransfer()
                    .clickOnSourceBtn()
                    .selectARCaccounts()
                    .clickOnSelectBtn()
                    .clickOnDestinationBtn()
                    .selectSaudiPortfolio("0")
                    .clickOnSelectBtn();
            new CashTransfersPage(driver)
                    .enterCashAmount("1")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                            .clickOnDoneBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.closeSurvey();
           new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifySaudiFundOut",
                    "Error on verifySaudiFundOut: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
