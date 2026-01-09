package Pages.Web;

import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DiscoverPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
   private final By nomucSubscription = By.xpath("//p[contains(text(),'NOMUC Subscription')]");
   private final By marketParticipationRequest = By.xpath("//p[contains(text(),'Market Participation Requests')]");
    public DiscoverPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }



    @Step("Validate Market Requests Under Discover Page")
    public void validateMarketRequestsUnderDiscoverPage() {
        validateElementForText("Saudi Market");
        validateElementForText("NOMUC Subscription");
        validateElementForText("Market Participation Requests");
    }

    private By validateElementForText(String text){
        By xpath = By.xpath("//p[text()='"+text+"']");
        validateElement(xpath,text);
        return xpath;
    }

    @Step("Click NOMUC Subscription Button")
    public void clickAndValidateNOMUCSubscription() {
       webClick(nomucSubscription);
       validateElementForText("NOMUC Subscription");
        ReportManager.LogResult("micPass", "Click NOMUC Subscription Button",
                "NOMUC Subscription button clicked successfully.");
    }

    @Step("Validate No Market Participation Request")
    public void clickAndValidateNOMarketParticipationRequest() {
        webClick(marketParticipationRequest);
        validateElementForText("Market Participation Requests");
        ReportManager.LogResult("micPass", "clickAndValidateNOMarketParticipationRequest ",
                "clickAndValidateNOMarketParticipationRequest");
    }
    @Step("Validate NOMUC Subscription Content")
    public void ValidateNOMUCSubscriptionContent() {

        validateElementForText("NOMUC Subscription");
       boolean flag1 = validateLabelText("I worked for at least three years in the financial sector.");
       boolean flag2 = validateLabelText("I hold the General Securities Qualification Certificate which is recognized by the Saudi Capital Market Authority (CME1).");
        boolean flag3 = validateLabelText("I hold a professional certificate that is related to securities business and accredited by an internationally recognized entity.");
        boolean flag4 = validateLabelText("I fulfil other criteria.");
if( flag1 && flag2 && flag3 && flag4) {
            ReportManager.LogResult("micPass", "ValidateNOMUCSubscriptionContent",
                    "All labels are displayed correctly.");
        } else {
            ReportManager.LogResult("micFail", "ValidateNOMUCSubscriptionContent",
                    "One or more labels are not displayed correctly.");
        }
        ReportManager.LogResult("micPass", "ValidateNOMUCSubscriptionContent ",
                "ValidateNOMUCSubscriptionContent");
    }

    private boolean validateLabelText(String text) {
        try {
            By label = By.xpath("//label[text()='" + text + "')]");
            return driver.element().isElementDisplayed(label);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validateLabelText",
                    "validateLabelText " + text + " - " + e.getMessage());
            return false;
        }
    }

    public void validateSubscriptionOptions() {
        try {
            By options = By.xpath("//button[contains(@id,'nomuc-criteria-')]");
           int size= driver.getDriver().findElements(options).size();
           if(size > 0) {
               ReportManager.LogResult("micPass", "validateSubscriptionOptions",
                       "Subscription options are displayed correctly.");
           } else {
               ReportManager.LogResult("micFail", "validateSubscriptionOptions",
                       "No subscription options found.");
           }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validateSubscriptionOptions",
                    "validateSubscriptionOptions - " + e.getMessage());

        }
    }

}
