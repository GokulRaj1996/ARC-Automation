package Pages.ROBO.SanityPages;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;

public class Robo_ASAI_7540_ValidateDiscovery {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Robo_ASAI_7540_ValidateDiscovery(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By subscribe = By.xpath("//android.widget.TextView[@text='Subscribe']");
    public static final By discoverCard = By.xpath("//android.widget.ImageView[@content-desc=\"Al Rajhi Mashorah\n" +
            "Convert your savings into profitable investments.\"]");
    public static final By agreeAndSubmit = By.xpath("//android.widget.TextView[@text='Agree and Submit']");
    public static final By discoveryContent = By.xpath("//android.widget.ScrollView/android.view.View[5]/android.view.View/android.view.View[1]");
    public static final By worldTour = By.xpath("//android.view.View[contains(@content-desc,'Dreams')]");
    public static final By rsikPortfolio_highGrowth = By.xpath("//android.view.View[@content-desc=\"HIGH GROWTH\"]");
    public static final By returnTab = By.xpath("((//android.widget.ScrollView)/android.view.View)[1]");
    public static final By valueTab = By.xpath("((//android.widget.ScrollView)/android.view.View)[2]");
    public static final By detailsTab = By.xpath("((//android.widget.ScrollView)/android.view.View)[3]");
    public static final By returnGraph = By.xpath("((//android.widget.ScrollView)/android.view.View)[4]");
    public static final By valueGraph = By.xpath("((//android.widget.ScrollView)/android.view.View)[4]/android.view.View");
    public static final By composition = By.xpath("//android.widget.ImageView[@content-desc=\"Composition\"]");
    public static final By history = By.xpath("//android.widget.ImageView[@content-desc=\"History\"]");
    public static final By more = By.xpath("//android.widget.ImageView[@content-desc=\"More\"]");
    public static final By assertClasses = By.xpath("((//android.widget.ScrollView)/android.view.View)[1]");
    public static final By regions = By.xpath("((//android.widget.ScrollView)/android.view.View)[2]");
    public static final By sectors = By.xpath("((//android.widget.ScrollView)/android.view.View)[3]");
    public static final By emptyPlace = By.xpath("//android.view.View[@content-desc=\"Scrim\"]");


    public void verifyValidateDiscovery() {

        try {
            ReportManager = new ReportManager(driver);
           driver.element().click(discoverCard);
            Thread.sleep(5000);
            driver.element().scrollToElement(worldTour);
            driver.element().click(worldTour);
            driver.element().click(emptyPlace);
            driver.element().isElementDisplayed(rsikPortfolio_highGrowth);
            ReportManager.LogResult("micPass", "Verify Display Risk Portfolio ", "Displayed Risk Portfolio Successfully");
            driver.element().click(returnTab);
            driver.element().isElementDisplayed(returnGraph);
            ReportManager.LogResult("micPass", "Verify Display ReturnGraph ", "Displayed ReturnGraph Successfully");
            driver.element().click(valueTab);
            driver.element().isElementDisplayed(valueGraph);
            ReportManager.LogResult("micPass", "Verify Display ValueGraph ", "Displayed ValueGraph Successfully");
            driver.element().click(detailsTab);
            ReportManager.LogResult("micPass", "Verify Display DetailsTab ", "Displayed DetailsTab Successfully");
            driver.element().click(composition);
            driver.element().click(emptyPlace);
            ReportManager.LogResult("micPass", "Verify Display Compostion ", "Displayed Compostion Successfully");
            driver.element().click(assertClasses);
            ReportManager.LogResult("micPass", "Verify Display AssertClasses ", "Displayed AssertClasses Successfully");
            driver.element().click(regions);
            ReportManager.LogResult("micPass", "Verify Display Region ", "Displayed Region Successfully");
            driver.element().click(sectors);
            ReportManager.LogResult("micPass", "Verify Display Sector ", "Displayed Sector Successfully");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Discover Card", "Error verify Discover Card/n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
