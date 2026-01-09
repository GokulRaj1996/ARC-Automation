package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SaudiMarketPage;
import Pages.Superapp.Android.SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17707_SuperAppLite_Dashboard_Functionality extends BaseTest{
    ReportManager ReportManager;
    HomePage homepage;

    SettingsPage settingsPage;

    SaudiMarketPage saudiMarketPage;

    @Test(description = "IB|| Cash Transfer || To verify the functionality of cash transfer from portfolio to Account || Android")
    public void verifyStockDetails() {
        try {
            ReportManager = new ReportManager(driver);
            homepage =new HomePage(driver);
            settingsPage = new SettingsPage(driver);
            //Thread.sleep(5000);
            settingsPage.clickOnProfileBtn();
            ReportManager.clickGotit();
            settingsPage.clickOnLiteModeToggle();
            homepage.clickOnTotalCashTab();
            homepage.clickOnTotalBalanceTab();
            homepage.verifyLiveMarket_lite_Mode();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            //writeDatainExcel("","","");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
