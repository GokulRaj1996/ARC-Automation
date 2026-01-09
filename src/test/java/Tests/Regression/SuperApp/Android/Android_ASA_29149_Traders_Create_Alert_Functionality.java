package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.AlertPage;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_29149_Traders_Create_Alert_Functionality extends BaseTest {

    ReportManager ReportManager;
    DiscoverPage discoverPage;
    SettingsPage settingsPage;
    AlertPage alertPage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Traders Mode||To verify Create Alert Functionality || Android")
    public void verifyCreateAlertFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            discoverPage =new DiscoverPage(driver);
            settingsPage =new SettingsPage(driver);
            alertPage = new AlertPage(driver);

            ReportManager.CreateResultFile("Android_ASA_29149_To_validate_functionality_of_gift_request", scriptname);
          new TopBar(driver).checkAndEnableLiteMode()
                          .selectProductTraderOption("saudi market");
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnDiscoverAlert();
//                    .clickOnAlertBtn();
            new AlertPage(driver).clickOn3DotBtn()
                    .clickOnCreateAlertBtn()
                    .selectAlertStock()
                    .selectAlertChannels()
                    .selectAlertType()
                    .selectAlertOperator()
                    .enterAlertValue()
                    .selectAlertExpDate()
                    .clickOnAlertSaveBtn();
//                    .verifyOnFeedbackMessage("The new alert has been added successfully")
//                    .verifyActiveAlertBtns();

            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Create_Alert", "To_validate_functionality_of_Create_Alert");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Create_Alert", "Error on validate_functionality_of_Create_Alert /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}





