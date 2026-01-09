package Tests.Regression.RoboApp;


import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6063_Confirm_Investment_Details_USD_SideMenu extends BaseTest {

    @Test(description = "Reegression||ASA-16063||Confirm_Investment_Details_USD_SideMenu")
    public void Verify_Confirm_Investment_Details() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify Confirm_Investment_Details_USD_SideMenu", scriptname);
           new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .selctSourceAndTo_USD("200")
                    .clickTransfer()
                    .verify_ConfirmationDetails_USD()
                    .click_Cancel();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Confirm_Investment_Details_USD_SideMenu:/n", e.getMessage());
        e.printStackTrace();
        }
    }
}
