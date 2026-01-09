package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_29174_Traders_CF_Source_Cash_Placing_Order extends BaseTest{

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
            ReportManager.CreateResultFile("Android_29174_To_validate_functionality_of_Sell_Order", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
        homePage.selectProducts("CrowdFund");
            crowdFundsPage.clickOnOpportunities();
            crowdFundsPage.veryFundDetails();
            crowdFundsPage.clickOnInvestButton()
                    .selectSourceOfCash("Wallet",0);
           BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Sell_Order", "To_validate_functionality_of_Sell_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Sell_Order", "Error on validate_functionality_of_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
