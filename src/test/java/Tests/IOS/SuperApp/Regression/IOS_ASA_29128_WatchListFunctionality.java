package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29128_WatchListFunctionality extends BaseTest {

    @Test(description = "IOS_ASA_29128_Verify_WatchListFunctionality", groups = {"regression"})
    public void CF_InternalTransfer_IBToCF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29128_Verify_WatchListFunctionality", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();
            new Footer(driver).clickOnMarkets();
            new WatchList(driver).clickOn3Dots_TM().clickOnCreateNewWatchlist().renameWatchListName("Test1").removeWatchlist();
            new TopBar(driver).clickOnBackBtn();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29082_InternationalBrokerageEndtoEnd",
                    "Error on IOS_ASA_29082_InternationalBrokerageEndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
