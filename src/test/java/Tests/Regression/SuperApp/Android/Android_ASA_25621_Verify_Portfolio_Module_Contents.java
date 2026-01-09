package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.SanityPages.ASA_17595_SuperApp_LiteMode;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25621_Verify_Portfolio_Module_Contents extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;
    @Test(description = "SP 19 || Enhancement on Lite App || Verify the \"Portfolio\" Module Contents || Android View")
    public void Verify_Portfolio_Module_Contents() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager=new ReportManager(driver);
        homepage=new HomePage(driver);
        try {
            ReportManager.CreateResultFile("SuperApp_Lite_ModeVerify_Portfolio_Module_Contents", scriptname);
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            ReportManager.clickGotit();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .verifyLiteModeDisabled();
           // homepage.verify_MyPortfolio();
            //ReportManager.navigatetoHome();
           // homepage.xyCoordinates1();
             homepage.verifyLiveMarket_lite_Mode();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            ReportManager.clickGotit();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .verifyLiteModeDisabled();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "SuperApp_Lite_ModeVerify_Portfolio_Module_Contents", "SuperApp_Lite_ModeVerify_Portfolio_Module_Contents");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "SuperApp Lite: Enable or Disable from Setting_To verify user is able to view Enable or Disable toggle button",
                    "Error on SuperApp Lite: Enable or Disable from Setting_To verify user is able to view Enable or Disable toggle button: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
