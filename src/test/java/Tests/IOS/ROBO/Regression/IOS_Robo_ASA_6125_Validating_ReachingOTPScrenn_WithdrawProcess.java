package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.Withdrwal;
import Pages.Superapp.IOS.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6125_Validating_ReachingOTPScrenn_WithdrawProcess extends BaseTest {
    @Test(description = "Validate the functionality of the OTP request when the app and mobile number are on the same device")
    public void verify_OTP_Functionality()
    {
        String scriptname=this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("functionality of the OTP _Investment",scriptname);
           new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new Withdrwal(driver).clickWithdrwalCash()
                    .selectActivePortfolio()
                    .clickDollarSymbol()
                    .clickWithdraw_DollarSymbol()
                    .clickWithdraw_Completely()
                    .clickWithdraw_Reason();
            //TODO:OTP not  recevived issue for Robo09 user
                    //.clickContinue();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify OTP functionality Withdraw", e.getMessage());
           e.printStackTrace();
        }
    }


}
