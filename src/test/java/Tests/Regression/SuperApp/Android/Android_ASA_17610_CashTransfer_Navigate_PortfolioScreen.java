package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17610_CashTransfer_Navigate_PortfolioScreen extends BaseTest{
    ReportManager ReportManager;
    HomePage homepage;

    PortfoliosPage portfoliosPage;

    @Test(description = "IB|| Cash Transfer || To verify the functionality of cash transfer from portfolio to Account || Android")
    public void verifyCashTransferNavigatePortfolio() {
        try {
            ReportManager = new ReportManager(driver);
            portfoliosPage =new PortfoliosPage(driver);
            //Thread.sleep(5000);
            portfoliosPage.clickOnAllPortfolios();
          //  ReportManager.clickSkip();
            portfoliosPage.clickOnPortfolio1();
            portfoliosPage.clickOnTransferBtn();
            portfoliosPage.clickOnAlRajhiCapitalAccount();
            portfoliosPage.clickOnEnterAmount1();
            portfoliosPage.clickOnEnterAmount();
            portfoliosPage.clickOnTransferCash();



            ReportManager.TestCaseExecutiveSummary();
            writeDatainExcel("","","");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
