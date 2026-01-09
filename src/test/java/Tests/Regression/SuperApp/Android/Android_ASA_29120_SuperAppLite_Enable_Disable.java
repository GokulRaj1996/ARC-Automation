package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29120_SuperAppLite_Enable_Disable extends BaseTest{
    ReportManager ReportManager;
    HomePage homepage;
    SettingsPage settingsPage;
    SaudiMarketPage saudiMarketPage;

    @Test(description = "Android_ASA_29120_SuperAppLite_Enable_Disable")
    public void superliteModeDashboard() {
        try {
            String scriptName=this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            homepage =new HomePage(driver);
            settingsPage = new SettingsPage(driver);
            //Thread.sleep(5000);

            Report.ReportManager.CreateResultFile("Android_ASA_29120_SuperAppLiteMode_Enable_Disable",scriptName);
            settingsPage.clickOnProfileBtn();

            settingsPage.clickOnLiteModeToggle();
            settingsPage.clickOnProfileBtn();

            settingsPage.clickOnLiteModeToggle();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Android_ASA_29120_SuperAppLite_Enable_Disable", "Error on Android_ASA_29120_SuperAppLite_Enable_Disable: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
