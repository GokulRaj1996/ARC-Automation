package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29320_Settings_ShariaList_NewStockPreference extends BaseTest {
    @Test
    public void verifyShariaListNewStockPreference() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29320_SettingsShariaListNewStockPrefernce", scriptName);
            new SettingsPage(driver).clickOnProfileBtn()
                    .verifyOnShariaCompliantList();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29320_SettingsShariaListNewStockPrefernce", "Error on Android_ASA_29320_SettingsShariaListNewStockPrefernce" + e.getMessage());
            e.printStackTrace();
        }
    }

}
