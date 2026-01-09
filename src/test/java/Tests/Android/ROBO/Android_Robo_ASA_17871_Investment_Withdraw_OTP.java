package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.Withdrwal;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;

import Pages.ROBO.SanityPages.Robo_ASA_17871_Investment_Withdraw_OTP;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_17871_Investment_Withdraw_OTP extends BaseTest {
    @Test(description = "Validate the functionality of the OTP request when the app and mobile number are on the same device")
    public void verify_OTP_Functionality() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("functionality of the OTP _Investment", scriptname);
            new Footer(driver)
                    .clickOnDiscover();
            //new DiscoverPage(driver).clickOnProduct("Robo");
            new Withdrwal(driver)
                    .clickWithdrwalCash()
                    .selectActivePortfolio()
                    .clickDollarSymbol()
                    .clickWithdraw_DollarSymbol()
                    .clickWithdraw_Completely()
                    .clickWithdraw_Reason()
                    .backToHome_Withdraw();
            BaseTest.executionStatus="Success";
            //   .clickContinue();
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify OTP functionality Withdraw", e.getMessage());
            e.printStackTrace();
        }
    }


}
