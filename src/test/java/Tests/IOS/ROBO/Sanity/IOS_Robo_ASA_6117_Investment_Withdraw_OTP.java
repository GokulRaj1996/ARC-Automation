package Tests.IOS.ROBO.Sanity;

import Pages.Superapp.SanityPages.ASA_17077_IB_Stocks_Discover_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_6117_Investment_Withdraw_OTP_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6117_Investment_Withdraw_OTP extends BaseTest {
    @Test(description = "ASA-6117||Validate the functionality of the OTP request when the app and mobile number are on the same device")
    public void verify_OTP_Functionality()
    {
        String scriptname=this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("functionality of the OTP _Investment",scriptname);
            Report.ReportManager.clickSkip();
            new ASA_17077_IB_Stocks_Discover_IOS(driver)
                    .clickDiscoverBtn()
                    .clickGotItBtn();
            new Robo_ASA_6117_Investment_Withdraw_OTP_IOS(driver)
                    .clickWithdrwalCash()
                    .selectActivePortfolio()
                    .clickDollarSymbol()
                    .clickWithdraw_DollarSymbol()
                    .clickWithdraw_Completely()
                    .clickWithdraw_Reason()
                    .clickContinue();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify OTP functionality Withdraw", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
