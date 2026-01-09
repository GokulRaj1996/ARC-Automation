package Pages.Superapp.SanityPages;

import Helper.utils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;

public class ASA_16423_Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation_IOS_View {

    SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16423_Ehsan_Quick_Donation_from_SuperApp_Check_the_Ehsan_Donation_Confirmation_IOS_View(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    public static final By discover_icon = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");//new element
    public static final By got_it = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
       public static final By donation = AppiumBy.accessibilityId("com.alrajhicapital:id/discover_donations");
    public static final By ehsan_donation_text = AppiumBy.accessibilityId("com.alrajhicapital:id/h");
    public static final By select_donation_domain_drop_down = By.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[16]/XCUIElementTypeOther[2]");
    public static final By mosque_care_quick_donation = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[14]");
    public static final By amount_choosen = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[1]");
    public static final By donate_button = AppiumBy.accessibilityId("com.alrajhicapital:id/donate");
    public static final By confirm_button = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");


    public void ehsan_quick_donation() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discover_icon);
            ReportManager.LogResult("micpass", "discover_icon", "discover_icon is clicked");
            driver.element().click(got_it);
            utils.waitForElementToPresent(driver,donation,5);
            driver.element().click(donation);
            ReportManager.LogResult("micpass", "Donation", "Donation is Clicked");
            driver.element().click(ehsan_donation_text);
            ReportManager.LogResult("micpass", "ehsan donation text", "ehsan donation is clicked");
           // Thread.sleep(5000);
            utils.waitForElementToPresent(driver,select_donation_domain_drop_down,5);
            driver.element().click(select_donation_domain_drop_down);
            ReportManager.LogResult("micpass", "select donation domain", "Donation domain is selected");
             utils.waitForElementToPresent(driver,mosque_care_quick_donation,5);
            driver.element().click(mosque_care_quick_donation);
            ReportManager.LogResult("micpass", "mosque_care_quick_donation", "mosque_care_quick_donation is selected");
                  driver.element().click(amount_choosen);
                      ReportManager.LogResult("micpass", "amount", "Amount is Selected");
                  driver.element().click(donate_button);
            ReportManager.LogResult("micpass", "Donate", "Donate button is clicked");
            driver.element().click(confirm_button);
            ReportManager.LogResult("micpass", "Confirm Button", "Confirm button is clicked");

        } catch (Exception e) {
            ReportManager.LogResult("micfail", "Ehsan Quick Donation from SuperApp", "Error in EhsanQuick Donation from superApp \n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
