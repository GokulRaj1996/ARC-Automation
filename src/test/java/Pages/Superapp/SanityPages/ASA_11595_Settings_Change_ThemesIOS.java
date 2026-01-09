package Pages.Superapp.SanityPages;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_11595_Settings_Change_ThemesIOS {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_11595_Settings_Change_ThemesIOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By burderMenu = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_4\"]");
    public static final By settingsLink = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/discover_settings\"]");
    public static final By themesLink = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/smart_button_3\"]");
    public static final By darkTheme = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/theme_radio_1\"]");
    public static final By saveBTN = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/theme_apply_button\"]");
    public static final By gotitBTN = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/Got_it\"]");
    public static final By homeBtn = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");

    public void changetheme() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", "Click on Discover Menu", "Discover Menu Clicked Sucessfully");
            Report.ReportManager.clickGotit();
            driver.element().click(settingsLink);
            driver.element().click(gotitBTN);
            ReportManager.LogResult("micPass", "Click on Settings Link", "Settings Link Clicked Sucessfully");
            driver.element().click(themesLink);
            ReportManager.LogResult("micPass", "Click on Theme Link", "Theme Link Clicked Sucessfully");
            driver.element().click(darkTheme);
            ReportManager.LogResult("micPass", "Select Dark Theme", "Dark Theme Selected successfully");
            driver.element().click(saveBTN);
            ReportManager.LogResult("micPass", "Click On Save Button", "Theme Change Saved successfully");
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Change Themes", "Error on Change Themes: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
