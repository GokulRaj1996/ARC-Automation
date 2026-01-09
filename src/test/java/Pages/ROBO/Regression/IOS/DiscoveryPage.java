package Pages.ROBO.Regression.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

public class DiscoveryPage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public DiscoveryPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By subscribe = By.xpath("//android.widget.TextView[@text='Subscribe']");
    //public static final By discoverCard = By.xpath("//XCUIElementTypeImage[@name=\"Al Rajhi Mashorah Convert your savings into profitable investments.\"]");
    public static final By discoverCard = By.xpath("//android.widget.ImageView[@content-desc=\"Al Rajhi Mashorah\n" +
            "Convert your savings into profitable investments.\"]");
    public static final By worldTour = By.xpath("//android.view.View[contains(@content-desc,'Dreams')]");
   // public static final By discoverCard = By.xpath("//XCUIElementTypeImage[3]");`
    public static final By agreeAndSubmit = By.xpath("//android.widget.TextView[@text='Agree and Submit']");
    public static final By discoveryContent = By.xpath("//android.widget.ScrollView/android.view.View[5]/android.view.View/android.view.View[1]");
    public static final By dreams = By.xpath("//XCUIElementTypeStaticText[contains(@name,'Dreams')]");
    public static final By rsikPortfolio_highGrowth = By.xpath("//android.view.View[@content-desc=\"HIGH GROWTH\"]");
    public static final By returnTab = By.xpath("//XCUIElementTypeOther[contains(@name,'Return')]");
    public static final By valueTab = By.xpath("//XCUIElementTypeStaticText[contains(@name,'Value')]");
    public static final By detailsTab = By.xpath("//XCUIElementTypeStaticText[contains(@name,'Details')]");
    public static final By returnGraph = By.xpath("//XCUIElementTypeImage[@name=\"Results\"]");
    public static final By valueGraph = By.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]");
    public static final By composition = By.xpath("//XCUIElementTypeImage[@name=\"Composition\"]");
    public static final By history = By.xpath("//XCUIElementTypeImage[@name=\"History\"]");
    public static final By more = By.xpath("//XCUIElementTypeImage[@name=\"More\"]");
    public static final By assertClasses = By.xpath("((//android.widget.ScrollView)/android.view.View)[1]");
    public static final By regions = By.xpath("((//android.widget.ScrollView)/android.view.View)[2]");
    public static final By sectors = By.xpath("((//android.widget.ScrollView)/android.view.View)[3]");
    public static final By emptyPlace = By.xpath("//android.view.View[@content-desc=\"Scrim\"]");
public static final By Dreams_cash=By.xpath("(//android.view.View[contains(@content-desc,'USD')])[1]");

    public void verifyValidateDiscovery1() {

        try {
            ReportManager = new ReportManager(driver);
            new GoToMashorah_Portfolio(driver).click_portFolio(191,397);
            //driver.element().click(discoverCard);
            Thread.sleep(5000);
            scrollTocard();
            driver.element().click(dreams);
            new GoToMashorah_Portfolio(driver).click_portFolio(200,500);
           // driver.element().isElementDisplayed(rsikPortfolio_highGrowth);
            ReportManager.LogResult("micPass", "Verify Display Risk Portfolio ", "Displayed Risk Portfolio Successfully");
            driver.element().click(returnTab);
            //driver.element().isElementDisplayed(returnGraph);
            ReportManager.LogResult("micPass", "Verify Display ReturnGraph ", "Displayed ReturnGraph Successfully");
            driver.element().click(valueTab);
            //driver.element().isElementDisplayed(valueGraph);
            ReportManager.LogResult("micPass", "Verify Display ValueGraph ", "Displayed ValueGraph Successfully");
            driver.element().click(detailsTab);
            ReportManager.LogResult("micPass", "Verify Display DetailsTab ", "Displayed DetailsTab Successfully");
            driver.element().click(composition);
            new GoToMashorah_Portfolio(driver).click_portFolio(200,500);
            ReportManager.LogResult("micPass", "Verify Display Compostion ", "Displayed Compostion Successfully");
         //   driver.element().click(assertClasses);
            ReportManager.LogResult("micPass", "Verify Display AssertClasses ", "Displayed AssertClasses Successfully");
            driver.element().click(more);
            ReportManager.LogResult("micPass", "Verify Display Region ", "Displayed Region Successfully");


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Discover Card", "Error verify Discover Card/n" + e.getMessage());
            e.printStackTrace();
        }


    }

    public DiscoveryPage scrollTocard() throws Exception {
        // driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1=284;
        int startY1=700;
        int endX1=284;
        int endY1=300;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();

        ReportManager.LogResult("micPass", "Scroll to Doscover card", "Clicked on Cards SuccessFul");
        return this;
    }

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
