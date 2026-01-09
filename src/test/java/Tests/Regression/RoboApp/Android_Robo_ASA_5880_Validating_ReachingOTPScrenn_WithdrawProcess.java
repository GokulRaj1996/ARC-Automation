package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Withdrwal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_5880_Validating_ReachingOTPScrenn_WithdrawProcess extends BaseTest {
    @Test(description = "Validate the functionality Of With")
    public void Validating_Functionality_Withdraw_ActivatedRobo() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validating_Functionality_Withdraw_ActivatedRobo", scriptname);
            new Footer(driver).clickOnDiscover();
            new Withdrwal(driver).clickWithdrwalCash()
                    .selectActivePortfolio()
                    .clickDollarSymbol()
                    .clickWithdraw_DollarSymbol()
                    .clickWithdraw_Completely()
                    .clickWithdraw_Reason()
                    .backToHome_Withdraw();
            //TODO: OTP not received for robo09
            // .clickContinue();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify OTP functionality Withdraw", e.getMessage());
            e.printStackTrace();
        }
    }


}
