package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16399_Setting_Change_FontSize {

    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16399_Setting_Change_FontSize(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    //public static final By burderMenu=By.id("com.alrajhicapital:id/app_bar_drawer");
    //public static final By take_a_tour_skip=By.id("com.alrajhicapital:id/skip");//new element

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element
    //public static final By settings = By.xpath("//android.widget.TextView[@text=\"Settings\"]"); //same element
    public static final By got_it = By.id("com.alrajhicapital:id/Got_it");
    public static final By profile = By.id("com.alrajhicapital:id/avatar_press");
    public static final By font_size = By.id("com.alrajhicapital:id/settings_accordions_1_2");
    public static final By small_radio_button = By.id("com.alrajhicapital:id/font_size_radio_small");
    public static final By save = By.id("com.alrajhicapital:id/font_size_save_button");


    public void changefont() {
        try {

            ReportManager = new ReportManager(driver);

            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "Discover icon", "Discover icon is Clicked");
            ReportManager.clickGotit();
            //Thread.sleep(1000);
            utils.waitForElementToPresent(driver, profile, 5);
            driver.element().click(profile);
            ReportManager.LogResult("micPass", "Settings", "Settings is Clicked");
            ReportManager.clickGotit();
            driver.element().touch().swipeElementIntoView("Font Size");
            driver.element().click(font_size);
            ReportManager.LogResult("micPass", "font_size", "font_size is Clciked");
            driver.element().click(small_radio_button);
            ReportManager.LogResult("micPass", "small_radio_button", "small_radio_button is selected");
            driver.element().click(save);
            ReportManager.LogResult("micPass", "save", "save_button is clicked");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Font Size", "error in page /n" + e.getMessage());
            e.printStackTrace();
        }
    }


}
