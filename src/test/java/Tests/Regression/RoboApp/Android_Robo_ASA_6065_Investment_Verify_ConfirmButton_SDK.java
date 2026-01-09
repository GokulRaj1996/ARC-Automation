package Tests.Regression.RoboApp;


import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6065_Investment_Verify_ConfirmButton_SDK extends BaseTest {

    @Test(description = "Reegression||ASA-16063||Confirm_Investment_Details_USD_SideMenu")
    public void Verify_Confirm_Investment_Details() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Confirm_Investment_Details_USD_SideMenu", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            new InvestMyGoal(driver).click_achievingFunds()
                    .selctSourceAndTo_USD_SDK("200")
                    .clickTransfer()
                    .click_Confirm();
            //TODO:OTP Issue
                    //.verify_OTPPageDisplay();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Confirm_Investment_Details_USD_SideMenu:/n", e.getMessage());
        e.printStackTrace();
        }
    }
}
