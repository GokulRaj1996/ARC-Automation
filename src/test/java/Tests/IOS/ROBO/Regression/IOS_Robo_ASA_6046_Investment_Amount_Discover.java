package Tests.IOS.ROBO.Regression;

import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.Superapp.SanityPages.ASA_17077_IB_Stocks_Discover_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6046_Investment_Amount_Discover extends BaseTest {
    @Test(description = "Validate the functionality of the OTP request when the app and mobile number are on the same device")
    public void verify_OTP_Functionality()
    {
        String scriptname=this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("functionality Investment",scriptname);
            //ReportManager.clickSkip();
            new ASA_17077_IB_Stocks_Discover_IOS(driver)
                    .clickDiscoverBtn();
            ReportManager.clickGotit();
            new Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(driver)
                    .click_InvestMyGoal()
                    .selctSourceAndTo("200");
            BaseTest.executionStatus = "Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Investment", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
