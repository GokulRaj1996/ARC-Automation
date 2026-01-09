package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradersModePage_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29378_Traders_E2EFlowOfPortfolio extends BaseTest {

    @Test(description = "SP27 || ARCD-42102 ||Traders Mode|| Verify end to end flow for the Portfolio details including all investment screen in Trader Mode")

    public void verify_TradersMode_E2EFlowOfPortfolio() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29378_verify_TradersMode_E2EFlowOfPortfolio", scriptName);
            new TopBar(driver).checkAndEnableLiteMode();
            new Footer(driver).clickOnPorfolios_TradersMode();
               new TopBar(driver) .selectProductTraderOption("saudi market")
                       .selectProductTraderOption("saudi market")
                       .selectProductTraderOption("investment fund")
                       .selectProductTraderOption("international")
                       .selectProductTraderOption("al rajhi mashorah");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_ASA_29378_verify_TradersMode_E2EFlowOfPortfolio", e.getMessage());
            e.printStackTrace();
        }
    }
}
