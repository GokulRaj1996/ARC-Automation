package Tests.Android.NewSanity;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17543_InvestFunds_AutoSubscribe extends BaseTest {
    ReportManager ReportManager;
    DiscoverPage discoverPage;
    Footer footer;
    HomePage homePage;
    InvestPortfolioPage investPortfolioPage;
    ManageAutoSubsPage manageAutoSubsPage;

    @Test(description = "Auto Subscribe -In Smart Invest || Verify if user is able to do successful subscription|| ASA-17543")
    public void verify_AutoSubscribe_SmartInvest() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        discoverPage = new DiscoverPage(driver);
        footer = new Footer(driver);
        homePage = new HomePage(driver);
        investPortfolioPage = new InvestPortfolioPage(driver);
        manageAutoSubsPage = new ManageAutoSubsPage(driver);
        try {

            ReportManager.CreateResultFile("Regression_ASA_17543_Verify_ManageAutoSub_function", scriptname);
            footer.clickOnDiscover();
            //discoverPage.clickOnInvestmentTab().clickOnExploreFundsBtn();
            investPortfolioPage
                    .clickFirstPortfolio()
                    .clickInvestBtn()
                    .verify_DisplayMaxtBtn()
                    .clickChangeOfSource()
                    .selectTheSourceOfCash()
                    .enterAmount(10)
                    .clickPlaceOrderBtn()
                    .clickAcknoweledge()
                    .clickAcceptTerms()
                    .clickConfrimBtn();
                    //TODO:Need to Enter Otp, Verify only for Landing the Otp Page
                 //  .verify_landing_OTP_Page();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ManageAutoSub_function || Android view || ASA-16847",
                    "Error on Verify_ManageAutoSub_function || Android view || ASA-17543: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
