    package Tests.IOS.SuperApp.Regression;

    import Pages.Superapp.IOS.*;
    import Report.ReportManager;
    import Tests.BaseTest;
    import org.testng.annotations.Test;

    public class IOS_ASA_17546_Portfolio_Preferences_Verify_portfolio_not_hide_if_having_holding extends BaseTest {

        @Test(description = "IOS_ASA_17546_Portfolio_Preferences_Verify_portfolio_not_hide_if_having_holding",groups = {"regression"})
        public void portfolioPreferences() {
            try {
                ReportManager.CreateResultFile("IOS_ASA_17546_Portfolio_Preferences_Verify_portfolio_not_hide_if_having_holding", this.getClass().getSimpleName());
                new TopBar(driver).clickOnProfileIcon();
                new Profile_SettingsPage(driver).clickOnPortfolioPreferences();
                new PortfolioPreferences(driver)
                        .clickOnSaudiMarket()
                        .clickOnDisableToggle(0)
                        .verifyOnErrorMessage();
                new TopBar(driver)
                        .clickOnBackBtn()
                        .clickOnBackBtn()
                        .clickOnBackBtn();
                new Footer(driver).clickOnHome();
                BaseTest.executionStatus = "Success";
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "IOS_ASA_17546_Portfolio_Preferences_Verify_portfolio_not_hide_if_having_holding",
                        "Error on IOS_ASA_17546_Portfolio_Preferences_Verify_portfolio_not_hide_if_having_holding: /n" + e.getMessage());
                e.printStackTrace();
            }

        }
    }
