package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.InternalTransferpage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17505_AM_IB_CrossCashTransfer_PortfolioToPortfolio extends BaseTest {
    InternalTransferpage internalTransferpage;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void InternalTransfer_IB_CashTransfer_Portfolio_Account_GreaterThanAvailableCash() {

        internalTransferpage = new InternalTransferpage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17693_IB_CashTrasfer_Portfolio_Account_GreaterThanAvailabeCash", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new CashTransfersPage(driver).CF_Tranactions("TradersMode","InternalTransfer","IB","ARC","Alrajhi capital account","","USD");
           /* internalTransferpage
                  //  .clickOnsaudiMarket()
                 //   .clickOnInternational()
                    .clickOnTransferButton()
                   //.selectTheSourceInternationalPortfolios("International Portfolios", "InternalTransfer", "USD")
                    //.selectTheSourceARC("InternalTransfer")
                    .clickOnInternationalPortfolioButton()
                    .clickOnSRCAccount()
                    .enterAmount_SAR(10)
                    .selectTheDestinationInternationalPortfolios("International Portfolios","ARC TO International Portfolio Transfer","USD")
                    .clickOnTransferCashButton()
                    .clickOnConfirmButton();*/
            BaseTest.executionStatus="Success";
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "WithdrawCash",
                    "Error on WithdrawCash : /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
