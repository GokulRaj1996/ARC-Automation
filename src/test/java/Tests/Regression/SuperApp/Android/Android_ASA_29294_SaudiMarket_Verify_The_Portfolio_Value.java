package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29294_SaudiMarket_Verify_The_Portfolio_Value extends BaseTest {

    @Test(description = "Verify the Portfolio Value || SaudiMarket")

    public void Verify_the_Portfolio_Value() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29294_SaudiMarket_Verify_The_Portfolio_Value", scriptName);
            new HomePage(driver).selectProducts("All Products")
                         .clickOnSaudiPortfolio();

            new SaudiPortfolioPage(driver).clickOnShowDetails()
                    .totalPortfolioCalculation();

            new SettingsPage(driver).clickOnLiteModeToggle();
            new HomePage(driver).selectProducts("Saudi");
            new Footer(driver).clickOnPorfolios_TradersMode();

            new SaudiPortfolioPage(driver).totalPortfolioCalculationTrader();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Portfolio Value","Verify the Portfolio Value"+ e.getMessage());


            e.printStackTrace();
        }
    }
}
