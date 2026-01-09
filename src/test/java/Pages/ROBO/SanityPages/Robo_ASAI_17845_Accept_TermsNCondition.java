package Pages.ROBO.SanityPages;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
public class Robo_ASAI_17845_Accept_TermsNCondition {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Robo_ASAI_17845_Accept_TermsNCondition(SHAFT.GUI.WebDriver driver)
    {
        this.driver = driver;
    }

    public static final By subscribe = By.xpath("//android.widget.TextView[@text='Subscribe']");

    public static final By agreeAndSubmit = By.xpath("//android.widget.TextView[@text='Agree and Submit']");

    public void verifyAcceptTermsNCondition() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(subscribe);
            ReportManager.LogResult("micPass", "Click on subscribe tab ", "subscribe tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(agreeAndSubmit);
            ReportManager.LogResult("micPass", "Click on agree abd submit tab ", "agree and submit tab Clicked Successfully");
            Thread.sleep(5000);

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}



