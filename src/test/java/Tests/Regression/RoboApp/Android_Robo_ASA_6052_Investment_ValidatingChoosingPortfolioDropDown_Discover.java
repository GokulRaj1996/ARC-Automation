package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6052_Investment_ValidatingChoosingPortfolioDropDown_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To ValidatingChoosingPortfolioDropDown(Side Menu)")
    public void verify_Validate_Investment_ValidatingChoosingPortfolioDropDown() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Invetement_ValidatingChoosingPortfolioDropDown_Discover", scriptname);
            new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver).click_InvestMyGoal()
                            .validatingChoosingToPortfolio_DropDown();
                     ReportManager.TestCaseExecutiveSummary();
                     BaseTest.executionStatus="Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Invetement_ValidatingChoosingPortfolioDropDown", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
