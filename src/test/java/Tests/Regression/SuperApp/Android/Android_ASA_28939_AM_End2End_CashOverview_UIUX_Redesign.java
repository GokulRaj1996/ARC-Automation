package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.CashManagementPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_28939_AM_End2End_CashOverview_UIUX_Redesign extends BaseTest {

    @Test(description = "SP 20 || ARCD-15317 || Cash Overview- UI/UX Redesign || To verify End to End Flow for cash overview [Android]")
    public void verifyEnd2EndCashOverview_UIUX_Redesign() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verifyEnd2EndCashOverview_UIUX_Redesign", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new HomePage(driver).clickOnTotalCash();
            new CashManagementPage(driver).verifyCashOverView_UIUX_Redesign_E2E();
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ErrorOnverifyEnd2EndCashOverview_UIUX_Redesign", e.getMessage());
        }
    }


}
