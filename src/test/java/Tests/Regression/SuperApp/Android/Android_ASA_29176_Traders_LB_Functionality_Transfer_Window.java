package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_29176_Traders_LB_Functionality_Transfer_Window extends BaseTest{


    ReportManager ReportManager;
    SettingsPage settingsPage;
    PortfoliosPage portfoliosPage;

    HomePage homePage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Traders Mode||To verify Add cash Functionality || Android")
    public void verifyTransferWindowFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            settingsPage =new SettingsPage(driver);
            homePage = new HomePage(driver);
            portfoliosPage = new PortfoliosPage(driver);

            ReportManager.CreateResultFile("Android_29176_To_validate_functionality_of_Add_Cash", scriptname);

            new TopBar(driver).checkAndEnableLiteMode()
                            .selectProductTraderOption("saudi market");
            homePage.clickOnPortfolios();
            new CashTransfersPage(driver).CF_Tranactions("TradersMode","InternalTransfer","LB","ARC","Al Rajhi Capital Account","","USD");
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_transfer_window", "To_validate_functionality_of_transfer_window");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_transfer_window", "Error on validate_functionality_of_transfer_window /n" + e.getMessage());
            e.printStackTrace();
        }


    }






}
