package Tests.IOS.ROBO.Regression;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6039_Investment_MaximumAmountValidation_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify \"Maximum amount validation (Through SuperApp side menu)")
    public void verify_Validate_Investment_MaximumAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Validation_InvestmentFund_MaximumAMount", scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new InvestMyGoal(driver).click_InvestMyGoal()
                  // .verify_LessthanMaxAmount(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMaximumAmount"))
                  // .verify_EqualToMaximum(JsonReaderutils.getValueByKey("RoboTestData", "MaximumAmount_USD"))
                    .verify_GreaterThanMaximum(JsonReaderutils.getValueByKey("RoboTestData", "GreaterThanMaximumAmount_USD"));
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Verify_Validation_InvestmentFund_MaximumAMount", e.getMessage());
        e.printStackTrace();
        }
    }


}
