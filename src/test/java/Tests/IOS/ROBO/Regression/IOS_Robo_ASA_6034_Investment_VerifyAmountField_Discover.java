package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6034_Investment_VerifyAmountField_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify Invalid AmountFieldEditable (Through SuperApp side menu)")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvetementFund_AmountFieldEditable", scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new InvestMyGoal(driver).click_InvestMyGoal()
                            .verify_AmountField();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_AmountFieldEditable", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
