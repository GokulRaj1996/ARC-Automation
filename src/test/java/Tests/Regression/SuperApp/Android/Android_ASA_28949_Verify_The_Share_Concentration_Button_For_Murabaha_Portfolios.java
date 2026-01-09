package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_28949_Verify_The_Share_Concentration_Button_For_Murabaha_Portfolios extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Verify_The_Share_Concentration_Button_For_Murabaha_Portfolios || Android")

    public void Share_Concentration_Button_For_Murabaha_Portfolios() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_28949_Verify_The_Share_Concentration_Button_For_Murabaha_Portfolios", scriptName);
            new HomePage(driver).selectProducts("Saudi")
                    .clickOnFirstInvestPortfolio();
            new SaudiPortfolioPage(driver).clickOnShowDetails()
                    .verifySharesConcentrationBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Enable_Unlimited_Investment_Amount","Enable_Unlimited_Investment_Amount"+ e.getMessage());


            e.printStackTrace();
        }
    }
}
