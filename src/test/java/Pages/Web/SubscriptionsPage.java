package Pages.Web;

import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SubscriptionsPage extends BasePage{

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public SubscriptionsPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By subscriptionsButtton = By.id("setting--user-profile-side-bar-select--subscriptions-select");
    private final By activePill = By.id("00002");
    private final By myServicesLabel = By.xpath("//p[contains(text(),'My Services')]");
    private final By subscriptionsLabel = By.xpath("//p[contains(text(),'Subscriptions')]");
    private final By servicesList = By.xpath("//p[contains(text(),'Subscriptions')]/parent::div/following-sibling::div/div");
    private final By firstServiceSubscribeBtn = By.xpath("//p[contains(text(),'Subscriptions')]/parent::div/following-sibling::div/div[1]//button");
    private final By paymentTitleOnSubscribePopup = By.xpath("(//p[contains(text(),'Payment')])[1]");



    @Step("Click Subscriptions button")
    public void clickSubscriptionsButton() {
        webClick(subscriptionsButtton);
        ReportManager.LogResult("micPass", "Click on subscriptionsButton", "SubscriptionsButton Clicked Sucessfully");
    }


    public void validateServicesAndSubscriptionTitle() {
        verifyElement(myServicesLabel);
        verifyElement(subscriptionsLabel);
        verifyElement(activePill);
        ReportManager.LogResult("micPass", "Service And Subscription Label Present with Active Pill", "Service And Subscription Label Present Sucessfully");
    }
}
