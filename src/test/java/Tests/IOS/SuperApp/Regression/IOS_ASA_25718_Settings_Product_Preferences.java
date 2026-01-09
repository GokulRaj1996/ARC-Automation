package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25718_Settings_Product_Preferences extends BaseTest {

    @Test(description = "IOS_ASA_25718_Settings_Product_Preferences")
    public void verifySettingsProductPreferences() throws InterruptedException {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25718_Settings_Product_Preferences", scriptName);
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnProductCustom();
            new ProductsCustomization(driver).clickOnMashorahToggle()
                    .clickOnSaveButton();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).verifyOnMashoura();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnProductCustom();
            new ProductsCustomization(driver).clickOnMashorahToggle()
                    .clickOnSaveButton();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25718_Settings_Product_Preferences",
                    "Error on IOS_ASA_25718_Settings_Product_Preferences: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
