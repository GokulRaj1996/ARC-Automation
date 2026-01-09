package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Pages.Superapp.Android.SuperAppLogin;
import Pages.Superapp.Android.TradePadValidity;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17516_LB_Rename_Portfolio_SpecialCharacter extends BaseTest {
    ReportManager ReportManager;
    HomePage homepage;

    SaudiPortfolioPage saudiPortfolioPage;

    @Test(description = "LB || Portfolios || Rename portfolio with special character || Android")
    public void verifyRenamePortfolio() {
        try {
            String scriptName=this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            saudiPortfolioPage =new SaudiPortfolioPage(driver);
            Report.ReportManager.CreateResultFile("Rename_portfolioWithSpecialCharacter",scriptName);
            saudiPortfolioPage.clickOnSaudiMarketTab();
            saudiPortfolioPage.clickOnPortfolio();
            ReportManager.clickSkip();
            saudiPortfolioPage.clickOnThreeDotBtn();
            saudiPortfolioPage.clickOnRenamePortfolio();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
                   } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
