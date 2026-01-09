package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16977_IF_To_validate_Invest_functionality_Subscribe_LR {


    SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16977_IF_To_validate_Invest_functionality_Subscribe_LR(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element
    public static final By got_it = By.id("com.alrajhicapital:id/Got_it");
    public static final By explore_funds = By.id("com.alrajhicapital:id/if_explore_funds");
    public static final By skip = By.id("com.alrajhicapital:id/skip");
    public static final By if_low_risk = By.id("com.alrajhicapital:id/if_funds_product_fund_7");
    public static final By invest = By.id("com.alrajhicapital:id/invest_button");
    public static final By amount_field = By.id("com.alrajhicapital:id/if_amount_input");

    public static final By click_any_where = By.id("//android.widget.TextView[@text=\"TASI\"]");
    public static final By click_any_where_2 = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[29]");
    public static final By place_order = By.id("com.alrajhicapital:id/if_place_order_button");
    public static final By acknowledge = By.id("com.alrajhicapital:id/modal_first_button");
    public static final By check_box = By.id("com.alrajhicapital:id/confirm_test_check_box");

    public static final By confirm = By.id("com.alrajhicapital:id/modal_first_button");

    public void validate_invest_funct() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "discover_icon", "discover_icon is clicked");
            Report.ReportManager.clickGotit();
            //Thread.sleep(3000);
            driver.element().touch().swipeElementIntoView("Investment Funds");
            driver.element().click(explore_funds);
            ReportManager.LogResult("micPass", "Explore Funds", "Explore fund is clicked");
            Report.ReportManager.clickSkip();
            driver.touch().swipeElementIntoView("Al Rajhi Balanced Fund");
            utils.waitForElementToPresent(driver, if_low_risk, 5);
            driver.element().click(if_low_risk);
            ReportManager.LogResult("micPass", "Investment Fund_Alrajhi_Balanced_Funds", "Investment Fund_Alrajhi_Balanced_Funds is clicked");
            driver.element().click(invest);
            ReportManager.LogResult("micPass", "invest tab", "invest tab is clicked");

            driver.touch().swipeElementIntoView("Amount");
            driver.element().typeAppend(amount_field, "11");
            ReportManager.LogResult("micPass", "Amount Field", "Amount is Typed");

            driver.element().click(click_any_where_2);

            driver.element().click(place_order);
            ReportManager.LogResult("micPass", "Place Order", "Place Order is clicked");

            driver.element().click(acknowledge);
            ReportManager.LogResult("micPass", "Acknowledge Button", "Acknowledge Button is clicked");

            driver.element().click(check_box);
            ReportManager.LogResult("micPass", "CheckBox", "CheckBox is clicked");

            driver.element().click(confirm);
            ReportManager.LogResult("micPass", "Confirm Button", "Confirm Button is clicked");
            BaseTest.executionStatus = "Success";


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Investment Fund To validate Invest functionality Subscribe", "errror in  Investment Fund To validate Invest functionality subscribe /n" + e.getMessage());
            e.printStackTrace();


        }


    }
}

