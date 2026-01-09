package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29135_TradersMode_AM_Buy_Sell extends BaseTest {
    ReportManager ReportManager;
    DiscoverPage discoverPage;
    Footer footer;
    Pages.Superapp.Android.HomePage homePage;
    InvestPortfolioPage investPortfolioPage;
    ManageAutoSubsPage manageAutoSubsPage;

    @Test(description = "Traders Mode: Buy or Sell Page- Saudi Market || Check all screens are matching with Figma when user place AM ordersE2E")
    public void TradersMode_AM_Buy_Sell_Order() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        discoverPage = new DiscoverPage(driver);
        footer = new Footer(driver);
        homePage = new Pages.Superapp.Android.HomePage(driver);
        investPortfolioPage = new InvestPortfolioPage(driver);
        manageAutoSubsPage = new ManageAutoSubsPage(driver);
        try {

            ReportManager.CreateResultFile("Regression_Android_ASA_29135_TradersMode_AM_Buy_Sell_Order", scriptname);
           new TopBar(driver).checkAndEnableLiteMode()
                   .selectProductTraderOption("investment fund")
                   .clickOnTradeBtn();
            new TradersModePage_SP24(driver)
                    .clickOnFundCard();
            investPortfolioPage
                  //  .clickInvestBtn()
                    .clickChangeOfSource()
                    .selectTheSourceOfCash()
                    .enterAmount(10)
                    .clickPlaceOrderBtn()
                    .clickAcknoweledge()
                    .clickAcceptTerms()
                    .clickConfrimBtn();
            new CashTransfersPage(driver).enterOtp();
            investPortfolioPage.verifyOnSuccessMsg();
            BaseTest.executionStatus = "Suceess";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "TradersMode_AM_Buy_Sell_Order",
                    "TradersMode_AM_Buy_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
