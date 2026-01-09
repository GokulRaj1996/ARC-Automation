package Tests.Android.NewSanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.SanityPages.ASA_14994_MurabhaApplication;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17437_Murabha_Application extends BaseTest{

    ReportManager ReportManager;
    HomePage homepage;
    DiscoverPage discover;
    HomePage homePage;

    ASA_14994_MurabhaApplication MurabhaApplication;

    @Test(description = "IB|| Cash Transfer || To verify the functionality of cash transfer from portfolio to Account || Android")
    public void verifyShariahList() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager = new ReportManager(driver);
            MurabhaApplication =new ASA_14994_MurabhaApplication(driver);
            discover=new DiscoverPage(driver);
            homePage=new HomePage(driver);
            ReportManager.CreateResultFile("To_verify_functionality_cash_transfer_from_portfolio_Account", scriptname);
            homepage.clickOnDiscover();
            discover.scrollAndClickOnApplyLocalFinanceBtn();
            discover.brokerageContinue();
            discover.brokerageApply();
            discover.platinumApply();
            MurabhaApplication.verifyMurabhaApplication();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel("","","");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
