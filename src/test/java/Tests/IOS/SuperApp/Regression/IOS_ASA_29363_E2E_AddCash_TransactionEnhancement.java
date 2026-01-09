package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29363_E2E_AddCash_TransactionEnhancement extends BaseTest {

    ReportManager ReportManager;

    @Test
    public void verifyE2E_AddCash_TransactionEnhancement() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29363_verifyE2E_AddCash_TransactionEnhancement", scriptName);
            new TopBar(driver).checkAndDisableLiteMode().selectProductOption("all products");
            new HomePage(driver).verifyIconsDisplayed()
                    .verifyAllProducts_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("saudi market");
            new HomePage(driver).verifySaudiMarket_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("investment fund");
            new HomePage(driver).verifyInvestment_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("international");
            new HomePage(driver).verify_International_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("al rajhi mashorah");
            new HomePage(driver).verify_Robo_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("saudi market");
            new SaudiPortfolioPage(driver).clickOnPortfolio().verifySaudiMarketPortfolioDetails();
            new HomePage(driver).verifySaudiMarketPortfolio_InformationDisplayed_MoreOption();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29082_InternationalBrokerageEndtoEnd",
                    "Error on IOS_ASA_29082_InternationalBrokerageEndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
