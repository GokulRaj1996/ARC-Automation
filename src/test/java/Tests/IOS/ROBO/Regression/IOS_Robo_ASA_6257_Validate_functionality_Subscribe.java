package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.Superapp.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import Pages.Superapp.IOS.LoginPage;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6257_Validate_functionality_Subscribe extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify \"Maximum amount validation (Through SuperApp side menu)")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvetementFund_MaximumAMount", scriptname);
            new LoginPage(driver)
                    .allowAlert()
                    .switchToSIT()
                    .switchToEnglish()
                    .enterUsername("Testauto56")
                    .enterPassword("Target@123")
                    .clickLogin();
            new Home_SDK(driver).clickExploreNow();
          /*  new HomePage(driver).clickOnAIRajhiMashorah()
                    .clickOnSubscribe();
            new Home_SDK(driver).verify_RoboSDKPage();
            BaseTest.executionStatus="Success";*/
            ReportManager.navigatetoHomeIOS();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_InvetementFund_MaximumAMount", e.getMessage());
            e.printStackTrace();
        }
    }


}
