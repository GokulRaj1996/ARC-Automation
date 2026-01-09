package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.PortfoliosPage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.Android.TradersModePage_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_29162_Traders_Mode_Add_Cash_Functionality extends BaseTest{

    ReportManager ReportManager;
    SettingsPage settingsPage;
    PortfoliosPage portfoliosPage;

    HomePage homePage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Traders Mode||To verify Add cash Functionality || Android")
    public void verifyAddCashFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            settingsPage =new SettingsPage(driver);
            homePage = new HomePage(driver);
            portfoliosPage = new PortfoliosPage(driver);

            ReportManager.CreateResultFile("To_validate_functionality_of_Add_Cash", scriptname);
            settingsPage.clickOnProfileBtn();
            //  settingsPage.clickOnGotItBtn();
            //  ReportManager.clickSkip();
            settingsPage.clickOnLiteModeToggle();
           // homePage.selectProducts("InvestmentFund");
            // marketsPage.clickOnSaudiTab();
            new TradersModePage_SP24(driver).selectProducts("InvestmentFund");
           homePage.clickOnPortfolios();
           portfoliosPage.clickOnPortfolioDetails();
           portfoliosPage.clickOnAddCash();
           portfoliosPage.clickOnSelectSource();
           portfoliosPage.clickOnSelectBtn();
           portfoliosPage.clickOnSelectDestination();
           portfoliosPage.clickOnSelectBtn();
           portfoliosPage.clickOnEnterAmount();
           portfoliosPage.clickOnConfirmButton();
           portfoliosPage.clickOnConfirmButton();



            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Add_Cash", "To_validate_functionality_of_Add_Cash");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Add_Cash", "Error on validate_functionality_of_Add_Cash /n" + e.getMessage());
            e.printStackTrace();
        }


    }




}
