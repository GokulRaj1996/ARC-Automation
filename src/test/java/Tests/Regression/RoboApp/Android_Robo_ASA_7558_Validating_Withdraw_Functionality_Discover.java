package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Withdrwal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_7558_Validating_Withdraw_Functionality_Discover extends BaseTest {
    @Test(description = "verify_Validating_WithDraw_Functionality")
    public void verify_Validating_WithDraw_Functionality()
    {
        String scriptname=this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("verify_Validating_WithDraw_Functionality",scriptname);
           new Footer(driver).clickOnDiscover();
            new Withdrwal(driver).clickWithdrwalCash()
                    .selectActivePortfolio()
                    .clickDollarSymbol()
                    .clickWithdraw_DollarSymbol()
                    .clickWithdraw_Completely()
                    .clickWithdraw_Reason();
            //TODO:OTP
                  //  .clickContinue();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail","verify_Validating_WithDraw_Functionality", e.getMessage());
           e.printStackTrace();
        }
    }


}
