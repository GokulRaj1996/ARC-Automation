package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Survey {
    static SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    /// Constructor ///
    public Survey(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");

    public Survey closeSurvey() throws Exception {
        final By surveyCloseBtn=By.id("com.alrajhicapital:id/close_survey_button");
        try {
            WebDriverWait wait = new WebDriverWait(driver.getDriver(), Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOfElementLocated(surveyCloseBtn));
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        Boolean elementStatus=null;
        try {
            //Thread.sleep(3000);
            utils.waitForElementToPresent(driver,surveyCloseBtn,5);
            elementStatus=driver.getDriver().findElement(surveyCloseBtn).isDisplayed();
            //  elementStatus=driver.element().isElementDisplayed(surveyCloseBtn);
        } catch (Exception e) {
            // TODO: handle exception
            elementStatus=false;
        }
        if (elementStatus) {
            driver.element().click(surveyCloseBtn);
            driver.element().click(doneBTN);
        }
        return this;
    }

}
