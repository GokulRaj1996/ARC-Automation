package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_5999_Investment_InvalidAmountValidation_SDK extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify Invalid Investment Amount Validations (Through SuperApp side menu)")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvetementFund_InvalidAmount_Validations", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            //TODO:Need to validate Keyboard disply only for integer
            //  .verifyLessthan((JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD")), (JsonReaderutils.getValueByKey("RoboTestData", "GreaterThanMinimumAmount_USD")))
               //Android_Robo_ASA_5999_Investment_InvalidAmountValidation_SDK     .verifyMinimumAndMaximumAmount();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Invalid_Investment_Amount\" Validations", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
