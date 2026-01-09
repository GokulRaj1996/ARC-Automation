package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6016_Investment_InvestmentAmountValidation_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify  Investment Amount Validations (Through SuperApp side menu)")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_InvetementFund_InvestmentAmount_Validations", scriptname);
            new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver).click_InvestMyGoal().verify_AmountField();
                   // .verify_InvestAmountValidate();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Investment_Amount_Validation", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
