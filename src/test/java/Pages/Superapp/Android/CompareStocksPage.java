package Pages.Superapp.Android;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class CompareStocksPage {
    private final SHAFT.GUI.WebDriver driver;

    public CompareStocksPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    private final By oneDayGraph = By.id("com.alrajhicapital:id/1D");
    private final By oneMonthGraph = By.id("com.alrajhicapital:id/1_m_s");
    private final By threeMonthsGraph = By.id("com.alrajhicapital:id/3_m_s");
    private final By sixMonthGraph = By.id("com.alrajhicapital:id/6_m_s");


}
