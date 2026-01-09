package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.ROBO.Regression.Android.RealMoneyPortfolioPage;
import Pages.ROBO.Regression.Android.Withdrwal;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_7554_Validating_RealMoney_Invest_Withdraw_Functionality_Discover extends BaseTest {
    @Test(description = "verify_Validating_WithDraw_Functionality")
    public void Validating_RealMoney_Invest_Withdraw_Functionality_Discover() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validating_RealMoney_Invest_Withdraw_Functionality_Discover", scriptname);
            new Footer(driver).clickOnDiscover();
            new GoToMashorah_Portfolio(driver)
                    .clickOnGotoMashorah()
                    .selectActivePortfolio();
            new RealMoneyPortfolioPage(driver)
                    .clickDollarSymbol()
                    .clickInvest_DollarSymbol();
            new TopBar(driver).clickOnBackBtn();
            new InvestMyGoal(driver).clickOk();
            new RealMoneyPortfolioPage(driver)
                    .clickDollarSymbol()
                    .clickWithdraw_DollarSymbol();
            new Withdrwal(driver).clickWithdraw_Completely()
                    .clickContinueBtn();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validating_RealMoney_Invest_Withdraw_Functionality_Discover", e.getMessage());
            e.printStackTrace();
        }
    }


}
