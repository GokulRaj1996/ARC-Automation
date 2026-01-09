package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import com.fasterxml.jackson.databind.ser.Serializers;
import org.testng.annotations.Test;

public class Android_ASA_29162_Traders_Mode_Add_Cash_Functionality extends BaseTest {

    ReportManager ReportManager;
    SettingsPage settingsPage;
    PortfoliosPage portfoliosPage;

    HomePage homePage;
    String scriptname = this.getClass().getSimpleName();

    @Test(description = "Traders Mode||To verify Add cash Functionality || Android")
    public void verifyAddCashFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            settingsPage = new SettingsPage(driver);
            homePage = new HomePage(driver);
            portfoliosPage = new PortfoliosPage(driver);
            ReportManager.CreateResultFile("Android_ASA_29162_To_validate_functionality_of_Add_Cash", scriptname);
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("saudi market");
            new Footer(driver).clickOnPorfolios_TradersMode();
            portfoliosPage.clickOnTransfer();
            portfoliosPage.clickOnAddCash();
            portfoliosPage.clickOnSelectSource();
            portfoliosPage.clickOnSelectBtn();
            portfoliosPage.clickOnSelectDestination();
            portfoliosPage.clickOnSelectBtn();
            portfoliosPage.clickOnEnterAmount();
            portfoliosPage.clickOnTransferCash();
            portfoliosPage.clickOnConfirmButton();
           //TODO: Enter OTP
             //  new CashTransfersPage(driver).enterOtp();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Add_Cash", "To_validate_functionality_of_Add_Cash");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Add_Cash", "Error on validate_functionality_of_Add_Cash /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
