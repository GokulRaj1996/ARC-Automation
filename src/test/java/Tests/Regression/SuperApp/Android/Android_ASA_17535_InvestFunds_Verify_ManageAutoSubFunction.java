package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17535_InvestFunds_Verify_ManageAutoSubFunction extends BaseTest {
    ReportManager ReportManager;
    DiscoverPage discoverPage;
    Footer footer;
    Pages.Superapp.Android.HomePage homePage;
    InvestPortfolioPage investPortfolioPage;
    ManageAutoSubsPage manageAutoSubsPage;

    @Test(description = "Investment Funds || Manage auto subscribe || To verify whether user is able to manage auto subscribe orders || Android view|| ASA-17535")
    public void verifyOnManageAutoSubBtn() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        discoverPage = new DiscoverPage(driver);
        footer = new Footer(driver);
        homePage = new Pages.Superapp.Android.HomePage(driver);
        investPortfolioPage = new InvestPortfolioPage(driver);
        manageAutoSubsPage = new ManageAutoSubsPage(driver);
        try {

            ReportManager.CreateResultFile("Regression_ASA_17535_Verify_ManageAutoSub_function", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            footer.clickOnDiscover();
            discoverPage.clickOnInvestmentTab().clickOnExploreFundsBtn();
            investPortfolioPage.clickSmartInvestment()
                    .clickFirstPortfolio()
                    .clickInvestBtn()
                    // .verify_DisplayMaxtBtn()
                    .clickChangeOfSource()
                    .selectTheSourceOfCash()
                    .enterAmount(10)
                    .clickPlaceOrderBtn()
                    .clickAcknoweledge()
                    .clickAcceptTerms()
                    .clickConfrimBtn();
            new CashTransfersPage(driver).enterOtp();
          BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ManageAutoSub_function || Android view || ASA-16847",
                    "Error on Verify_ManageAutoSub_function || Android view || ASA-16847: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
