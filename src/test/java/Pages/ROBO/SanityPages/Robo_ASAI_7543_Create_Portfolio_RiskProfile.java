package Pages.ROBO.SanityPages;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

public class Robo_ASAI_7543_Create_Portfolio_RiskProfile {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Robo_ASAI_7543_Create_Portfolio_RiskProfile(SHAFT.GUI.WebDriver driver)
    {
        this.driver = driver;
    }



    public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");//new element

    public static final By goToMashorah = By.xpath("//android.widget.TextView[@text='Go to Mashorah']");

    public static final By agreeAndSubmit = By.xpath("//android.widget.TextView[@text='Agree and Submit']");

    public static final By confirm = By.xpath("//android.widget.TextView[@text='Confirm']");

    public void verifyCreatePortfolioRiskProfile() {

        try {
            ReportManager = new ReportManager(driver);
              Thread.sleep(5000);

            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "Click on Discover tab ", "Discover tab Clicked Successfully");
            Thread.sleep(5000);

            int endPoint = 1100;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

            driver.element().click(goToMashorah);
            ReportManager.LogResult("micPass", "Click on go to mashorah tab ", "go to mashorah tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(agreeAndSubmit);
            ReportManager.LogResult("micPass", "Click on agree abd submit tab ", "agree and submit tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(confirm);
            ReportManager.LogResult("micPass", "Click on confirm tab ", "confirm tab Clicked Successfully");
            Thread.sleep(5000);

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }
        }
}
