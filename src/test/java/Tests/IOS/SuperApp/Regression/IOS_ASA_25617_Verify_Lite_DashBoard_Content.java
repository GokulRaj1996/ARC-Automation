    package Tests.IOS.SuperApp.Regression;

    import Pages.Superapp.IOS.*;
    import Report.ReportManager;
    import Tests.BaseTest;
    import org.testng.annotations.Test;

    public class IOS_ASA_25617_Verify_Lite_DashBoard_Content extends BaseTest {

        @Test(description = "IOS_ASA_25617_Verify_Lite_DashBoard_Content",groups = {"regression"})
        public void verifyDashboardSearch() {
            String scriptName = this.getClass().getSimpleName();
            try {
                ReportManager.CreateResultFile("IOS_ASA_25617_Verify_Lite_DashBoard_Content", scriptName);
                new TopBar(driver).clickOnProfileIcon();
                new Profile_SettingsPage(driver).enableLiteMode();
                new HomePage(driver).verifyOnTotalBalance()
                        .verifyOnMarketValue();
                BaseTest.executionStatus = "Success";
                new TopBar(driver).clickOnProfileIcon();
                new Profile_SettingsPage(driver).disableLiteMode();
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "IOS_ASA_25617_Verify_Lite_DashBoard_Content",
                        "Error on IOS_ASA_25617_Verify_Lite_DashBoard_Content" + e.getMessage());
                e.printStackTrace();
            }

        }
    }
