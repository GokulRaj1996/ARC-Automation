package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17670_Fund_Out_from_AM_Portfolio_ARB_USD extends BaseTest {
    Report.ReportManager ReportManager;


    @Test(description = "AM || Cash transfer USD || Verify if user is able to do Fund Out from AM Portfolio to ARB USD || Android View")
    public void verifySaudiMarketFunctionality() {

        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17670_user_able_to_do_Fund_Out_from_AM_Portfolio", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
         /*   new HomePage(driver).clickOnInvestFundsTab()
                    .clickOnInvestPortfolio();
            new InvestPortfolioPage(driver).clickOnTransfer()
                    .clickOnARCaccount()
                    .enterAmount()
                    .clickOnTransferCash();*/
            new CashTransfersPage(driver).CF_Tranactions("PortFolioDashboard","InternalTransfer","AM","ARB Accounts","Account - (**9500) ﷼","0901","USD");
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "user_able_to_do_Fund_Out_from_AM_Portfolio", "user_able_to_do_Fund_Out_from_AM_Portfolio");
            //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", " functionality of Trade from Home screen", "functionality of Trade from Home screen is not working /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
