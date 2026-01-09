package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.SanityPages.ASA_14994_MurabhaApplication;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17437_Murabha_Application extends BaseTest {

    ReportManager ReportManager;
    DiscoverPage discover;
    ASA_14994_MurabhaApplication MurabhaApplication;
    HomePage homePage;

    @Test(description = "IB|| Cash Transfer || To verify the functionality of cash transfer from portfolio to Account || Android")
    public void verifyShariahList() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager = new ReportManager(driver);
            MurabhaApplication = new ASA_14994_MurabhaApplication(driver);
            discover = new DiscoverPage(driver);
            homePage = new HomePage(driver);
            ReportManager.CreateResultFile("Android_ASA_17437_To_verify_functionality_cash_transfer_from_portfolio_Account", scriptname);
            new Footer(driver).clickOnDiscover();
            // discover.scrollAndClickOnApplyLocalFinanceBtn();
            discover.clickOnLocalBrokerageTab()
                    .clickOnApplyLocalFinanceBtn()
                    .brokerageContinue();
            // discover.brokerageApply();
            discover.platinumApply();
            MurabhaApplication.verifyMurabhaApplication();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
