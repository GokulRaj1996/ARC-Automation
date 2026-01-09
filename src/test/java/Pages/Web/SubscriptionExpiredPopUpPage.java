package Pages.Web;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class SubscriptionExpiredPopUpPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public SubscriptionExpiredPopUpPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By subscription_popup_close_button = By.id("subscription-popup-close-button");
    private final By subscription_popup_renew_button = By.id("subscription-popup-renew-button");
    private final By subscription_popup_skip_button = By.id("subscription-popup-skip-button");
    private final By totalValueLabel = By.xpath("//h2[contains(text(),'Feed subscription expired')]");



}
