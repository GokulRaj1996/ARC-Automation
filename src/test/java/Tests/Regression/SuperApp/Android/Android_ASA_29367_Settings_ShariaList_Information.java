package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.SettingsPage;

import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29367_Settings_ShariaList_Information extends BaseTest {
    @Test
    public void verifyShariaListNewStockPreference() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29367_Settings_ShariaList_Information", scriptName);
          new TopBar(driver).checkAndDisableLiteMode();
            new SettingsPage(driver).clickOnProfileBtn()
                    .verifyOnShariaCompliantList()
                    .verifyOnShariaCompliantList_Information();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29367_Settings_ShariaList_Information", "Error on Android_ASA_29367_Settings_ShariaList_Information" + e.getMessage());
            e.printStackTrace();
        }
    }

}
