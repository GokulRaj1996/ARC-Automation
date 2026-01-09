package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.Android.RealMoneyPortfolioPage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_7553_Validating_RealMoney_More_Functionality_Discover extends BaseTest {
    @Test(description = "verify_Validating_More_Functionality")
    public void Validating_RealMoney_Invest_Withdraw_Functionality_Discover() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validating_RealMoney_Invest_More_Functionality_Discover", scriptname);
            new Footer(driver).clickOnDiscover();
            new GoToMashorah_Portfolio(driver)
                    .clickOnGotoMashorah()
                    .selectActivePortfolio();
            new RealMoneyPortfolioPage(driver)
                    .clickOnMore()
                    .clickOnEditProfile()
                    .clickOnNameOrPhoto()
                    .clickCrossIcon()
                    .clickOnRiskProfile()
                    .clickCrossIcon()
                    .clickOnReassessCompletely();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validating_RealMoney_Invest_More_Functionality_Discover", e.getMessage());
            e.printStackTrace();
        }
    }


}
