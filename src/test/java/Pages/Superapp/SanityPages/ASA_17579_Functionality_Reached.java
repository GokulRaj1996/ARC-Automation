package Pages.Superapp.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class ASA_17579_Functionality_Reached {

    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17579_Functionality_Reached(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
public static final By reachedTab=By.id("com.alrajhicapital:id/alert_tab_1");

    public static final By noAlerts=By.xpath("//android.widget.TextView[@text='No Alerts!']");

    public ASA_17579_Functionality_Reached click_ReachedTab()
    {

        try{
            driver.element().isElementDisplayed(reachedTab);
            driver.element().click(reachedTab);
            ReportManager.LogResult("micPass","Click on Reached Tab","Successfully clicked on Reached Tab");
               } catch (Exception e) {

            ReportManager.LogResult("micFail","Reached Alerts Present","No Reached Alerts");
            e.printStackTrace();
        }

        BaseTest.executionStatus="Success";
        return this;
    }


}
