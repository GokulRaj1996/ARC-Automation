package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17494_LB_Share_Portfolio_Details extends BaseTest{

    ReportManager ReportManager;
    HomePage homepage;

    SaudiPortfolioPage saudiPortfolioPage;

    @Test(description = "LB || Portfolios || Verify that user can Share Portfolio Details || Android")
    public void verifySharePortfolioDetails() {
        try {
            String scriptName=this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            saudiPortfolioPage =new SaudiPortfolioPage(driver);
            Report.ReportManager.CreateResultFile("Verify_that_user_can_Share_Portfolio_Details",scriptName);
            new Footer(driver).clickOnDiscover();
             new DiscoverPage(driver).click_SM_Portfolio();
            saudiPortfolioPage.SM_selectPortfolio();
            saudiPortfolioPage.clcikthreeDotbutton();
            saudiPortfolioPage.clickOnSharePortfolioDetails();
            saudiPortfolioPage.clickOnExcelFile();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }



}
