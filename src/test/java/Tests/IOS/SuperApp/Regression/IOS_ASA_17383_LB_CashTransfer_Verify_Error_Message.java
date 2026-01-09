package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17383_LB_CashTransfer_Verify_Error_Message extends BaseTest {
    ReportManager reportManager;

    @Test(description = "LB || Cash transfer|| Verify Error messages for invalid cases || IOS view|| ASA-17383")
    public void CashTransfer() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("LB_CashTransfer_Verify_Error_Message", scriptName);
//            new Footer(driver).clickOnDiscover();
//            new DiscoverPage(driver)
//                    .clickOnSaudiMarketTab().clickOnMyPortfoliosLB();
//            new PortfoliosPage(driver)
//                    .moveToPortfolios().clickOnSaudiPortfolio();
            new TopBar(driver).checkAndSelectProduct("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnSaudiMarketTab().clickOnSaudiMarketCard();
            new SaudiPortfolioPage(driver).clickOnWithdrawBtn()
                    .selectArbAccount(0);
            new CashTransfersPage(driver).enterCashAmount("99999999999999")
                    .validateErrorMessage();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_CashTransfer_Verify_Error_Message",
                    "Error on LB_CashTransfer_Verify_Error_Message: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
