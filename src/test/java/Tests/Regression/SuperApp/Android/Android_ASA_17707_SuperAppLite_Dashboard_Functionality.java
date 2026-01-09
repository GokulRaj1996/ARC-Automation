package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Pages.Superapp.SanityPages.ASA_17595_SuperApp_LiteMode;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17707_SuperAppLite_Dashboard_Functionality extends BaseTest{
    ReportManager ReportManager;
    HomePage homepage;
    SettingsPage settingsPage;
    SaudiMarketPage saudiMarketPage;

    @Test(description = "To_verify_SuperAppLite_Dashboard_Functionality")
    public void superliteModeDashboard() {
        try {
            String scriptname = this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            homepage =new HomePage(driver);
            settingsPage = new SettingsPage(driver);
            ReportManager.CreateResultFile("To_verify_SuperAppLite_Dashboard_Functionality", scriptname);
            new HomePage(driver).verify_MyPortfolio();
            homepage.verifyLiveMarketTab();
            new HomePage(driver).verify_LiteLiveMarket();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
