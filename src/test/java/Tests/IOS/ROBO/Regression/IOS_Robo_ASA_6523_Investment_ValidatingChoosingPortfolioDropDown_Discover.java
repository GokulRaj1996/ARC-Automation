package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.IOS.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6523_Investment_ValidatingChoosingPortfolioDropDown_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To ValidatingChoosingPortfolioDropDown(Side Menu)")
    public void verify_Validate_Investment_ValidatingChoosingPortfolioDropDown() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Invetement_ValidatingChoosingPortfolioDropDown", scriptname);
            new Footer(driver)
                    .clickOnDiscover();
            ReportManager.clickGotit();
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .validatingChoosingToPortfolio_DropDown();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Invetement_ValidatingChoosingPortfolioDropDown", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
