package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DividendPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17339_AM_VerifyDividentList extends BaseTest {


    @Test(description = "AM || Dividend List || Verify user is having the dividend || Android View")
    public void verifyDividentList() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17339_Verify_DividentList", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new HomePage(driver).clickOnDiscover()
            .clickOnInvestFundsTab()
                    .clickOnViewMoreBtn();
                    //.clickOnFirstInvestPortfolio();
            new InvestPortfolioPage(driver).clickOnDividendList();
                   // .clickOnDividentListLink();

           // new DividendPage(driver).verifyDividentList();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ErrorOnVerifyDividentList", e.getMessage());
        }
    }

}
