package Pages.Superapp.Android;

import Helper.utils;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PowerOfAttorney {
    static SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    /// Constructor ///
    public PowerOfAttorney(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

private final By submitRequest=By.id("com.alrajhicapital:id/submit_request");


}
