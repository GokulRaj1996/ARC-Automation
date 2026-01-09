package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.Superapp.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6276_Validate_functionality_Subscribe extends BaseTest {
    @Test(description = " ToVerify_SubscribeButton_NonRoboCustomer")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("ToVerify_SubscribeButton_NonRoboCustomer", scriptname);
            new HomePage(driver).clickOnAIRajhiMashorah()
                    .clickOnSubscribe();
            new Home_SDK(driver).verify_RoboSDKPage();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ToVerify_SubscribeButton_NonRoboCustomer", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
