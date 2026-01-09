package Tests.Android.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.LiquidateHoldingsPage;
import Pages.Superapp.Android.PortfoliosPage;
import Pages.Superapp.SanityPages.ASA_16649_Verify_Liquidate_Portfolio;
import Pages.Superapp.IOS.SuperAppLogin;
import org.testng.annotations.Test;

import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16649_Verify_Liquidate_Portfolio extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;

    ASA_16649_Verify_Liquidate_Portfolio liquidateportfolio;


    @Test(priority = 1)
    public void VerifyLiquidatePortfolio() {
//		superapplogin = new SuperAppLogin(driver);
//		liquidateportfolio = new ASA_16649_Verify_Liquidate_Portfolio(driver);
    	ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Liquidate_Portfolio", scriptname);
            new HomePage(driver).clickOnSaudiPortfolio();
            new PortfoliosPage(driver).clickOnThreeDotsBtn()
                    .clickOnLiquidatePortfolio()
                    .clickOnSelectHoldings();
            new LiquidateHoldingsPage(driver).selectHoldings(JsonReaderutils.getValueByKey("Testdata","selectHolding"))
                    .editHoldingsValues(JsonReaderutils.getValueByKey("Testdata","selectHolding"))
                    .clickOnConfirmLiquidateBtn();
                   // .validateOnSuccessTxt();
            BaseTest.executionStatus="Success";
//            liquidateportfolio.Liquidate_Portfolio();
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Liquidate_Portfolio",
                    "Error on Verify_Liquidate_Portfolio: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}
