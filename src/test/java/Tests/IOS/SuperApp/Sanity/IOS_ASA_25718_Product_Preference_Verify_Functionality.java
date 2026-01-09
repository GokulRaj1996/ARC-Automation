package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import io.cucumber.java.it.Ma;
import org.testng.annotations.Test;
import sqlj.runtime.profile.Profile;

public class IOS_ASA_25718_Product_Preference_Verify_Functionality extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_25718_Product_Preference_Verify_Functionality")
    public void verifyOnTradeBackButton() throws Exception {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            reportManager.CreateResultFile("IOS_ASA_25718_Product_Preference_Verify_Functionality", scriptname);
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnProductCustom();
            new ProductsCustomization(driver).clickOnSaudiToggle()
                    .clickOnInvestToggle()
                    .clickOnInternationalToggle()
                    .clickOnSaveButton();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).verifyProductCustom();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnProductCustom();
            new ProductsCustomization(driver).clickOnSaudiToggle()
                    .clickOnInvestToggle()
                    .clickOnInternationalToggle()
                    .clickOnSaveButton();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_25718_Product_Preference_Verify_Functionality",
                    "Error on IOS_ASA_25718_Product_Preference_Verify_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
