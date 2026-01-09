package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.AlertPage;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.Superapp.SanityPages.ASA_17576_Functionality_ActiveAlert;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17216_Functionality_ActiveAlert extends BaseTest {
    ReportManager ReportManager;
    AlertPage alertPage;
    Footer footer;
    DiscoverPage discoverPage;
    ASA_17576_Functionality_ActiveAlert functionalityActiveAlert;

    @Test(description = "ASA-17216|Saudi Market_To verify functionality of Active Alert")
    public void verify_Functionality_ActiveAlerts() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        alertPage = new AlertPage(driver);
        footer = new Footer(driver);
        discoverPage = new DiscoverPage(driver);
        try {
            ReportManager.CreateResultFile("Regression_ASA_17216_Functionality_ActiveAlert", scriptname);
            new ASA_17101_functionalityOfDiscoverTab(driver)
                    .Click_DiscoverTab();
            new ASA_17576_Functionality_ActiveAlert(driver)
                    .verify_ClickStockAlerts()
                    .create_NewAlert(2)
                    .verify_DefaultActiveTabSelected()
                    .verify_Display_ActiveButtons()
                    .verify_TradePageDisplay();
            new TopBar(driver).clickOnBackBtn();
            new ASA_17576_Functionality_ActiveAlert(driver)
                    .verify_EditPageFunctionality()
                    .verify_DeletePageFunctionality();
            BaseTest.executionStatus="Success";
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "saudi Market_To verify functionality of Active Alert",
                    "Error on Saudi Market_To verify functionality of Active Alert: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
