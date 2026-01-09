package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29321_Settings_ShariaList_NewStockPreference_TAB extends BaseTest {
    @Test
    public void verifyShariaListNewStockPreference() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29321_SettingsShariaListNewStockPrefernce_TAB", scriptName);
            new SettingsPage(driver).clickOnProfileBtn()
                    .verifyOnShariaCompliantList();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29321_SettingsShariaListNewStockPrefernce_TAB", "Error on Android_ASA_29321_SettingsShariaListNewStockPrefernce_TAB" + e.getMessage());
            e.printStackTrace();
        }
    }

}
