package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29362_E2E_AddCash_TransactionEnhancement extends BaseTest {
    ReportManager ReportManager;

    @Test
    public void verifyE2E_AddCash_TransactionEnhancement() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29362_verifyE2E_AddCash_TransactionEnhancement", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new HomePage(driver).verifyIconsDisplayed();
                   // .verifyAllProducts_InformationDisplayed_MoreOption();
          /*  new TopBar(driver).selectProductOption("saudimarket");

        
            new HomePage(driver).verifySaudiMarket_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("investmentfund");
            new HomePage(driver).verifyInvestment_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("international");
            new HomePage(driver).verify_International_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("alrajhimashorah");
            new HomePage(driver).verify_Robo_InformationDisplayed_MoreOption();
            new TopBar(driver).selectProductOption("saudimarket");
            new SaudiPortfolioPage(driver).clickOnPortfolio().verifySaudiMarketPortfolioDetails();
            new HomePage(driver).verifySaudiMarket_InformationDisplayed_MoreOption();*/

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29362_verifyE2E_AddCash_TransactionEnhancement", "Error on Android_ASA_29362_verifyE2E_AddCash_TransactionEnhancement" + e.getMessage());
            e.printStackTrace();
        }
    }
}
