package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_29170_Traders_Order_Placement_Market_Tab_Crowd_Fund extends BaseTest{

    ReportManager ReportManager;
    SettingsPage settingsPage;
    CrowdFundsPage crowdFundsPage;
    HomePage homePage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Saudi Market||To verify Place Buy Market Order Functionality || Android")
    public void verifyCrowdFundOrderPlacementFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            settingsPage =new SettingsPage(driver);
            homePage = new HomePage(driver);
            crowdFundsPage = new CrowdFundsPage(driver);
            ReportManager.CreateResultFile("Android_ASA_29170_To_validate_functionality_of_Sell_Order", scriptname);
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("crowd fund");
            crowdFundsPage.clickOnfund();
            crowdFundsPage.clickOnCFInvestButton();
            crowdFundsPage.enterTheInvestAmount();
            crowdFundsPage.clickOnCFInvestPlaceOrderButton();
            crowdFundsPage.clickOnCFInvestPlaceOrderConfirmationButton();
           BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Sell_Order", "To_validate_functionality_of_Sell_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Sell_Order", "Error on validate_functionality_of_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }

}
