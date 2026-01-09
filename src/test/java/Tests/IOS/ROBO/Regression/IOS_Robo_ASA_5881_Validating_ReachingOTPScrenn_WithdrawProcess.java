package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.Home_SDK;
import Pages.ROBO.Regression.IOS.Withdrwal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_5881_Validating_ReachingOTPScrenn_WithdrawProcess extends BaseTest {
    @Test(description = "Validate the functionality Of With")
    public void Validating_Functionality_Withdraw_ActivatedRobo()
    {
        String scriptname=this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("Validating_Functionality_Withdraw_ActivatedRobo",scriptname);
            new Footer(driver)
                    .clickOnDiscover();
            ReportManager.clickGotit();
//            new Home_SDK(driver)
//                    .scrollToGotoMashorah();
            new Withdrwal(driver)
                    .clickWithdrwalCash()
                    .selectActivePortfolio()
                    .clickDollarSymbol()
                    .clickWithdraw_DollarSymbol()
                    .clickWithdraw_Completely()
                    .clickWithdraw_Reason();
            //TODO: OTP not received for robo09
                   // .clickContinue();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
                   } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify OTP functionality Withdraw", e.getMessage());
           e.printStackTrace();
        }
    }


}
