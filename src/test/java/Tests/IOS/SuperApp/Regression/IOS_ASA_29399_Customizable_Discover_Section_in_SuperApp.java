package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29399_Customizable_Discover_Section_in_SuperApp extends BaseTest {

    @Test(description = "Ensure the user can manage his list of features based on his preferences in Trader and Pro mode || IOS")

    public void Customizable_Discover_Section_in_SuperApp() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29399_Customizable_Discover_Section_in_SuperApp", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnCreateShortcut()
                    .addService()
                    .removeService()
                    .clickOnSave();
            new SettingsPage(driver).clickOnProfileBtn()
                    .clickOnLiteModeToggle();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnCreateShortcut()
                    .addService()
                    .removeService()
                    .clickOnSave();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Customizable_Discover_Section_in_SuperApp","Ensure the user can manage his list of features based on his preferences in Trader and Pro mode"+ e.getMessage());


            e.printStackTrace();
        }
    }
    }
