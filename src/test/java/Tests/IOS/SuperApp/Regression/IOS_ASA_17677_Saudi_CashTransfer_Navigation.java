package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17677_Saudi_CashTransfer_Navigation extends BaseTest {

    @Test(description = "LB || Cash Transfer || To Verify user is able to navigate cash transfer from Discover page || iOS", groups = {"regression"})
    public void verifyCashTransferNavigation() {
        try {
            ReportManager.CreateResultFile("verifyCashTransferNavigation", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnMySaudiPortfolios();
            new SaudiPortfolioPage(driver)
                    .clickOnFirstPortfolio()
                    .clickOnTransferBtn()
                    .validateCancelBtnExist();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyCashTransferNavigation",
                    "Error on verifyCashTransferNavigation: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
