package Tests.IOS.ROBO.Regression;

import Pages.ROBO.Regression.IOS.GoToMashorah_Portfolio;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;


public class IOS_Robo_ASA_16151_Edit_RiskPortfolio extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;


    @Test(priority = 1)
    public void verify_Edit_RiskPortfolio() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Edit_RiskPortfolio", scriptname);
            new Footer(driver)
                    .clickOnDiscover();
            ReportManager.clickGotit();
            new GoToMashorah_Portfolio(driver)
                    .clickOnGotoMashorah();
            new GoToMashorah_Portfolio(driver)
                    .click_portFolio(170,590)
                    .click_EditPortfolio_IOS(115,148);
            Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Edit_RiskPortfolio",
                    "Error on verify_Edit_RiskPortfolio: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
