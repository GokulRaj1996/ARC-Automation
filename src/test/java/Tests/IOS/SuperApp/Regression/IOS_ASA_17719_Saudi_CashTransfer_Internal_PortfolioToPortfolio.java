package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class IOS_ASA_17719_Saudi_CashTransfer_Internal_PortfolioToPortfolio extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Saudi Market || Cash Transfer || InternalTransfer")
    public void InternalTransfer() throws MessagingException, InterruptedException {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17719_Saudi_CashTransfer_Internal_PortfolioToPortfolio", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnSaudiMarketTab().clickOnSaudiMarketCard();
            new SaudiPortfolioPage(driver).clickOnTransferBtn()
                    .selectSaudiPortfolio(0);
            new CashTransfersPage(driver).enterCashAmount("1")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                            .validateOnSuccessTxt("successfully");
            ReportManager.closeSurvey();
            new CashTransfersPage(driver).clickOnPortfolioDetails();
            ReportManager.clickNotNow();
            BaseTest.executionStatus="Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Internal_Cash_Transfer", "Error on Internal_Cash_Transfer: /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
