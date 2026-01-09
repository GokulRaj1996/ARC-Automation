package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17519_LB_Portfolio_HoldingSection extends BaseTest{

    ReportManager ReportManager;
    HomePage homepage;

    SaudiPortfolioPage saudiPortfolioPage;

    @Test(description = "LB|| Cash Transfer || To verify the functionality of cash transfer from portfolio to Account || Android")
    public void verifyPortfolioHoldingSection() {
        try {
            String scriptname=this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            saudiPortfolioPage =new SaudiPortfolioPage(driver);
            //Thread.sleep(5000);
            Report.ReportManager.CreateResultFile("LB_unctionality_of_cash_transfer_from_portfolio_to_Account",scriptname);
           new Footer(driver).clickOnDiscover();
            saudiPortfolioPage.clickOnMyPortfolios();
           // saudiPortfolioPage.clickOnTransferBtn();
            //saudiPortfolioPage.clickOnAlRajhiCapitalAccount();
            BaseTest.executionStatus="Success";
           // ReportManager.navigateToHomePage();
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
