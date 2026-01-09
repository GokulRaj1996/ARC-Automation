package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29084_VerifyUserSelectPortfolioFromDropdown extends BaseTest {

    @Test(description = "IOS_ASA_29039_CF_InternalTransfer_IBToCF", groups = {"regression"})
    public void CF_InternalTransfer_IBToCF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29084_VerifyUserSelectPortfolioFromDropdown", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProductsDM().checkAndSelectProduct("all products");
            new PortfoliosPage(driver).clickOnSaudiMarketCard();
            new CrowdFundPage(driver).verifysaudiPortfolioPage();
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new TopBar(driver).clickOnProductsDM().checkAndSelectProduct("Investment Fund");
            new PortfoliosPage(driver).clickOnInvestFundPortfolioCard();
            new CrowdFundPage(driver).verifyInvestmentFundPortfolioPage();
            ReportManager.closeSurvey();
             BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29084_VerifyUserSelectPortfolioFromDropdown",
                    "Error on IOS_ASA_29084_VerifyUserSelectPortfolioFromDropdown: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
