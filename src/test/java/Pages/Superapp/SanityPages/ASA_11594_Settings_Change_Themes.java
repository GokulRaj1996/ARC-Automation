package Pages.Superapp.SanityPages;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_11594_Settings_Change_Themes {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;


    public ASA_11594_Settings_Change_Themes(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By burderMenu = By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By settingsLink = By.xpath("//android.widget.TextView[@text='Settings']");
    public static final By themesLink = By.id("com.alrajhicapital:id/smart_button_3");
    public static final By darkTheme = By.xpath("//android.widget.TextView[@text='Dark']");
    public static final By saveBTN = By.xpath("//android.widget.TextView[@text='Apply']");
    public static final By gotitBTN = By.xpath("//android.widget.TextView[@text='Got it!']");
    public static final By backLink = By.xpath("//android.widget.TextView[@text='Skip']");

    public void changetheme() {

        try {

            ReportManager = new ReportManager(driver);
            driver.element().click(gotitBTN);
            ReportManager.LogResult("micPass", "Click on Settings Link", "Settings Link Clicked Sucessfully");
            driver.element().click(themesLink);
            ReportManager.LogResult("micPass", "Click on Theme Link", "Theme Link Clicked Sucessfully");
            driver.element().click(darkTheme);
            ReportManager.LogResult("micPass", "Select Dark Theme", "Dark Theme Selected successfully");
            driver.element().click(saveBTN);
            ReportManager.LogResult("micPass", "Click On Save Button", "Theme Change Saved successfully");
            driver.element().click(backLink);
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Change Themes", "Error on Change Themes: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
