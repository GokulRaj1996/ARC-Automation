package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LiquidateHoldingsPage;
import Pages.Superapp.Android.PortfoliosPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_16649_Verify_Liquidate_Portfolio;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17522_Verify_Liquidate_Portfolio extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;

    ASA_16649_Verify_Liquidate_Portfolio liquidateportfolio;


    @Test()
    public void VerifyLiquidatePortfolio() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17522_Verify_Liquidate_Portfolio", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new HomePage(driver).clickOnSaudiPortfolio();
            new PortfoliosPage(driver).clickOnThreeDotsBtn()
                    .clickOnLiquidatePortfolio()
                    .clickOnSelectHoldings();
            new LiquidateHoldingsPage(driver).selectHoldings("1")
                    .editHoldingsValues_MarketPrice("0")
                    .clickOnConfirmLiquidateBtn();
                  //  .validateOnSuccessTxt();
            BaseTest.executionStatus="Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Liquidate_Portfolio",
                    "Error on Verify_Liquidate_Portfolio: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}
