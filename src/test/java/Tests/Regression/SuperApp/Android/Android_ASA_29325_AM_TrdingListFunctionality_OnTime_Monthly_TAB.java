package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29325_AM_TrdingListFunctionality_OnTime_Monthly_TAB extends BaseTest {
InternationalTradePage InternationalTradePage;
ReportManager ReportManager;
    @Test
    public void verify_AM_TradingListFunctionality_OnTime_Monthly_TAB()
    {
        String scriptName=this.getClass().getSimpleName();
        try{
            InternationalTradePage=new InternationalTradePage(driver);
            ReportManager=new ReportManager(driver);
            ReportManager.CreateResultFile("Android_ASA_29325_AM_TradingFunctionality_OnTime_Monthly_TAB",scriptName);
            new TopBar(driver).checkAndDisableLiteMode().selectProductOption("investmentfund");
            new Footer(driver).clickOnMarkets();
            new InvestPortfolioPage(driver).clickFirstPortfolio()
                    .clickInvestBtn()
                    .enterAmount(10)
                    .selectInvestType("Month")
                    .selectDuration()
                    .clickPlaceOrderBtn()
                    .clickAcknoweledge()
                    .clickAcceptTerms()
                    .clickConfrimBtn();
            new CashTransfersPage(driver).enterOtp();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail","Android_ASA_29325_AM_TradingFunctionality_OnTime_Monthly_TAB","Error on Android_ASA_29325_AM_TradingFunctionality_OnTime_Monthly_TAB"+e.getMessage());
            e.printStackTrace();
        }
    }

    }
    
