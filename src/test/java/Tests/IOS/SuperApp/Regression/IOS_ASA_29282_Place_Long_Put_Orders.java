package Tests.IOS.SuperApp.Regression;
import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.Android.PortfoliosPage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class IOS_ASA_29282_Place_Long_Put_Orders extends BaseTest{

    ReportManager ReportManager;
    InternationalTradePage internationalTradePage;
    PortfoliosPage portfoliosPage;

    Pages.Superapp.Android.HomePage homePage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Traders Mode||To verify Add cash Functionality || Android")
    public void verifyAddCashFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            homePage = new Pages.Superapp.Android.HomePage(driver);
            portfoliosPage = new PortfoliosPage(driver);

            ReportManager.CreateResultFile("To_validate_functionality_of_Add_Cash", scriptname);

            homePage.selectProducts("International");
            homePage.clickOnPortfolios();
            portfoliosPage.clickOnPortfolios()
                    .ClickOnSellTab()
                    .enterStockQuantity("1")
                    .updateValidity(1)
                    .clickOnConfirmSellOrder()
                    .validateSuccessTxt();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Add_Cash", "To_validate_functionality_of_Add_Cash");
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Add_Cash", "Error on validate_functionality_of_Add_Cash /n" + e.getMessage());
            e.printStackTrace();
        }

    }


}
