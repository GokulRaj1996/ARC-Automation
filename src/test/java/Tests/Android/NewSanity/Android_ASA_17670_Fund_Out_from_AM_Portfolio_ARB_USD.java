package Tests.Android.NewSanity;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17670_Fund_Out_from_AM_Portfolio_ARB_USD extends BaseTest {
    Report.ReportManager ReportManager;
    MarketsPage marketsPage;
    TradePadSaudiPage tradepadsaudhi;
    Footer footer;
    HomePage homePage;
    InvestPortfolioPage investPort;


    @Test(description = "AM || Cash transfer USD || Verify if user is able to do Fund Out from AM Portfolio to ARB USD || Android View")
    public void verifySaudiMarketFunctionality() {

        marketsPage = new MarketsPage(driver);
        tradepadsaudhi = new TradePadSaudiPage(driver);
        investPort=new InvestPortfolioPage(driver);
        footer = new Footer(driver);
        homePage=new HomePage(driver);
        ReportManager=new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("user_able_to_do_Fund_Out_from_AM_Portfolio", scriptname);
          /* //homePage.clickOnMarkets();
           // homePage.clickSkip();
            homePage.clickOnInvestFundsTab();
            homePage.clickOnInvestPortfolio();
            investPort.clickOnTransfer();
            investPort.clickOnARCaccount();
            investPort.enterAmount();
            investPort.clickOnTransferCash();*/
            new CashTransfersPage(driver).CF_Tranactions("PortFolioDashboard","InternalTransfer","AM","ARB","Account - (**9500) ﷼","0901","USD");
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "user_able_to_do_Fund_Out_from_AM_Portfolio", "user_able_to_do_Fund_Out_from_AM_Portfolio");
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();



        } catch (Exception e) {
            ReportManager.LogResult("micFail"," functionality of Trade from Home screen","functionality of Trade from Home screen is not working /n"+e.getMessage());
            e.printStackTrace();
        }
    }
}
