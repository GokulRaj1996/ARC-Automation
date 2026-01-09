package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17708_LB_Portrait_Landscape_View extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "ASA||17708||LB_Portrait_Landscape_View_Graphics", groups = {"Regression"})
    public void verify_LB_Graphics_Portrait_LandscapeView() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("To Verify_LB_Portrait_LandscapeView_1D_5D_1M_3M_6M-1Y", scriptname);
            new HomePage(driver)
                    .swipeDownToTASI()
                    .verify_View_Portrait_Landscape("1D")
                    .verify_View_Portrait_Landscape("5D")
                    .verify_View_Portrait_Landscape("1M")
                    .verify_View_Portrait_Landscape("3M")
                    .verify_View_Portrait_Landscape("6M")
                    .verify_View_Portrait_Landscape("1Y")
                    .clickCandleStick()
                    .clickExapnd()
                    .clickExapnded();
            BaseTest.executionStatus="Success";
              // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel("Android_ASA_28930_E2E_FlowForHistoricalPrice","Pass",scriptname);
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "To Verify_LB_Portrait_LandscapeView_1D_5D_1M_3M_6M-1Y", "Error On To Verify_LB_Portrait_LandscapeView_1D_5D_1M_3M_6M-1Y:/n" + e.getMessage());
            e.printStackTrace();
        }
    }


}
