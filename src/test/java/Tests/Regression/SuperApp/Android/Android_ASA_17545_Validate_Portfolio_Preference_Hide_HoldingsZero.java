package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_16402_Save_Prefered_Portfolio;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17545_Validate_Portfolio_Preference_Hide_HoldingsZero extends BaseTest {
    SuperAppLogin superapplogin;
    ASA_16402_Save_Prefered_Portfolio save_prefered_portfolio;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void user_Settings_saves_prefered_portfolio() {

        superapplogin = new SuperAppLogin(driver);
        save_prefered_portfolio = new ASA_16402_Save_Prefered_Portfolio(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Regression_Android_ASA_17545_Validate_Setings_PrerferedPortfolio_Hide_HoldingZero", scriptname);
            //save_prefered_portfolio.validatingPortfolio_notGettingHide();
                 //  .validateErrorMessage("Kindly note that only portfolios with zero balance can be hidden");
           new HomePage(driver).click_avatar_profile();
           new SettingsPage(driver).clickOnPortfolioPreference().verifyOnPortfolio_Preference();
            BaseTest.executionStatus="Success";
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate_Portfolio_Preference_Hide_HoldingsZero",
                    "Error onValidate_Portfolio_Preference_Hide_HoldingsZero: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

