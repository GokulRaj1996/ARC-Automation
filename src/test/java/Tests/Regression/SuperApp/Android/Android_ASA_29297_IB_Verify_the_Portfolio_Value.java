package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InternationalPortfolioPage;
import Pages.Superapp.Android.SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29297_IB_Verify_the_Portfolio_Value extends BaseTest {

    @Test(description = "Verify the Portfolio Value || IB")

    public void Verify_the_Portfolio_Value() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29297_IB_Verify_the_Portfolio_Value", scriptName);
            new HomePage(driver).selectProducts("All Products")
                    .clickOnInternationalTab()
                    .clickOnFirstInvestPortfolio();
            new InternationalPortfolioPage(driver).clickOnShowDetails()
                    .totalPortfolioCalculation();

            new SettingsPage(driver).clickOnLiteModeToggle();
            new HomePage(driver).clickOnInternationalTab();
            new InternationalPortfolioPage(driver).totalPortfolioCalculationTrader();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Portfolio Value in Trader Mode","Verify the Portfolio Value"+ e.getMessage());
            e.printStackTrace();
        }
    }
}
