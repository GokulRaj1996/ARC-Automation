package Tests.Android.Sanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.SanityPages.ASA_17030_MyTrading_CustomizeButton;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17030_Verify_DashBoard_CustomizeWidgets extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Dashboard || My Trading Area || To verify functionality of customize button - Android view || ASA-17030")
    public void verifyDashboardCustomize() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify functionality of customize button - Android view || ASA-17030", scriptname);
            new HomePage(driver).clickOnCustomizeBtn()
                    .click_MyTrading_CustomizeButton()
                    .verify_Catagories_Displayed()
                    .verify_Minus_Plus_Categories()
                    .verify_SaveButton()
                    .verify_ResetButton()
                    .verify_CancelButton();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify functionality of customize button - Android view || ASA-17030",
                    "Error on verify functionality of customize button - Android view || ASA-17030: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
