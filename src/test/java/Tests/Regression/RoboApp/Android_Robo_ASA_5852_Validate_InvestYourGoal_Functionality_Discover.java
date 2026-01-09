package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_5852_Validate_InvestYourGoal_Functionality_Discover extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "verify_Validate_InvestInYourGoal_Functionality_Discover")
    public void verify_Validate_InvestInYourGoal_Functionality_Discover() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("verify_Validate_InvestInYourGoal_Functionality_Discover", scriptName);
            new Footer(driver).clickOnDiscover();
            new Home_SDK(driver).verify_UIDesign_Activated_RoboCustomer_Discover();
            new InvestMyGoal(driver).click_InvestMyGoal()
                            .backToHome_Invest();
            BaseTest.executionStatus="Success";
           ReportManager.TestCaseExecutiveSummary();
            Report.ReportManager.navigatetoHome();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "verify_Validate_InvestInYourGoal_Functionality_Discover", "Error on Verify_UIDesign_SideMenu_RegisteredRoboCustomer" + e.getMessage());
            e.printStackTrace();
        }

    }
}
