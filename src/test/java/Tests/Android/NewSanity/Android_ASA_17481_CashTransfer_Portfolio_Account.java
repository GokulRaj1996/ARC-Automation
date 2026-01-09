package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.PortfoliosPage;
import Pages.Superapp.Android.Survey;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17481_CashTransfer_Portfolio_Account extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;

    PortfoliosPage portfoliosPage;

    @Test(description = "IB|| Cash Transfer || To verify the functionality of cash transfer from portfolio to Account || Android")
    public void verifyCashTransferPortfolioAccount() {
        try {
            String scriptName=this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            portfoliosPage =new PortfoliosPage(driver);
            Report.ReportManager.CreateResultFile("To_verify_the_functionality_of_cash_transfer_from_portfolio_to_Account",scriptName);
            portfoliosPage.clickOnInternationalTransfer();
            portfoliosPage.clickOnInternationalPortfolios();
            portfoliosPage.clickOnAccount();
            portfoliosPage.clickOnEnterAmount();
            portfoliosPage.clickOnAlRajhiCapitalAccount();
            portfoliosPage.clickOnTransferCash();
            portfoliosPage.clickOnConfirmButton();
            new Survey(driver).closeSurvey();
            BaseTest.executionStatus="Success";
            //ReportManager.navigateToHomePage();
           ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
